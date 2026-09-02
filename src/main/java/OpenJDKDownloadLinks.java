package com.proprietary.openjdk.android;

public class OpenJDKDownloadLinks {

    public static final class Build35 {
        public static final long TIMESTAMP = 1724179200000L; // 2026/8/20
        public static final String BUILD_NUMBER = "35";
        public static final String VERSION = "27-rc";

        public static final class Linux {
            public static final class AArch64 {
                public static final String URL = "https://download.java.net/java/GA/jdk27/openjdk-27_linux-aarch64_bin.tar.gz";
                public static final long SIZE = 224305063L;
                public static final String SHA256 = "";
            }

            public static final class X64 {
                public static final String URL = "https://download.java.net/java/GA/jdk27/openjdk-27_linux-x64_bin.tar.gz";
                public static final long SIZE = 226435531L;
                public static final String SHA256 = "";
            }
        }

        public static final class MacOS {
            public static final class AArch64 {
                public static final String URL = "https://download.java.net/java/GA/jdk27/openjdk-27_macos-aarch64_bin.tar.gz";
                public static final long SIZE = 219289206L;
                public static final String SHA256 = "";
            }
        }

        public static final class Windows {
            public static final class X64 {
                public static final String URL = "https://download.java.net/java/GA/jdk27/openjdk-27_windows-x64_bin.zip";
                public static final long SIZE = 226093409L;
                public static final String SHA256 = "";
            }
        }
    }

    public static String getDownloadUrl(String platform, String architecture) {
        if ("linux".equalsIgnoreCase(platform)) {
            if ("aarch64".equalsIgnoreCase(architecture)) {
                return Build35.Linux.AArch64.URL;
            } else if ("x64".equalsIgnoreCase(architecture)) {
                return Build35.Linux.X64.URL;
            }
        } else if ("macos".equalsIgnoreCase(platform)) {
            if ("aarch64".equalsIgnoreCase(architecture)) {
                return Build35.MacOS.AArch64.URL;
            }
        } else if ("windows".equalsIgnoreCase(platform)) {
            if ("x64".equalsIgnoreCase(architecture)) {
                return Build35.Windows.X64.URL;
            }
        }
        return null;
    }

    public static long getDownloadSize(String platform, String architecture) {
        if ("linux".equalsIgnoreCase(platform)) {
            if ("aarch64".equalsIgnoreCase(architecture)) {
                return Build35.Linux.AArch64.SIZE;
            } else if ("x64".equalsIgnoreCase(architecture)) {
                return Build35.Linux.X64.SIZE;
            }
        } else if ("macos".equalsIgnoreCase(platform)) {
            if ("aarch64".equalsIgnoreCase(architecture)) {
                return Build35.MacOS.AArch64.SIZE;
            }
        } else if ("windows".equalsIgnoreCase(platform)) {
            if ("x64".equalsIgnoreCase(architecture)) {
                return Build35.Windows.X64.SIZE;
            }
        }
        return 0L;
    }
}
