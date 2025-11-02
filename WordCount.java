import java.io.*;
import java.util.*;

public class WordCount {
    public static void main(String[] args) throws Exception {
        System.out.println("🚀 STARTING WORD COUNT...");
        
        // Đọc file input
        Map<String, Integer> wordCount = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader("input.txt"));
        String line;
        
        while ((line = br.readLine()) != null) {
            String[] words = line.split(" ");
            for (String word : words) {
                word = word.trim().toLowerCase();
                if (!word.isEmpty()) {
                    wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                }
            }
        }
        br.close();
        
        // Ghi kết quả
        PrintWriter pw = new PrintWriter("output.txt");
        System.out.println("�� RESULTS:");
        
        // Sắp xếp và hiển thị
        wordCount.entrySet().stream()
            .sorted((a, b) -> b.getValue() - a.getValue())
            .forEach(entry -> {
                String result = entry.getKey() + "\t" + entry.getValue();
                System.out.println(result);
                pw.println(result);
            });
        
        pw.close();
        System.out.println("✅ COMPLETED! Check output.txt");
    }
}
