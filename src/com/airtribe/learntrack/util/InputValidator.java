package com.airtribe.learntrack.util;

public class InputValidator {
    public static boolean isNameValid(String name) {
        return name != null && !name.isBlank();
    }
}

