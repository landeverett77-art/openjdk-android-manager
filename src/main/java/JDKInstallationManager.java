package com.proprietary.openjdk.android;

import java.io.*;
import java.nio.file.*;

public class JDKInstallationManager {

    private String installationPath;
    private String javaHome;

    public JDKInstallationManager(String installationPath) {
        this.installationPath = installationPath;
        this.javaHome = installationPath + "/jdk-27";
    }

    public boolean extractJDK(String archivePath) throws IOException {
        File archive = new File(archivePath);
        if (!archive.exists()) {
            throw new FileNotFoundException("Archive not found: " + archivePath);
        }

        String ext = getFileExtension(archivePath);

        if (ext.equals(".tar.gz")) {
            return extractTarGz(archivePath);
        } else if (ext.equals(".zip")) {
            return extractZip(archivePath);
        }

        return false;
    }

    private boolean extractTarGz(String archivePath) {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "tar", "-xzf", archivePath,
                "-C", installationPath
            );
            Process p = pb.start();
            int exitCode = p.waitFor();
            return exitCode == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean extractZip(String archivePath) {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "unzip", "-q", archivePath,
                "-d", installationPath
            );
            Process p = pb.start();
            int exitCode = p.waitFor();
            return exitCode == 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getJavaHome() {
        return javaHome;
    }

    public boolean isInstalled() {
        return new File(javaHome).exists();
    }

    public String executeJavaProfile(String profilePath, String... args) throws IOException {
        String javaBinary = javaHome + "/bin/java";

        ProcessBuilder pb = new ProcessBuilder(javaBinary, profilePath);
        for (String arg : args) {
            pb.command().add(arg);
        }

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

    public boolean setEnvironmentVariable(String key, String value) {
        try {
            if (key.equals("JAVA_HOME")) {
                this.javaHome = value;
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private String getFileExtension(String filename) {
        if (filename.endsWith(".tar.gz")) {
            return ".tar.gz";
        } else if (filename.endsWith(".zip")) {
            return ".zip";
        }
        return "";
    }
}
