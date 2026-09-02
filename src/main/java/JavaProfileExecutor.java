package com.proprietary.openjdk.android;

import java.io.*;
import java.util.*;

public class JavaProfileExecutor {

    private JDKInstallationManager installationManager;

    public JavaProfileExecutor(JDKInstallationManager installationManager) {
        this.installationManager = installationManager;
    }

    public String executeProfile(String profilePath) throws IOException {
        if (!new File(profilePath).exists()) {
            throw new FileNotFoundException("Profile not found: " + profilePath);
        }

        return installationManager.executeJavaProfile(profilePath);
    }

    public String executeProfileWithArgs(String profilePath, String... args) throws IOException {
        if (!new File(profilePath).exists()) {
            throw new FileNotFoundException("Profile not found: " + profilePath);
        }

        return installationManager.executeJavaProfile(profilePath, args);
    }

    public String executeJavaClass(String className) throws IOException {
        String javaHome = installationManager.getJavaHome();
        String javaBinary = javaHome + "/bin/java";

        ProcessBuilder pb = new ProcessBuilder(javaBinary, className);
        pb.environment().put("JAVA_HOME", javaHome);

        Process process = pb.start();

        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }
        }

        try {
            process.waitFor();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return output.toString();
    }
}
