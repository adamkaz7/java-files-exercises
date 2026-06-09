package org.example.zad02;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        new File("org/example/pliki").mkdirs();
        File plik = new File("org/example/pliki/lista_zakupow.txt");

        // === ZAPIS (nadpisuje całą zawartość) ===
        FileWriter writer = new FileWriter(plik);
        writer.write(String.join("\n", "1. Chleb", "2. Mleko", "3. Jajka") + "\n");
        // Tak 'writer.write(String.join("\n", "1. Chleb", "2. Mleko", "3. Jajka") + "\n");' -> działa tak samo.
//        writer.write("1. Chleb\n");
//        writer.write("2. Mleko\n");
//        writer.write("3. Jajka\n");
        writer.close();   // BARDZO WAŻNE — bez tego nic nie zostanie zapisane!

        System.out.println("Zapisano listę zakupów do " + plik.getAbsolutePath());

        // === DOPISYWANIE (drugi argument true) ===
        FileWriter dopisujacy = new FileWriter(plik, true);
        dopisujacy.write("4. Masło\n");
        dopisujacy.write("5. Ser\n");
        dopisujacy.close();

        System.out.println("Dopisano dwie linie.");
    }
}
