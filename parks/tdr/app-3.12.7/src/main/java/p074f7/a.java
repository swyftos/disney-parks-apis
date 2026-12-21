package p074f7;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: RealmThreadPoolExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f33366d = a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ReentrantLock f33368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Condition f33369c;

    /* JADX INFO: renamed from: f7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealmThreadPoolExecutor.java */
    class C0331a implements FileFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Pattern f33370a;

        C0331a(Pattern pattern) {
            this.f33370a = pattern;
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return this.f33370a.matcher(file.getName()).matches();
        }
    }

    private a(int i10, int i11) {
        super(i10, i11, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(100));
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f33368b = reentrantLock;
        this.f33369c = reentrantLock.newCondition();
    }

    @SuppressFBWarnings({"DMI_HARDCODED_ABSOLUTE_FILENAME"})
    private static int a() {
        int iC = c("/sys/devices/system/cpu/", "cpu[0-9]+");
        if (iC <= 0) {
            iC = Runtime.getRuntime().availableProcessors();
        }
        if (iC <= 0) {
            return 1;
        }
        return (iC * 2) + 1;
    }

    private static int c(String str, String str2) {
        try {
            File[] fileArrListFiles = new File(str).listFiles(new C0331a(Pattern.compile(str2)));
            if (fileArrListFiles == null) {
                return 0;
            }
            return fileArrListFiles.length;
        } catch (SecurityException unused) {
            return 0;
        }
    }

    public static a h() {
        int i10 = f33366d;
        return new a(i10, i10);
    }

    public static a k() {
        return new a(1, 1);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.f33368b.lock();
        while (this.f33367a) {
            try {
                try {
                    this.f33369c.await();
                } catch (InterruptedException unused) {
                    thread.interrupt();
                    this.f33368b.unlock();
                    return;
                }
            } catch (Throwable th) {
                this.f33368b.unlock();
                throw th;
            }
        }
        this.f33368b.unlock();
    }
}
