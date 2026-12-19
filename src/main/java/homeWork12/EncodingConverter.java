package homeWork12;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public final class EncodingConverter {
    private EncodingConverter() {
    }

    public static boolean convertToUtf8(Path source, Path target, Charset sourceCharset) throws IOException {
        if (source == null || target == null || sourceCharset == null) {
            return false;
        }

        String text;
        try {
            text = Files.readString(source, sourceCharset);
        } catch (NoSuchFileException | MalformedInputException e) {
            return false;
        }

        Files.writeString(target, text, StandardCharsets.UTF_8);
        return true;
    }

    public static void main(String[] args) throws IOException {
        Charset win1251 = Charset.forName("Windows-1251");
        Path directory = Files.createTempDirectory("encoding");
        Path source = directory.resolve("legacy_1251.txt");
        Path target = directory.resolve("converted_utf8.txt");
        Path badTarget = directory.resolve("should_not_exist.txt");
        try {
            Files.writeString(source, "Привет, Java 21!", win1251);
            boolean converted = convertToUtf8(source, target, win1251);
            System.out.println("Успешно: " + converted + ", текст: " + Files.readString(target, StandardCharsets.UTF_8));

            boolean failed = convertToUtf8(source, badTarget, StandardCharsets.UTF_8);
            System.out.println("Результат при неверной кодировке: " + failed + ", файл создан: " + Files.exists(badTarget));
        } finally {
            Files.deleteIfExists(source);
            Files.deleteIfExists(target);
            Files.deleteIfExists(badTarget);
            Files.deleteIfExists(directory);
        }
    }
}
