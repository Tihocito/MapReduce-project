import java.io.*;
import java.util.*;

public class InvertedIndex {
    public static void main(String[] args) throws Exception {
        System.out.println("📚 BÀI 4: INVERTED INDEX");
        System.out.println("📁 Đang chạy từ: " + System.getProperty("user.dir"));
        
        // Dữ liệu mẫu: file_name -> content
        Map<String, String> files = new HashMap<>();
        files.put("fileA.txt", "apple banana apple cherry morning sunrise");
        files.put("fileB.txt", "banana apple orange fruit basket");
        files.put("fileC.txt", "cherry morning evening night sunrise");
        files.put("fileD.txt", "apple orange banana fruit morning");
        
        // MAP: word -> set of files
        Map<String, Set<String>> invertedIndex = new HashMap<>();
        
        System.out.println("📖 Đang xử lý dữ liệu...");
        
        // Xử lý từng file
        for (Map.Entry<String, String> fileEntry : files.entrySet()) {
            String fileName = fileEntry.getKey();
            String content = fileEntry.getValue();
            
            // Tách từ và thêm vào index
            String[] words = content.split(" ");
            for (String word : words) {
                word = word.trim().toLowerCase();
                if (!word.isEmpty()) {
                    if (!invertedIndex.containsKey(word)) {
                        invertedIndex.put(word, new HashSet<>());
                    }
                    invertedIndex.get(word).add(fileName);
                }
            }
        }
        
        System.out.println("📊 KẾT QUẢ INVERTED INDEX:");
        System.out.println("============================");
        
        // Hiển thị kết quả (sắp xếp theo từ)
        List<String> sortedWords = new ArrayList<>(invertedIndex.keySet());
        Collections.sort(sortedWords);
        
        for (String word : sortedWords) {
            Set<String> fileSet = invertedIndex.get(word);
            List<String> fileList = new ArrayList<>(fileSet);
            Collections.sort(fileList);
            
            String result = word + "\t" + String.join(", ", fileList);
            System.out.println(result);
        }
        
        System.out.println("============================");
        System.out.println("✅ HOÀN THÀNH BÀI 4!");
        System.out.println("📈 Thống kê: " + invertedIndex.size() + " từ unique");
    }
}
