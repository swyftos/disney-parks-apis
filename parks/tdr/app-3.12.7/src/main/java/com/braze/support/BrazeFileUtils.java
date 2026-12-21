package com.braze.support;

import Ua.C1878d;
import android.content.res.AssetManager;
import android.net.TrafficStats;
import android.net.Uri;
import com.braze.Braze;
import com.braze.communication.g;
import com.braze.support.BrazeFileUtils;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\t\u0010\b\u001aO\u0010\u0012\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0010j\u0002`\u00110\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0016\u001a\u00020\n*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljava/io/File;", "fileOrDirectory", "Lza/G;", "deleteFileOrDirectory", "(Ljava/io/File;)V", "Landroid/net/Uri;", "", "isRemoteUri", "(Landroid/net/Uri;)Z", "isLocalUri", "", "downloadDirectoryAbsolutePath", "remoteFileUrl", "outputFilename", "extension", "Lza/q;", "", "Lcom/braze/communication/HttpHeaders;", "downloadFileToPath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lza/q;", "Landroid/content/res/AssetManager;", "assetPath", "getAssetFileStringContents", "(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "", "REMOTE_SCHEMES", "Ljava/util/List;", "android-sdk-base_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BrazeFileUtils {
    private static final String TAG = BrazeLogger.INSTANCE.getBrazeLogTag("BrazeFileUtils");
    public static final List<String> REMOTE_SCHEMES = C4423q.n("http", "https", "ftp", "ftps", "about", "javascript");

    public static final void deleteFileOrDirectory(final File fileOrDirectory) {
        C4448t.f(fileOrDirectory, "fileOrDirectory");
        if (Ia.f.f(fileOrDirectory)) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.a
            @Override // Ka.a
            public final Object invoke() {
                return BrazeFileUtils.deleteFileOrDirectory$lambda$0(fileOrDirectory);
            }
        }, 12, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deleteFileOrDirectory$lambda$0(File file) {
        return "Could not recursively delete " + file.getName();
    }

    public static final p337za.q<File, Map<String, String>> downloadFileToPath(String downloadDirectoryAbsolutePath, final String remoteFileUrl, String outputFilename, String str) throws Exception {
        Exception exc;
        Throwable th;
        C4448t.f(downloadDirectoryAbsolutePath, "downloadDirectoryAbsolutePath");
        C4448t.f(remoteFileUrl, "remoteFileUrl");
        C4448t.f(outputFilename, "outputFilename");
        TrafficStats.setThreadStatsTag(1337);
        if (Braze.INSTANCE.getOutboundNetworkRequestsOffline()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.g
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeFileUtils.downloadFileToPath$lambda$7(remoteFileUrl);
                }
            }, 12, (Object) null);
            throw new Exception("SDK is offline. File not downloaded for url: " + remoteFileUrl);
        }
        if (Ua.s.i0(downloadDirectoryAbsolutePath)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.f
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeFileUtils.downloadFileToPath$lambda$8();
                }
            }, 12, (Object) null);
            throw new Exception("Download directory is blank. File not downloaded.");
        }
        if (Ua.s.i0(remoteFileUrl)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.e
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeFileUtils.downloadFileToPath$lambda$9();
                }
            }, 12, (Object) null);
            throw new Exception("Zip file url is blank. File not downloaded.");
        }
        if (Ua.s.i0(outputFilename)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.d
                @Override // Ka.a
                public final Object invoke() {
                    return BrazeFileUtils.downloadFileToPath$lambda$10();
                }
            }, 12, (Object) null);
            throw new Exception("Output filename is blank. File not downloaded.");
        }
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                new File(downloadDirectoryAbsolutePath).mkdirs();
                if (str != null && !Ua.s.i0(str)) {
                    outputFilename = outputFilename + str;
                }
                File file = new File(downloadDirectoryAbsolutePath, outputFilename);
                HttpURLConnection httpURLConnectionA = g.f23785a.a(new URL(remoteFileUrl));
                try {
                    final int responseCode = httpURLConnectionA.getResponseCode();
                    if (responseCode != 200) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.b
                            @Override // Ka.a
                            public final Object invoke() {
                                return BrazeFileUtils.downloadFileToPath$lambda$11(responseCode, remoteFileUrl);
                            }
                        }, 14, (Object) null);
                        throw new Exception("HTTP response code was " + responseCode + ". File with url " + remoteFileUrl + " could not be downloaded.");
                    }
                    DataInputStream dataInputStream = new DataInputStream(httpURLConnectionA.getInputStream());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            Ia.a.b(dataInputStream, fileOutputStream, 0, 2, null);
                            Ia.b.a(fileOutputStream, null);
                            Ia.b.a(dataInputStream, null);
                            Map<String, List<String>> headerFields = httpURLConnectionA.getHeaderFields();
                            C4448t.e(headerFields, "getHeaderFields(...)");
                            LinkedHashMap linkedHashMapA = q.a(headerFields);
                            httpURLConnectionA.disconnect();
                            return new p337za.q<>(file, linkedHashMapA);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                Ia.b.a(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            Ia.b.a(dataInputStream, th4);
                            throw th5;
                        }
                    }
                } catch (Exception e10) {
                    exc = e10;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: b3.c
                        @Override // Ka.a
                        public final Object invoke() {
                            return BrazeFileUtils.downloadFileToPath$lambda$14(remoteFileUrl);
                        }
                    }, 8, (Object) null);
                    throw new Exception("Exception during download of file from url : " + remoteFileUrl);
                } catch (Throwable th6) {
                    httpURLConnection = httpURLConnectionA;
                    th = th6;
                    if (httpURLConnection == null) {
                        throw th;
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    public static /* synthetic */ p337za.q downloadFileToPath$default(String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = null;
        }
        return downloadFileToPath(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$10() {
        return "Output filename null or blank. File not downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$11(int i10, String str) {
        return "HTTP response code was " + i10 + ". File with url " + str + " could not be downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$14(String str) {
        return "Exception during download of file from url : " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$7(String str) {
        return "SDK is offline. File not downloaded for url: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$8() {
        return "Download directory null or blank. File not downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String downloadFileToPath$lambda$9() {
        return "Zip file url null or blank. File not downloaded.";
    }

    public static final String getAssetFileStringContents(AssetManager assetManager, String assetPath) {
        C4448t.f(assetManager, "<this>");
        C4448t.f(assetPath, "assetPath");
        InputStream inputStreamOpen = assetManager.open(assetPath);
        C4448t.e(inputStreamOpen, "open(...)");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, C1878d.UTF_8), 8192);
        try {
            String strC = Ia.k.c(bufferedReader);
            Ia.b.a(bufferedReader, null);
            return strC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static final boolean isLocalUri(Uri uri) {
        C4448t.f(uri, "<this>");
        String scheme = uri.getScheme();
        return scheme == null || Ua.s.i0(scheme) || C4448t.a(scheme, "file");
    }

    public static final boolean isRemoteUri(Uri uri) {
        C4448t.f(uri, "<this>");
        String scheme = uri.getScheme();
        if (scheme != null && !Ua.s.i0(scheme)) {
            return REMOTE_SCHEMES.contains(scheme);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: b3.h
            @Override // Ka.a
            public final Object invoke() {
                return BrazeFileUtils.isRemoteUri$lambda$6();
            }
        }, 12, (Object) null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String isRemoteUri$lambda$6() {
        return "Null or blank Uri scheme.";
    }
}
