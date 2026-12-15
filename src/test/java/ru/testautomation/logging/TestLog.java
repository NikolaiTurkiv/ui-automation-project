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
            Path logDirectory = Path.of("build", "logs");
            Files.createDirectories(logDirectory);
            FileHandler fileHandler = new FileHandler(logDirectory.resolve("web-test.log").toString(), true);
            fileHandler.setFormatter(new SimpleFormatter());
            fileHandler.setLevel(Level.INFO);
            ROOT_LOGGER.addHandler(fileHandler);
            ROOT_LOGGER.setLevel(Level.INFO);
        } catch (IOException e) {
            ROOT_LOGGER.log(Level.WARNING, "Не удалось создать файл лога build/logs/web-test.log", e);
        }
    }

    private TestLog() {}

    public static Logger getLogger(Class<?> owner) {
        return Logger.getLogger(owner.getName());
    }
}
