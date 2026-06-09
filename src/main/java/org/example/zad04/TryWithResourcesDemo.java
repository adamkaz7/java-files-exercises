package org.example.zad04;

import java.io.*;

public class TryWithResourcesDemo {

    public static void main(String[] args) {
        new File("org/example/pliki").mkdirs();
        File plik = new File("org/example/pliki/notatka.txt");

        // === ZAPIS — try-with-resources zamyka writer automatycznie ===
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(plik))) {
            writer.write("Pierwsza linia notatki.");
            writer.newLine();
//            if (true) throw new RuntimeException("nagła awaria");
            writer.write("Druga linia notatki.");
            writer.newLine();
            // Brak writer.close() — Java zrobi to za nas po wyjściu z try.
        } catch (IOException e) {
            System.err.println("Błąd zapisu: " + e.getMessage());
        }

        // Podpunkt 5. Po zakomentowaniu tworzenia pierwszego pliku program przy kopoiowaniu danych wyświetlił
        // "Błąd kopiowania: dane/notatka.txt (No such file or directory)"

        // === ODCZYT — try-with-resources również ===
        try (BufferedReader r = new BufferedReader(new FileReader("org/example/pliki/notatka.txt"));
             BufferedWriter w = new BufferedWriter(new FileWriter("org/example/pliki/kopia.txt"))) {
            String linia;
            while ((linia = r.readLine()) != null) {
                w.write(linia);
                w.newLine();
            }
        } catch (IOException e) {
            System.err.println("Błąd kopiowania: " + e.getMessage());
        }
    }
}
