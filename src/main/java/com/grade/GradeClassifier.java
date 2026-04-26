package com.grade;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GradeClassifier {
    private static final Logger logger = LoggerFactory.getLogger(GradeClassifier.class);

    public static String classifyGrade(double gpa) {
        logger.info("Phân loại học lực cho GPA = {}", gpa);
        if (gpa < 0.0 || gpa > 10.0) {
            logger.error("GPA không hợp lệ: {}", gpa);
            throw new IllegalArgumentException("GPA không hợp lệ: " + gpa);
        }
        String result;
        if (gpa < 5.0) result = "Yếu";
        else if (gpa < 6.5) result = "Trung bình";
        else if (gpa < 8.0) result = "Khá";
        else result = "Giỏi";
        logger.info("Kết quả phân loại: {}", result);
        return result;
    }
}