package homeWork12;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public final class NoteLogger {
    private NoteLogger() {
    }

    public static void appendLine(Path file, String line) throws IOException {
        Path parent = file.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        Files.writeString(file, line + System.lineSeparator(), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static List<String> readAll(Path file) throws IOException {
        try {
            return Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (NoSuchFileException e) {
            return List.of();
        }
    }

    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("hw_notes");
        Path log = directory.resolve("diary.txt");
        try {
            appendLine(log, "Первая запись");
            appendLine(log, "Вторая запись");
            System.out.println(readAll(log));
        } finally {
            Files.deleteIfExists(log);
            Files.deleteIfExists(directory);
        }
    }
}
