package Q1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: CopyLock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Lock> f10043e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f10044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f10045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileChannel f10047d;

    public a(String str, File file, boolean z10) {
        File file2 = new File(file, str + ".lck");
        this.f10044a = file2;
        this.f10045b = a(file2.getAbsolutePath());
        this.f10046c = z10;
    }

    private static Lock a(String str) {
        Lock reentrantLock;
        Map<String, Lock> map = f10043e;
        synchronized (map) {
            try {
                reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return reentrantLock;
    }

    public void b() {
        this.f10045b.lock();
        if (this.f10046c) {
            try {
                FileChannel channel = new FileOutputStream(this.f10044a).getChannel();
                this.f10047d = channel;
                channel.lock();
            } catch (IOException e10) {
                throw new IllegalStateException("Unable to grab copy lock.", e10);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.f10047d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f10045b.unlock();
    }
}
