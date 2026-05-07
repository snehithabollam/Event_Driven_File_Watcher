package com.filewatcher.utils;
import java.time.LocalDateTime;

    public class LoggerUtil {

        public static String getTimeStamp() {

            return LocalDateTime.now().toString();
        }
    }

