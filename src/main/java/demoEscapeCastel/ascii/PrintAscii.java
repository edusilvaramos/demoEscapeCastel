package demoEscapeCastel.ascii;

import java.io.IOException;
import java.io.InputStream;

public final class PrintAscii {

    private static final String BASE = "ascii/";

    private PrintAscii() {
    }

    public static void printAsciiart(String fileName) {
        System.out.print(loadAsciiart(fileName));
    }

    public static String loadAsciiart(String fileName) {
        String path = BASE + fileName;
        StringBuilder sb = new StringBuilder();

        try (InputStream in = PrintAscii.class
                .getClassLoader()
                .getResourceAsStream(path)) {
            // debug check
            if (in == null) {
                System.err.println("ASCII file not found: " + path);
                return "";
            }

            int i = in.read();
            while (i != -1) {
                sb.append((char) i);
                i = in.read();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return sb.toString();
    }
}
