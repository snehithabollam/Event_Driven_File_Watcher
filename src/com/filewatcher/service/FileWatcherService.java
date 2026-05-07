package com.filewatcher.service;

import javax.swing.*;
import java.nio.file.*;
import static java.nio.file.StandardWatchEventKinds.*;

    public class FileWatcherService {

        private String folderPath;
        private JTextArea logArea;

        public FileWatcherService(String folderPath, JTextArea logArea) {

            this.folderPath = folderPath;
            this.logArea = logArea;
        }

        public void startWatching() {

            new Thread(() -> {

                try {

                    WatchService watchService =
                            FileSystems.getDefault().newWatchService();

                    Path path = Paths.get(folderPath);

                    path.register(
                            watchService,
                            ENTRY_CREATE,
                            ENTRY_DELETE,
                            ENTRY_MODIFY
                    );

                    while (true) {

                        WatchKey key = watchService.take();

                        for (WatchEvent<?> event : key.pollEvents()) {

                            WatchEvent.Kind<?> kind = event.kind();

                            String message =
                                    "Event: " + kind.name()
                                            + " | File: "
                                            + event.context();

                            SwingUtilities.invokeLater(() ->
                                    logArea.append(message + "\n")
                            );
                        }

                        key.reset();
                    }

                } catch (Exception e) {

                    logArea.append("Error: " + e.getMessage());
                }

            }).start();
        }
    }

