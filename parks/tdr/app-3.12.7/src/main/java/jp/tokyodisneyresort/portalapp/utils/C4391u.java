package jp.tokyodisneyresort.portalapp.utils;

import android.content.Context;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.Locale;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.utils.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DiskUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroid/content/Context;", "", "fileName", "Ljava/io/File;", "c", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "srcFile", "destFile", "Lza/G;", "f", "(Ljava/io/File;Ljava/io/File;)V", "Lqb/E;", "body", "file", "g", "(Lqb/E;Ljava/io/File;)V", "Ljava/io/InputStream;", "inputStream", "Ljava/io/OutputStream;", "outputStream", "a", "(Ljava/io/InputStream;Ljava/io/OutputStream;)V", "context", "e", "(Landroid/content/Context;)Ljava/lang/String;", "responseBody", "b", "(Lqb/E;)Ljava/lang/String;", "fileExtension", "d", "(Ljava/lang/String;)Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4391u {
    private static final void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i10);
        }
    }

    public static final String b(p221qb.E e10) {
        p221qb.x f50543a;
        String subtype;
        if (e10 != null && (f50543a = e10.getF50543a()) != null && (subtype = f50543a.getSubtype()) != null) {
            if (Ua.s.i0(subtype)) {
                subtype = null;
            }
            if (subtype != null) {
                return C4448t.a(subtype, "quicktime") ? "mov" : subtype;
            }
        }
        throw new IllegalArgumentException();
    }

    public static final File c(Context context, String fileName) {
        C4448t.f(context, "<this>");
        C4448t.f(fileName, "fileName");
        return new File(context.getFilesDir(), fileName);
    }

    public static final String d(String fileExtension) {
        C4448t.f(fileExtension, "fileExtension");
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtension.toLowerCase(Locale.ROOT);
        C4448t.e(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    public static final String e(Context context) {
        C4448t.f(context, "context");
        Date date = new Date();
        String string = context.getString(R$string.label_time_stamp);
        C4448t.e(string, "getString(...)");
        return O.a(date, string);
    }

    public static final void f(File srcFile, File destFile) {
        C4448t.f(srcFile, "srcFile");
        C4448t.f(destFile, "destFile");
        Ia.f.e(srcFile, destFile, true, 8192);
        srcFile.delete();
    }

    public static final void g(p221qb.E body, File file) throws IOException {
        C4448t.f(body, "body");
        C4448t.f(file, "file");
        try {
            InputStream inputStreamByteStream = body.byteStream();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    a(inputStreamByteStream, fileOutputStream);
                    p337za.G g10 = p337za.G.f62060a;
                    Ia.b.a(fileOutputStream, null);
                    Ia.b.a(inputStreamByteStream, null);
                    Ia.b.a(body, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Ia.b.a(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    Ia.b.a(inputStreamByteStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                Ia.b.a(body, th5);
                throw th6;
            }
        }
    }
}
