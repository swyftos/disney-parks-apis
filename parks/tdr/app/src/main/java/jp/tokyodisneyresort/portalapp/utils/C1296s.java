package jp.tokyodisneyresort.portalapp.utils;

import android.content.Context;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.Locale;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroid/content/Context;", "", "fileName", "Ljava/io/File;", "b", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "srcFile", "destFile", "Lza/G;", "e", "(Ljava/io/File;Ljava/io/File;)V", "Lqb/E;", "body", "file", "g", "(Lqb/E;Ljava/io/File;)V", "Ljava/io/InputStream;", "inputStream", "Ljava/io/OutputStream;", "outputStream", "", "contentLength", "f", "(Ljava/io/InputStream;Ljava/io/OutputStream;J)V", "context", "d", "(Landroid/content/Context;)Ljava/lang/String;", "responseBody", "a", "(Lqb/E;)Ljava/lang/String;", "fileExtension", "c", "(Ljava/lang/String;)Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1296s {
    public static final String a(p050qb.E e) {
        p050qb.x a;
        String subtype;
        if (e != null && (a = e.getA()) != null && (subtype = a.getSubtype()) != null) {
            if (Ua.s.i0(subtype)) {
                subtype = null;
            }
            if (subtype != null) {
                return C1346t.a(subtype, "quicktime") ? "mov" : subtype;
            }
        }
        throw new IllegalArgumentException();
    }

    public static final File b(Context context, String fileName) {
        C1346t.f(context, "<this>");
        C1346t.f(fileName, "fileName");
        return new File(context.getFilesDir(), fileName);
    }

    public static final String c(String fileExtension) {
        C1346t.f(fileExtension, "fileExtension");
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtension.toLowerCase(Locale.ROOT);
        C1346t.e(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    public static final String d(Context context) {
        C1346t.f(context, "context");
        Date date = new Date();
        String string = context.getString(R.string.label_time_stamp);
        C1346t.e(string, "getString(...)");
        return M.a(date, string);
    }

    public static final void e(File srcFile, File destFile) {
        C1346t.f(srcFile, "srcFile");
        C1346t.f(destFile, "destFile");
        Ia.f.e(srcFile, destFile, true, 8192);
        srcFile.delete();
    }

    public static final void f(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        C1346t.f(inputStream, "inputStream");
        C1346t.f(outputStream, "outputStream");
        try {
            try {
                byte[] bArr = new byte[8192];
                long j2 = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        outputStream.flush();
                        inputStream.close();
                        outputStream.close();
                        return;
                    }
                    outputStream.write(bArr, 0, i);
                    j2 += (long) i;
                    Log.d("DiskUtil", "file request: " + j2 + " of " + j);
                }
            } catch (IOException e) {
                throw e;
            }
        } catch (Throwable th) {
            inputStream.close();
            outputStream.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0041  */
    public static final void g(p050qb.E body, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        C1346t.f(body, "body");
        C1346t.f(file, "file");
        InputStream inputStream = null;
        try {
            InputStream inputStreamByteStream = body.byteStream();
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    f(inputStreamByteStream, fileOutputStream, body.getContentLength());
                    if (inputStreamByteStream != null) {
                        inputStreamByteStream.close();
                    }
                    fileOutputStream.close();
                    body.close();
                } catch (Exception e) {
                    e = e;
                    inputStream = inputStreamByteStream;
                    try {
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        body.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamByteStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    body.close();
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }
}
