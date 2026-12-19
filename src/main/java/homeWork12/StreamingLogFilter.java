package homeWork12;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class StreamingLogFilter {
    private StreamingLogFilter() {
    }

    public static int filterByKeyword(Path source, Path target, String keyword) throws IOException {
        Path parent = target.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        int matches = 0;
        long lineNumber = 0;
        try (BufferedReader reader = Files.newBufferedReader(source, StandardCharsets.UTF_8);
             BufferedWriter writer = Files.newBufferedWriter(target, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.contains(keyword)) {
                    writer.write("Строка " + lineNumber + ": " + line);
                    writer.newLine();
                    matches++;
                }
            }
        }
        return matches;
    }

    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("log_filter");
        Path source = directory.resolve("app.log");
        Path target = directory.resolve("filtered/errors.log");
        try {
            Files.writeString(source, """
                    10:00 INFO Старт сервера
                    10:01 ERROR Ошибка подключения к БД
                    10:02 INFO Запрос выполнен
                    10:03 ERROR Таймаут ответа
                    """, StandardCharsets.UTF_8);
            int count = filterByKeyword(source, target, "ERROR");
            System.out.println("Найдено строк: " + count);
        } finally {
            Files.deleteIfExists(target);
            Files.deleteIfExists(target.getParent());
            Files.deleteIfExists(source);
            Files.deleteIfExists(directory);
        }
    }
}
