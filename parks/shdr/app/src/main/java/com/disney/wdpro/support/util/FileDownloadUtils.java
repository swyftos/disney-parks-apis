package com.disney.wdpro.support.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class FileDownloadUtils {
    private static final int DOWNLOAD_EXPIRATION_TIME = 15000;
    private static final String SUFFIX = ".temp";

    public static String downloadResource(String str, Context context, String... strArr) {
        File fileFromUrl;
        if (TextUtils.isEmpty(str) || (fileFromUrl = getFileFromUrl(str, context, strArr)) == null) {
            return null;
        }
        HttpURLConnection connection = getConnection(str);
        try {
            if (connection == null) {
                return null;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(connection.getInputStream());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileFromUrl);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                String absolutePath = fileFromUrl.getAbsolutePath();
                                fileOutputStream.close();
                                bufferedInputStream.close();
                                connection.disconnect();
                                return absolutePath;
                            }
                            fileOutputStream.write(bArr, 0, i);
                            try {
                                bufferedInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    bufferedInputStream.close();
                    throw th4;
                }
            } catch (IOException e) {
                ExceptionHandler.normal(e).handleException();
                connection.disconnect();
                return null;
            }
        } catch (Throwable th5) {
            connection.disconnect();
            throw th5;
        }
    }

    private static HttpURLConnection getConnection(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() != 200) {
                return null;
            }
            return httpURLConnection;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            return null;
        }
    }

    private static File getFileFromUrl(String str, Context context, String... strArr) {
        try {
            String fileNameFromUrl = getFileNameFromUrl(str);
            if (fileNameFromUrl == null) {
                return null;
            }
            makeFilesDirFolder(context, strArr);
            File file = new File(getFilesDirPath(context, strArr), fileNameFromUrl + SUFFIX);
            if (file.exists()) {
                file.delete();
            }
            if (file.createNewFile()) {
                return file;
            }
            return null;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            return null;
        }
    }

    public static String getFileNameFromUrl(String str) {
        if (str == null || !str.contains("/") || str.length() <= 1) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    private static String getFilesDirPath(Context context, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(context.getFilesDir().getAbsolutePath());
        for (String str : strArr) {
            stringBuffer.append(File.separator);
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static Bitmap getShotAtTimeFromLocalVideo(String str, long j) {
        if (TextUtils.isEmpty(str) || !isLocalFileExist(str)) {
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime(j * 1000, 2);
    }

    public static Bitmap getShotFromLocalVideo(String str) {
        if (TextUtils.isEmpty(str) || !isLocalFileExist(str)) {
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        return mediaMetadataRetriever.getFrameAtTime();
    }

    public static boolean isLocalFileExist(String str) {
        return new File(str).exists();
    }

    private static void makeFilesDirFolder(Context context, String... strArr) {
        File file = new File(getFilesDirPath(context, strArr));
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private static void renameFile(String str) {
        if (str == null || !str.contains(SUFFIX)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            File file2 = new File(str.substring(0, str.lastIndexOf(SUFFIX)));
            if (file2.exists()) {
                file2.delete();
            }
            file.renameTo(file2);
        }
    }

    public static String renameFileName(String str) {
        if (str == null || !str.contains(SUFFIX)) {
            return null;
        }
        renameFile(str);
        return str.substring(0, str.lastIndexOf(SUFFIX));
    }
}
