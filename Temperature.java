import java.io.*;
import java.util.*;

public class Temperature {
    public static void main(String[] args) throws Exception {
        System.out.println("🌡️ BÀI 2: AVERAGE TEMPERATURE PER YEAR");
        System.out.println("📁 Đang chạy từ folder: " + System.getProperty("user.dir"));
        
        // Dữ liệu mẫu
        String[] data = {
            "1999\t21", "1999\t26", "2000\t30", "2000\t18",
            "2001\t25", "2001\t27", "2001\t23", "2002\t19",
            "2002\t22", "2002\t28", "2003\t31", "2003\t29"
        };
        
        Map<Integer, List<Double>> yearTemps = new HashMap<>();
        
        // MAP: Nhóm nhiệt độ theo năm
        for (String line : data) {
            String[] parts = line.split("\t");
            int year = Integer.parseInt(parts[0]);
            double temp = Double.parseDouble(parts[1]);
            
            if (!yearTemps.containsKey(year)) {
                yearTemps.put(year, new ArrayList<>());
            }
            yearTemps.get(year).add(temp);
        }
        
        // REDUCE: Tính trung bình
        System.out.println("📊 KẾT QUẢ NHIỆT ĐỘ TRUNG BÌNH:");
        
        List<Integer> years = new ArrayList<>(yearTemps.keySet());
        Collections.sort(years);
        
        for (int year : years) {
            List<Double> temps = yearTemps.get(year);
            double sum = 0;
            for (double t : temps) {
                sum += t;
            }
            double avg = sum / temps.size();
            System.out.printf("%d\t%.2f\n", year, avg);
        }
        
        System.out.println("✅ HOÀN THÀNH BÀI 2!");
    }
}
