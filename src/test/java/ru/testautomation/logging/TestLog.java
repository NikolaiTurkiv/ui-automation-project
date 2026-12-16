package ru.testautomation.logging;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public final class TestLog {
    private static final Logger ROOT_LOGGER = LogManager.getLogManager().getLogger("");

    static {
        try {
            Path logFile = Path.of(System.getProperty("test.logFile", "build/logs/ui-test.log"));
            Path logDirectory = logFile.getParent();
            if (logDirectory != null) {
            Files.createDirectories(logDirectory);
            }
            FileHandler fileHandler = new FileHandler(logFile.toString(), true);
            fileHandler.setFormatter(new SimpleFormatter());
            fileHandler.setLevel(Level.INFO);
            ROOT_LOGGER.addHandler(fileHandler);
            ROOT_LOGGER.setLevel(Level.INFO);
        } catch (IOException e) {
            ROOT_LOGGER.log(Level.WARNING, "Не удалось создать файл лога "
                    + System.getProperty("test.logFile", "build/logs/ui-test.log"), e);
        }
    }

    private TestLog() {}

    public static Logger getLogger(Class<?> owner) {
        return Logger.getLogger(owner.getName());
    }
}
