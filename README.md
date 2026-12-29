# OpenJDK Android Manager

Android application prototype for downloading, verifying, and managing OpenJDK
builds and Java profiles.

## Build

Requirements: JDK 17, Android SDK 34, and Gradle 8.7.

```bash
gradle --no-daemon clean assembleDebug
```

Debug APK: build/outputs/apk/debug/app-debug.apk.

## Current implementation status

The Android app and download/verification classes are present. The project
build configuration is now a standard Android Gradle application using the
root-level manifest and src/main Java/resources layout.

Important: downloading a Linux OpenJDK archive does not make that runtime
directly executable on stock Android. The current extraction and ProcessBuilder
execution path is experimental and has not been validated on Android's
runtime/ABI. A compatible Android runtime or isolated Linux userspace is
required before claiming Java profile execution works on-device.

Download integrity hashes are currently blank in OpenJDKDownloadLinks and
must be populated from the official release metadata before enabling trusted
production downloads.
