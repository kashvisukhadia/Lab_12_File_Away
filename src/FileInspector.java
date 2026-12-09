import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir") + File.separator + "src"));

        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file is selected selected. Exiting.");
            return;
        }

        Path file = chooser.getSelectedFile().toPath();
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            List<String> lines = Files.readAllLines(file);
            for (String line : lines) {
                System.out.println(line);
                lineCount++;
                charCount += line.length();
                if (!line.trim().isEmpty()) {
                    wordCount += line.trim().split("\\s+").length;
                }
            }
            System.out.println("\n===== Summary Report =====");
            System.out.println("File name:       " + file.getFileName());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of chars: " + charCount);
        }
        catch (IOException e) {
            System.out.println("Error reading this file: " + e.getMessage());
        }
    }
}
