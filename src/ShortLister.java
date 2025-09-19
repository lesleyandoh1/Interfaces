import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ShortLister {
    public static void main(String[] args) {

        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("."));
        System.out.println("Select a file:");

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            ArrayList<String> shortWords = new ArrayList<>();
            Filter shortWordFilter = new ShortWordFilter();
            System.out.println("Searching for: " + selectedFile.getName());

            try (Scanner fileScanner = new Scanner(selectedFile)) {
                while (fileScanner.hasNext()) {
                    String word = fileScanner.next();

                    if (shortWordFilter.accept(word)) {
                        shortWords.add(word);
                    }
                }

                System.out.println("\nShort words found:");
                for (String word : shortWords) {
                    System.out.println(word);
                }

            } catch (FileNotFoundException e) {
                System.out.println("File not found");
                e.printStackTrace();
            }
        } else {
            System.out.println("No file selected.");
        }
    }
}
