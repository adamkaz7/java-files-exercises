package org.example.pliki.sam01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LicznikSlow {
    public static void main(String[] args) throws IOException {
        Path file;

        if (args.length > 0) {
            file = Paths.get(args[0]);
        } else {
            file = Paths.get("dane/sam01/tekst.txt");
        }

        List<String> lines = Files.readAllLines(file);
        long numberOfLines = lines.size();
        long numberOfWords = lines.stream()
                .flatMap(line -> Arrays.stream(line.split(" ")))
                .filter(word -> !word.isBlank())
                .count();
        long numberOfChars = lines.stream()
                .mapToLong(String::length)
                .sum();
        String longestWord = lines.stream()
                .flatMap(linie -> Arrays.stream(linie.split(" ")))
                .filter(word -> !word.isBlank())
                .max(Comparator.comparingInt(String::length))
                .orElse("(brak)");

        System.out.println("Number of lines: " + numberOfLines);
        System.out.println("Number of words: " + numberOfWords);
        System.out.println("Number of chars: " + numberOfChars);
        System.out.println("Longest word: " + longestWord);
    }
}
