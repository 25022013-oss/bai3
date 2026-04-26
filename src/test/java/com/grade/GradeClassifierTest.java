package com.grade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeClassifierTest {

    @Test
    void testYeu() {
        assertEquals("Yếu", GradeClassifier.classifyGrade(0.0));
        assertEquals("Yếu", GradeClassifier.classifyGrade(4.9));
    }

    @Test
    void testTrungBinh() {
        assertEquals("Trung bình", GradeClassifier.classifyGrade(5.0));
        assertEquals("Trung bình", GradeClassifier.classifyGrade(6.4));
    }

    @Test
    void testKha() {
        assertEquals("Khá", GradeClassifier.classifyGrade(6.5));
        assertEquals("Khá", GradeClassifier.classifyGrade(7.9));
    }

    @Test
    void testGioi() {
        assertEquals("Giỏi", GradeClassifier.classifyGrade(8.0));
        assertEquals("Giỏi", GradeClassifier.classifyGrade(10.0));
    }

    @Test
    void testInvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.classifyGrade(-0.1));
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.classifyGrade(10.1));
    }
}