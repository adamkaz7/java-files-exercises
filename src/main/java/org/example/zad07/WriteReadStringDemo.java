package org.example.zad07;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteReadStringDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("org/example/pliki"));
        Path plik = Path.of("org/example/pliki/wiersz.txt");

        // === ZAPIS — jedna linia kodu ===
        String tresc = """
                Litwo, Ojczyzno moja! ty jesteś jak zdrowie;
                Ile cię trzeba cenić, ten tylko się dowie,
                Kto cię stracił.
                """;

        Files.writeString(plik, tresc);
        System.out.println("Zapisano " + tresc.length() + " znaków.");

        // === ODCZYT — też jedna linia ===
        String wczytane = Files.readString(plik);
        System.out.println("\n--- Wczytane z pliku ---");
        System.out.println(wczytane);

        // === DOPISYWANIE (z opcją APPEND) ===
        Files.writeString(plik,
                "\n— Adam Mickiewicz, Pan Tadeusz\n");
        //StandardOpenOption.APPEND
        Files.writeString(Path.of("org/example/pliki/config.json"), "{\"port\": 8080, \"debug\": true}");
        System.out.println("Po dopisaniu autora:\n");
        System.out.println(Files.readString(plik));
    }
}
