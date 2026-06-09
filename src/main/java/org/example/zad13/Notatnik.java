package org.example.zad13;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Notatnik {

    private static final Path PLIK = Path.of("org/example/pliki/notatki.txt");

    public static void main(String[] args) throws IOException {
        Files.createDirectories(PLIK.getParent());
        if (!Files.exists(PLIK)) {
            Files.createFile(PLIK);
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Notatnik (komendy: add, list, del N, find X, exit) ===");

        while (true) {
            System.out.print("> ");
            String linia = sc.nextLine().trim();
            if (linia.isEmpty()) continue;

            String komenda = linia.split(" ", 2)[0];
            String reszta = linia.length() > komenda.length()
                    ? linia.substring(komenda.length() + 1)
                    : "";

            switch (komenda) {
                case "add"  -> dodaj(reszta);
                case "list" -> wypisz();
                case "clear"  -> wyczysc();
                case "del"  -> usun(Integer.parseInt(reszta));
                case "find" -> szukaj(reszta);
                case "exit" -> { System.out.println("Do widzenia!"); return; }
                default     -> System.out.println("Nieznana komenda. Spróbuj: add, list, del N, find X, exit");
            }
        }
    }

    private static void wyczysc() throws IOException {
        Files.write(PLIK, List.of());
        System.out.println("Wyczyszczono wszystkie notatki.");
    }

    private static void dodaj(String tresc) throws IOException {
        if (tresc.isBlank()) {
            System.out.println("Pusta notatka — pominięto.");
            return;
        }
        List<String> notatki = new ArrayList<>(Files.readAllLines(PLIK));
        notatki.add(tresc);
        Files.write(PLIK, notatki);
//        Files.writeString(PLIK, tresc + System.lineSeparator(), StandardOpenOption.APPEND);
        String data = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        notatki.add("[" + data + "] " + tresc);
        System.out.println("Dodano (#" + notatki.size() + ").");
    }

    private static void wypisz() throws IOException {
        List<String> notatki = Files.readAllLines(PLIK);
        if (notatki.isEmpty()) {
            System.out.println("(brak notatek)");
            return;
        }
        for (int i = 0; i < notatki.size(); i++) {
            System.out.println((i + 1) + ". " + notatki.get(i));
        }
    }

    private static void usun(int numer) throws IOException {
        List<String> notatki = new ArrayList<>(Files.readAllLines(PLIK));
        if (numer < 1 || numer > notatki.size()) {
            System.out.println("Brak notatki #" + numer + ".");
            return;
        }
        String usunieta = notatki.remove(numer - 1);
        Files.write(PLIK, notatki);
        System.out.println("Usunięto: " + usunieta);
    }

    private static void szukaj(String fraza) throws IOException {
        List<String> notatki = Files.readAllLines(PLIK);
        boolean cosZnaleziono = false;
        for (int i = 0; i < notatki.size(); i++) {
            if (notatki.get(i).toLowerCase().contains(fraza.toLowerCase())) {
                System.out.println((i + 1) + ". " + notatki.get(i));
                cosZnaleziono = true;
            }
        }
        if (!cosZnaleziono) {
            System.out.println("Nic nie pasuje do: " + fraza);
        }
    }
}
