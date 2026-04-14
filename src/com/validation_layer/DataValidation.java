package com.validation_layer;
public class DataValidation {
    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }
    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
}