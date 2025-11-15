import java.util.Scanner;
import java.util.*;

class Paragraph {
    private String text;
    public Paragraph(String text) {
        this.text = text;
    }
    public int countWords() {
        if (text.trim().isEmpty()) return 0;
        String words[] = text.trim().split("\\s+");
        return words.length;
    }
    public int countLines() {
        if (text.trim().isEmpty()) return 0;
        String lines[] = text.split("\n");
        return lines.length;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StringBuilder paragraph = new StringBuilder();

        System.out.println("Enter your paragraph (end with $):");

        while (paragraph.length() < 1000) {
            String line = sc.nextLine();

            if (line.contains("$")) {
                paragraph.append(line.substring(0, line.indexOf('$')));
                break;
            }

            paragraph.append(line).append("\n");
        }

        Paragraph p = new Paragraph(paragraph.toString());

        System.out.println("Total Words: " + p.countWords());
        System.out.println("Total Lines: " + p.countLines());

        sc.close();
    }
}
