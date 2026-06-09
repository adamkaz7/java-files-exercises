package org.example.zad03;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedDemo {

    public static void main(String[] args) throws IOException {
        new File("org/example/pliki").mkdirs();
        File plik = new File("org/example/pliki/uczniowie.txt");

        // === ZAPIS przez BufferedWriter ===
        BufferedWriter writer = new BufferedWriter(new FileWriter(plik));
        writer.write("Anna Kowalska,5");
        writer.newLine();                  // dodaje znak końca linii zgodny z systemem
        writer.write("Bartek Nowak,3");
        writer.newLine();
        writer.write("Celina Wiśniewska,4");
        writer.newLine();
        writer.close();

        BufferedWriter addAnotherStudent = new BufferedWriter(new FileWriter("org/example/pliki/uczniowie.txt", true));
        addAnotherStudent.append("Artur Kowalski,2");
        addAnotherStudent.newLine();
        addAnotherStudent.close();

        // === ODCZYT przez BufferedReader linia po linii ===
        BufferedReader reader = new BufferedReader(new FileReader(plik));
        String linia;
        int numer = 1;
        while ((linia = reader.readLine()) != null) {   // null = koniec pliku
            String[] parts = linia.split(",");
            String name = parts[0].trim();
            String grade = parts[1].trim();
            System.out.println(numer + ") Uczeń: " +  name + ", ocena: " + grade);
            numer++;
        }
        reader.close();
    }
}
