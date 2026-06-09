package org.example.pliki.sam03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Backup {
    public static void main(String[] args) {
        Path source = Path.of("dane/sam03/wazne.txt");
        Path backupDirectory = Path.of("dane/sam03/backupy/");

        if (!Files.exists(source)) {
            System.out.println("No source file found: " + source);
            return;
        }

        try {
            Files.createDirectories(backupDirectory);
        } catch (IOException e) {
            System.out.println("Error creating directory: " + backupDirectory);
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = now.format(formatter);

        Path backupFile = backupDirectory.resolve("wazne_" + timestamp + ".txt");
        try {
            Files.copy(source, backupFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Backup created: " + backupFile);
        } catch (IOException e) {
            System.out.println("Error copying source file: " + e.getMessage());
        }
    }
}
