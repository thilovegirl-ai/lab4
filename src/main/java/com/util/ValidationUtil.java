package com.util;

import java.util.regex.Pattern;

public class ValidationUtil {
    // Regex kiểm tra Email chuẩn
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    
    // Regex kiểm tra Số điện thoại Việt Nam (10 số, bắt đầu bằng 03, 05, 07, 08, 09)
    private static final String PHONE_REGEX = "^(03|05|07|08|09)\\d{8}$";

    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return Pattern.compile(EMAIL_REGEX).matcher(email).matches();
    }

    public static boolean isValidVietnamesePhone(String phone) {
        if (phone == null) return false;
        return Pattern.compile(PHONE_REGEX).matcher(phone).matches();
    }
}