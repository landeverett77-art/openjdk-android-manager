package com.proprietary.openjdk.android;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ProgressBar;
import android.widget.Button;

public class MainActivity extends Activity {

    private TextView statusText;
    private ProgressBar downloadProgress;
    private JDKDownloadManager downloadManager;
    private JDKInstallationManager installationManager;
    private JavaProfileExecutor profileExecutor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.status_text);
        downloadProgress = findViewById(R.id.download_progress);
        Button downloadButton = findViewById(R.id.download_button);

        downloadManager = new JDKDownloadManager();
        installationManager = new JDKInstallationManager(getFilesDir().getAbsolutePath());
        profileExecutor = new JavaProfileExecutor(installationManager);

        downloadButton.setOnClickListener(v -> downloadAndInstallJDK());
    }

    private void downloadAndInstallJDK() {
        String platform = android.os.Build.DEVICE.contains("arm") ? "linux" : "linux";
        String architecture = android.os.Build.SUPPORTED_ABIS[0].contains("arm64") ? "aarch64" : "x64";

        String downloadUrl = OpenJDKDownloadLinks.getDownloadUrl(platform, architecture);
        if (downloadUrl == null) {
            statusText.setText("Unsupported platform/architecture");
            return;
        }

        statusText.setText("Starting download...");

        new Thread(() -> {
            try {
                String destinationPath = getFilesDir().getAbsolutePath() + "/jdk-27.tar.gz";

                boolean success = downloadManager.downloadJDK(downloadUrl, destinationPath,
                    (progress, downloaded, total) -> {
                        runOnUiThread(() -> {
                            downloadProgress.setProgress(progress);
                            statusText.setText("Downloading: " + progress + "%");
                        });
                    });

                if (success) {
                    runOnUiThread(() -> statusText.setText("Download complete. Extracting..."));
                    boolean extracted = installationManager.extractJDK(destinationPath);

                    if (extracted) {
                        runOnUiThread(() -> statusText.setText("JDK installed successfully"));
                    } else {
                        runOnUiThread(() -> statusText.setText("Extraction failed"));
                    }
                } else {
                    runOnUiThread(() -> statusText.setText("Download failed"));
                }
            } catch (Exception e) {
                runOnUiThread(() -> statusText.setText("Error: " + e.getMessage()));
            }
        }).start();
    }
}
