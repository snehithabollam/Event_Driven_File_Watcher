package com.filewatcher.ui;

import com.filewatcher.service.FileWatcherService;

import javax.swing.*;
import java.awt.*;

public class DashboardUI {

    private JTextArea logArea;

    public void createUI() {

        JFrame frame = new JFrame("Event Driven File Watcher System");

        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Real-Time File Monitoring Dashboard",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        logArea = new JTextArea();
        logArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(logArea);

        JButton startButton = new JButton("Start Monitoring");

        startButton.addActionListener(e -> {

            String folderPath = "C:/WatchFolder";

            logArea.append("Monitoring Started...\n");

            FileWatcherService watcher =
                    new FileWatcherService(folderPath, logArea);

            watcher.startWatching();

        });

        frame.add(title, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(startButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}