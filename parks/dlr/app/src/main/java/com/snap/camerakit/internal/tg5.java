package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tg5 {
    public final ec2 a;
    public final r8 b;
    public final ec2 c;
    public final hx d;
    public final AtomicReference e;
    public long f;
    public long g;

    /* JADX WARN: Multi-variable type inference failed */
    public tg5(hc hcVar, hc hcVar2, hx hxVar) {
        ec6 ec6Var = ec6.a;
        this.a = (ec2) hcVar;
        this.b = ec6Var;
        this.c = (ec2) hcVar2;
        this.d = hxVar;
        this.e = new AtomicReference();
        this.f = Long.MIN_VALUE;
    }

    public static final void b(AtomicBoolean atomicBoolean, tg5 tg5Var) {
        vc0.j(atomicBoolean, "$closed");
        vc0.j(tg5Var, "this$0");
        if (atomicBoolean.compareAndSet(false, true)) {
            synchronized (tg5Var.e) {
                try {
                    long j = tg5Var.g - 1;
                    tg5Var.g = j;
                    if (j == 0) {
                        r8 r8Var = tg5Var.b;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        long jA = r8Var.a(timeUnit);
                        o5 o5Var = (o5) tg5Var.e.getAndSet(null);
                        if (o5Var != null) {
                            File file = ((wz3) o5Var.a).a;
                            r90 r90Var = fu0.a;
                            String str = rq5.a;
                            r90Var.a(str, "Closing DiskLruCache instance opened in [" + file + ']', new Object[0]);
                            try {
                                ((wz3) o5Var.a).close();
                                ((FileLock) o5Var.b).release();
                                ((RandomAccessFile) o5Var.c).close();
                                long jA2 = tg5Var.b.a(timeUnit);
                                r90Var.a(str, "Closed DiskLruCache instance opened in [" + file + "] in [" + (jA2 - jA) + "ms] after using it for [" + (jA2 - tg5Var.f) + "ms]", new Object[0]);
                            } catch (Throwable th) {
                                ((FileLock) o5Var.b).release();
                                ((RandomAccessFile) o5Var.c).close();
                                long jA3 = tg5Var.b.a(TimeUnit.MILLISECONDS);
                                long j2 = jA3 - jA;
                                long j3 = jA3 - tg5Var.f;
                                fu0.a.a(rq5.a, "Closed DiskLruCache instance opened in [" + file + "] in [" + j2 + "ms] after using it for [" + j3 + "ms]", new Object[0]);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    public final y56 a() {
        wz3 wz3Var;
        ne.b();
        synchronized (this.e) {
            try {
                long j = this.g;
                this.g = 1 + j;
                if (j == 0) {
                    try {
                        r8 r8Var = this.b;
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        long jA = r8Var.a(timeUnit);
                        File file = (File) this.c.a();
                        long jLongValue = ((Number) this.a.a()).longValue();
                        r90 r90Var = fu0.a;
                        String str = rq5.a;
                        r90Var.a(str, "Opening a new DiskLruCache instance in [" + file + "] with max size [" + jLongValue + "] bytes", new Object[0]);
                        if (!file.exists() && !file.mkdirs()) {
                            throw new IOException("Failed ot create cache directory in [" + file + ']');
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "lock"), "rw");
                        FileChannel channel = randomAccessFile.getChannel();
                        vc0.i(channel, "lockRaf.channel");
                        FileLock fileLockA = vi3.a(channel);
                        wz3 wz3VarA = wz3.a(file, jLongValue);
                        this.d.a(wz3VarA);
                        this.f = this.b.a(timeUnit);
                        this.e.set(new o5(wz3VarA, fileLockA, randomAccessFile));
                        r90Var.a(str, "Opened a new DiskLruCache instance in [" + file + "] in [" + (this.b.a(timeUnit) - jA) + "ms]", new Object[0]);
                    } catch (IOException e) {
                        fu0.a.d(rq5.a, e, "Failure while opening DiskLruCache instance", new Object[0]);
                        this.g--;
                        throw e;
                    }
                }
                o5 o5Var = (o5) this.e.get();
                if (o5Var == null || (wz3Var = (wz3) o5Var.a) == null) {
                    throw new IllegalStateException("Expected DiskLruCache state to be not null at reference count: [" + this.g + ']');
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        return new y56(wz3Var, new Closeable() { // from class: com.snap.camerakit.internal.sg5
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                tg5.b(atomicBoolean, this);
            }
        });
    }
}
