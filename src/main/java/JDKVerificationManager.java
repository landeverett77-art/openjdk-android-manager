package com.proprietary.openjdk.android;

import java.security.MessageDigest;
import java.io.*;

public class JDKVerificationManager {

    public static boolean verifySHA256(String filePath, String expectedHash) throws IOException {
        String calculatedHash = calculateSHA256(filePath);
        return calculatedHash.equalsIgnoreCase(expectedHash);
    }

    public static String calculateSHA256(String filePath) throws IOException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            File file = new File(filePath);

            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] buffer = new byte[8192];
                int bytesRead;

                while ((bytesRead = fis.read(buffer)) != -1) {
                    digest.update(buffer, 0, bytesRead);
                }
            }

            byte[] hashBytes = digest.digest();
            StringBuilder hexString = new StringBuilder();

            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (Exception e) {
            throw new IOException("Error calculating SHA256", e);
        }
    }

    public static long getFileSize(String filePath) {
        File file = new File(filePath);
        return file.length();
    }
}
