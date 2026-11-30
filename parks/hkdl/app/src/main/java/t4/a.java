package t4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f21967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f21968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f21969c;

    public a(File file) {
        this.f21967a = file;
        this.f21968b = new File(file.getPath() + ".new");
        this.f21969c = new File(file.getPath() + ".bak");
    }

    private static void c(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            file2.toString();
        }
        if (file.renameTo(file2)) {
            return;
        }
        file.toString();
        file2.toString();
    }

    private static boolean e(FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void a(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        e(fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (IOException unused) {
        }
        if (this.f21968b.delete()) {
            return;
        }
        Objects.toString(this.f21968b);
    }

    public void b(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        e(fileOutputStream);
        try {
            fileOutputStream.close();
        } catch (IOException unused) {
        }
        c(this.f21968b, this.f21967a);
    }

    public FileOutputStream d() throws IOException {
        if (this.f21969c.exists()) {
            c(this.f21969c, this.f21967a);
        }
        try {
            return new FileOutputStream(this.f21968b);
        } catch (FileNotFoundException unused) {
            if (!this.f21968b.getParentFile().mkdirs()) {
                throw new IOException("Failed to create directory for " + this.f21968b);
            }
            try {
                return new FileOutputStream(this.f21968b);
            } catch (FileNotFoundException e7) {
                throw new IOException("Failed to create new file " + this.f21968b, e7);
            }
        }
    }
}
