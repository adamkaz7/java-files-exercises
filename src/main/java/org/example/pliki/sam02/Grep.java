package org.example.pliki.sam02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class Grep {
    public static void main(String[] args) throws IOException {
        Path directory = Path.of("dane/sam02/projekt");
        String phrase = "kot";
        int matches = 0;
        int filesWithMatches = 0;

        System.out.println("Directory : " + directory);
        System.out.println("Filename : " + phrase);
        System.out.println();

        try (Stream<Path> paths = Files.walk(directory)) {
            List<Path> txtFiles = paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".txt"))
                    .toList();
            for (Path path : txtFiles) {
                boolean foundInThisFile = false;
                List<String> lines = Files.readAllLines(path);
                for (int index = 0; index < lines.size(); index++) {
                    String line = lines.get(index);
                    if (line.toLowerCase().contains(phrase.toLowerCase())) {
                        System.out.println(path + ":" + (index + 1) + ": " + line);
                        matches++;
                        if (!foundInThisFile) {
                            filesWithMatches++;
                            foundInThisFile = true;
                        }
                    }
                }
            }
        }
        System.out.println();
        System.out.println(matches + " matches found in " + filesWithMatches + " files");
    }
}
