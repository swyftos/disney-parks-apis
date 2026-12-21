package N5;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FileStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f9258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f9259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f9260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f9261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f9262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f9263f;

    public f(Context context) {
        String str;
        File filesDir = context.getFilesDir();
        this.f9258a = filesDir;
        if (v()) {
            str = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator + u(Application.getProcessName());
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileQ = q(new File(filesDir, str));
        this.f9259b = fileQ;
        this.f9260c = q(new File(fileQ, "open-sessions"));
        this.f9261d = q(new File(fileQ, "reports"));
        this.f9262e = q(new File(fileQ, "priority-reports"));
        this.f9263f = q(new File(fileQ, "native-reports"));
    }

    private void a(File file) {
        if (file.exists() && s(file)) {
            F5.f.f().b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private File n(String str) {
        return r(new File(this.f9260c, str));
    }

    private static synchronized File q(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                F5.f.f().b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                F5.f.f().d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static File r(File file) {
        file.mkdirs();
        return file;
    }

    static boolean s(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                s(file2);
            }
        }
        return file.delete();
    }

    private static <T> List<T> t(T[] tArr) {
        return tArr == null ? Collections.EMPTY_LIST : Arrays.asList(tArr);
    }

    static String u(String str) {
        return str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    @SuppressLint({"AnnotateVersionCheck"})
    private static boolean v() {
        return true;
    }

    public void b() {
        a(new File(this.f9258a, ".com.google.firebase.crashlytics"));
        a(new File(this.f9258a, ".com.google.firebase.crashlytics-ndk"));
        if (v()) {
            a(new File(this.f9258a, ".com.google.firebase.crashlytics.files.v1"));
        }
    }

    public boolean c(String str) {
        return s(new File(this.f9260c, str));
    }

    public List<String> d() {
        return t(this.f9260c.list());
    }

    public File e(String str) {
        return new File(this.f9259b, str);
    }

    public List<File> f(FilenameFilter filenameFilter) {
        return t(this.f9259b.listFiles(filenameFilter));
    }

    public File g(String str) {
        return new File(this.f9263f, str);
    }

    public List<File> h() {
        return t(this.f9263f.listFiles());
    }

    public File i(String str) {
        return r(new File(n(str), "native"));
    }

    public File j(String str) {
        return new File(this.f9262e, str);
    }

    public List<File> k() {
        return t(this.f9262e.listFiles());
    }

    public File l(String str) {
        return new File(this.f9261d, str);
    }

    public List<File> m() {
        return t(this.f9261d.listFiles());
    }

    public File o(String str, String str2) {
        return new File(n(str), str2);
    }

    public List<File> p(String str, FilenameFilter filenameFilter) {
        return t(n(str).listFiles(filenameFilter));
    }
}
