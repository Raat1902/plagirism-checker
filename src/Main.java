import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        String file1 = args.length >= 1 ? args[0] : "file1.txt";
        String file2 = args.length >= 2 ? args[1] : "file2.txt";

        String text1 = readFileOrExit(file1);
        String text2 = readFileOrExit(file2);

        Set<String> set1 = tokenizeToUniqueWords(text1);
        Set<String> set2 = tokenizeToUniqueWords(text2);

        double similarity = jaccardSimilarityPercent(set1, set2);

        System.out.printf(
                Locale.ROOT,
                "Plagiarism Similarity Score: %.2f%%%n",
                similarity
        );
    }

    private static String readFileOrExit(String filename) {
        try {
            return Files.readString(Path.of(filename));
        } catch (IOException e) {
            System.out.println("Error opening file: " + filename);
            System.exit(1);
            return "";
        }
    }

    private static Set<String> tokenizeToUniqueWords(String text) {
        Set<String> words = new HashSet<>();
        if (text == null || text.isBlank()) return words;

        String[] parts = text.split("\\s+");
        for (String part : parts) {
            String cleaned = part
                    .replaceAll("\\p{Punct}+", "")
                    .toLowerCase(Locale.ROOT)
                    .trim();

            if (!cleaned.isEmpty()) {
                words.add(cleaned);
            }
        }
        return words;
    }

    private static double jaccardSimilarityPercent(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) return 0.0;

        int common = 0;
        for (String w : a) {
            if (b.contains(w)) common++;
        }

        int total = a.size() + b.size() - common; // union size
        if (total == 0) return 0.0;

        return (common * 100.0) / total;
    }
}