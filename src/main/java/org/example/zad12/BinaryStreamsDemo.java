package org.example.zad12;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class BinaryStreamsDemo {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("org/example/pliki"));

        // === 1. Stwórzmy "sztuczny" plik binarny — sekwencję 256 bajtów ===
//        Path zrodlo = Path.of("dane/binarny.dat");
        Path zrodlo = Path.of("org/example/pliki/zdjecie.png");
        byte[] zawartosc = new byte[256];
        for (int i = 0; i < 256; i++) {
            zawartosc[i] = (byte) i;
        }
        Files.write(zrodlo, zawartosc);
        System.out.println("Stworzono " + zrodlo + " (" + Files.size(zrodlo) + " B)");

        // === 2. Skopiowanie strumieniowo (klasyczny patent) ===
//        Path cel = Path.of("dane/binarny_kopia.dat");
        Path cel = Path.of("org/example/pliki/zdjecie_kopia.png");
        try (InputStream in = new BufferedInputStream(Files.newInputStream(zrodlo));
             OutputStream out = new BufferedOutputStream(Files.newOutputStream(cel))) {

//            byte[] bufor = new byte[64];   // czytamy po 64 bajty
//            int przeczytanych;
//            while ((przeczytanych = in.read(bufor)) != -1) {   // -1 = koniec pliku
//                out.write(bufor, 0, przeczytanych);
//            }
            in.transferTo(out);
        }
        System.out.println("Skopiowano strumieniowo do " + cel
                + " (" + Files.size(cel) + " B)");

        // === 3. Skrót dla małych plików: readAllBytes / write ===
        Path celSkrot = Path.of("org/example/pliki/binarny_skrot.dat");
        byte[] wszystkie = Files.readAllBytes(zrodlo);
        Files.write(celSkrot, wszystkie);
        System.out.println("Skopiowano przez readAllBytes/write: "
                + celSkrot + " (" + Files.size(celSkrot) + " B)");

        // === 4. Skrót II: Files.copy(InputStream, Path) ===
        Path celCopy = Path.of("org/example/pliki/binarny_copy.dat");
        try (InputStream in = Files.newInputStream(zrodlo)) {
            Files.copy(in, celCopy, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        }
        System.out.println("Skopiowano przez Files.copy: "
                + celCopy + " (" + Files.size(celCopy) + " B)");


//        wywaliło MalformedInputException
//        System.out.println(Files.readString(Path.of("dane/binarny.dat")));
    }
}
