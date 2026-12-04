package Ia;

import Ua.s;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.io.FileAlreadyExistsException;
import p032kotlin.io.FileSystemException;
import p032kotlin.io.NoSuchFileException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0012\u001a\u00020\r*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Ljava/io/File;", "target", "", "overwrite", "", "bufferSize", "e", "(Ljava/io/File;Ljava/io/File;ZI)Ljava/io/File;", "f", "(Ljava/io/File;)Z", "relative", "h", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "i", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "g", "(Ljava/io/File;)Ljava/lang/String;", "extension", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/io/FilesKt")
public class j extends i {
    public static File e(File file, File target, boolean z, int i) throws IOException {
        C1346t.f(file, "<this>");
        C1346t.f(target, "target");
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (target.exists()) {
            if (!z) {
                throw new FileAlreadyExistsException(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new FileAlreadyExistsException(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (target.mkdirs()) {
                return target;
            }
            throw new FileSystemException(file, target, "Failed to create target directory.");
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(target);
            try {
                a.a(fileInputStream, fileOutputStream, i);
                b.a(fileOutputStream, null);
                b.a(fileInputStream, null);
                return target;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.a(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                b.a(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static boolean f(File file) {
        C1346t.f(file, "<this>");
        while (true) {
            boolean z = true;
            for (File file2 : i.d(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static String g(File file) {
        C1346t.f(file, "<this>");
        String name = file.getName();
        C1346t.e(name, "getName(...)");
        return s.T0(name, '.', "");
    }

    public static final File h(File file, File relative) {
        C1346t.f(file, "<this>");
        C1346t.f(relative, "relative");
        if (g.b(relative)) {
            return relative;
        }
        String string = file.toString();
        C1346t.e(string, "toString(...)");
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!s.W(string, c, false, 2, null)) {
                return new File(string + c + relative);
            }
        }
        return new File(string + relative);
    }

    public static File i(File file, String relative) {
        C1346t.f(file, "<this>");
        C1346t.f(relative, "relative");
        return h(file, new File(relative));
    }
}
