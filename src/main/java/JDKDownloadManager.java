package com.proprietary.openjdk.android;

import okhttp3.*;
import java.io.*;

public class JDKDownloadManager {

    private OkHttpClient httpClient;

    public JDKDownloadManager() {
        this.httpClient = new OkHttpClient();
    }

    public boolean downloadJDK(String downloadUrl, String destinationPath, DownloadProgressListener listener) throws IOException {
        Request request = new Request.Builder()
            .url(downloadUrl)
            .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                return false;
            }

            ResponseBody body = response.body();
            if (body == null) {
                return false;
            }

            long totalBytes = body.contentLength();
            long downloadedBytes = 0;

            try (InputStream inputStream = body.byteStream();
                 FileOutputStream outputStream = new FileOutputStream(destinationPath)) {

                byte[] buffer = new byte[8192];
                int bytesRead;

                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                    downloadedBytes += bytesRead;

                    if (listener != null) {
                        int progress = totalBytes > 0 ? (int) Math.min(100L, (downloadedBytes * 100L) / totalBytes) : 0;
                        listener.onProgress(progress, downloadedBytes, totalBytes);
                    }
                }

                return true;
            }
        }
    }

    public interface DownloadProgressListener {
        void onProgress(int progress, long downloaded, long total);
    }
}
