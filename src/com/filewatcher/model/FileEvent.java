package com.filewatcher.model;

    public class FileEvent {

        private String eventType;
        private String fileName;

        public FileEvent(String eventType, String fileName) {

            this.eventType = eventType;
            this.fileName = fileName;
        }

        public String getEventType() {
            return eventType;
        }

        public String getFileName() {
            return fileName;
        }
    }

