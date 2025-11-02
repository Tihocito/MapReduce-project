import java.io.*;
import java.util.*;

public class SentimentAnalysis {
    public static void main(String[] args) throws Exception {
        System.out.println("😊 BÀI 5: SENTIMENT ANALYSIS");
        System.out.println("📁 Đang chạy từ: " + System.getProperty("user.dir"));
        
        // Từ điển sentiment (thay vì đọc file)
        Map<String, String> sentimentDict = new HashMap<>();
        
        // Từ tích cực
        String[] positiveWords = {"good", "great", "excellent", "amazing", "wonderful", 
                                 "happy", "love", "nice", "perfect", "beautiful",
                                 "fantastic", "awesome", "best", "brilliant", "outstanding"};
        
        // Từ tiêu cực  
        String[] negativeWords = {"bad", "terrible", "awful", "horrible", "hate",
                                 "worst", "ugly", "stupid", "boring", "disappointing",
                                 "angry", "sad", "poor", "fail", "awful"};
        
        // Thêm vào dictionary
        for (String word : positiveWords) {
            sentimentDict.put(word, "positive");
        }
        for (String word : negativeWords) {
            sentimentDict.put(word, "negative");
        }
        
        // Dữ liệu reviews mẫu
        String[] reviews = {
            "This product is good and amazing I love it",
            "This is terrible and awful I hate it",
            "The quality is excellent and perfect",
            "Worst product ever very disappointing",
            "It is okay nothing special",
            "Beautiful design and fantastic features",
            "Poor quality and bad service",
            "Just normal not good not bad",
            "Outstanding performance brilliant work",
            "Boring and stupid waste of time"
        };
        
        System.out.println("📊 PHÂN TÍCH SENTIMENT:");
        System.out.println("========================");
        
        // Phân tích từng review
        for (int i = 0; i < reviews.length; i++) {
            String review = reviews[i].toLowerCase();
            String[] words = review.split(" ");
            
            int positiveCount = 0;
            int negativeCount = 0;
            
            // Đếm từ tích cực/tiêu cực
            for (String word : words) {
                String sentiment = sentimentDict.get(word);
                if ("positive".equals(sentiment)) {
                    positiveCount++;
                } else if ("negative".equals(sentiment)) {
                    negativeCount++;
                }
            }
            
            // Phân loại sentiment
            String sentiment;
            if (positiveCount > negativeCount) {
                sentiment = "positive";
            } else if (negativeCount > positiveCount) {
                sentiment = "negative";
            } else {
                sentiment = "neutral";
            }
            
            String result = String.format("review_%d\t%s\t(positive:%d, negative:%d)", 
                                         i + 1, sentiment, positiveCount, negativeCount);
            System.out.println(result);
        }
        
        System.out.println("========================");
        System.out.println("✅ HOÀN THÀNH BÀI 5!");
    }
}
