package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentId = 100;
    private static int courseId = 200;

    public static int generateStudentId() {
        return studentId++;
    }

    public static int generateCourseId() {
        return courseId++;
    }
}


