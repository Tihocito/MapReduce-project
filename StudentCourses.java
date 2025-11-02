import java.io.*;
import java.util.*;

public class StudentCourses {
    public static void main(String[] args) throws Exception {
        System.out.println("🎓 BÀI 3: STUDENT-COURSE JOIN");
        System.out.println("📁 Đang chạy từ: " + System.getProperty("user.dir"));
        
        // Tạo dữ liệu mẫu (thay vì đọc file)
        Map<String, String> students = new HashMap<>();
        students.put("S001", "Nguyen Van A");
        students.put("S002", "Le Thi B");
        students.put("S003", "Tran Van C");
        
        Map<String, String> courses = new HashMap<>();
        courses.put("C001", "Math");
        courses.put("C002", "English");
        courses.put("C003", "Physics");
        courses.put("C004", "Chemistry");
        courses.put("C005", "Biology");
        
        // Dữ liệu đăng ký: student_id -> list of course_ids
        Map<String, List<String>> registrations = new HashMap<>();
        registrations.put("S001", Arrays.asList("C001", "C002", "C003"));
        registrations.put("S002", Arrays.asList("C004", "C001"));
        registrations.put("S003", Arrays.asList("C005", "C002", "C001"));
        
        System.out.println("📊 KẾT QUẢ SINH VIÊN - MÔN HỌC:");
        System.out.println("=================================");
        
        // JOIN: Kết hợp dữ liệu
        for (Map.Entry<String, List<String>> entry : registrations.entrySet()) {
            String studentId = entry.getKey();
            List<String> courseIds = entry.getValue();
            
            String studentName = students.get(studentId);
            List<String> courseNames = new ArrayList<>();
            
            for (String courseId : courseIds) {
                courseNames.add(courses.get(courseId));
            }
            
            // Format output
            String result = studentName + "\t" + String.join(",", courseNames);
            System.out.println(result);
        }
        
        System.out.println("=================================");
        System.out.println("✅ HOÀN THÀNH BÀI 3!");
    }
}
