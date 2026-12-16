import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class WordAnalyzer {

    public static void main(String[] args) {

        String text = "";

        // Read the text file
        try {
            BufferedReader br = new BufferedReader(new FileReader("sample.txt"));

            String line;

            while ((line = br.readLine()) != null) {
                text = text + line + " ";
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        // Convert all text to lowercase
        text = text.toLowerCase();

        // Check whether the file is empty
        if (text.trim().isEmpty()) {
            System.out.println("The file is empty.");
            return;
        }

        // Split text into words and remove punctuation
        String[] wordsArray = text.split("\\W+");

        // HashMap stores each word and its frequency
        HashMap<String, Integer> wordCount = new HashMap<>();

        int totalWords = 0;

        for (int i = 0; i < wordsArray.length; i++) {

            if (!wordsArray[i].isEmpty()) {

                totalWords++;

                if (wordCount.containsKey(wordsArray[i])) {
                    int count = wordCount.get(wordsArray[i]);
                    wordCount.put(wordsArray[i], count + 1);
                } else {
                    wordCount.put(wordsArray[i], 1);
                }
            }
        }

        // Calculate unique words
        int uniqueWords = wordCount.size();

        // Calculate sentence count
        String[] sentences = text.trim().split("[.!?]+");
        int sentenceCount = sentences.length;

        double averageSentenceLength =
                (double) totalWords / sentenceCount;

        // Display basic statistics
        System.out.println("\n===== WORD ANALYSIS REPORT =====");

        System.out.println("Total Words: " + totalWords);
        System.out.println("Unique Words: " + uniqueWords);
        System.out.println("Total Sentences: " + sentenceCount);

        System.out.printf("Average Sentence Length: %.2f words%n",
                averageSentenceLength);

        // Copy HashMap keys into ArrayList
        ArrayList<String> sortedWords =
                new ArrayList<>(wordCount.keySet());

        // Sort words alphabetically
        Collections.sort(sortedWords);

        // Sort words by frequency (highest first)
        for (int i = 0; i < sortedWords.size(); i++) {

            for (int j = i + 1; j < sortedWords.size(); j++) {

                int count1 = wordCount.get(sortedWords.get(i));
                int count2 = wordCount.get(sortedWords.get(j));

                if (count1 < count2 || (count1 == count2 && sortedWords.get(i).compareTo(sortedWords.get(j)) > 0)) {

                    String temp = sortedWords.get(i);

                    sortedWords.set(i, sortedWords.get(j));

                    sortedWords.set(j, temp);
                }
            }
        }

        // Display top 10 most frequent words
        System.out.println("\n===== TOP 10 MOST FREQUENT WORDS =====");

        System.out.printf("%-20s %s%n", "WORD", "COUNT");
        System.out.println("------------------------------");

        int limit = 10;

        if (sortedWords.size() < 10) {
            limit = sortedWords.size();
        }

        for (int i = 0; i < limit; i++) {

            String word = sortedWords.get(i);
            int count = wordCount.get(word);

            System.out.printf("%-20s %d%n", word, count);
        }
    }
}
