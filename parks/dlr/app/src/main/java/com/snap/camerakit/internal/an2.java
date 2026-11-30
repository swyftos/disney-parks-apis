package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class an2 {
    public final String a;
    public final File b;
    public final t16 c;

    public an2(String str, File file, t16 t16Var) {
        this.a = str;
        this.b = file;
        this.c = t16Var;
    }

    public static final void b(AtomicBoolean atomicBoolean, zx2 zx2Var, FileLock fileLock, RandomAccessFile randomAccessFile, long j, an2 an2Var, l2 l2Var) throws IOException {
        vc0.j(atomicBoolean, "$leaseClosed");
        vc0.j(zx2Var, "$objectQueue");
        vc0.j(fileLock, "$lock");
        vc0.j(randomAccessFile, "$lockRaf");
        vc0.j(an2Var, "this$0");
        vc0.j(l2Var, "$callsite");
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                zx2Var.close();
                fileLock.release();
                randomAccessFile.close();
                long jNanoTime = System.nanoTime() - j;
                r90 r90Var = fu0.a;
                StringBuilder sb = new StringBuilder("Released [");
                sb.append(an2Var.a);
                sb.append("] queue lease for [");
                sb.append(!l2Var.a.isEmpty() ? (String) l2Var.a.get(0) : l2Var.toString());
                sb.append("] after [");
                sb.append(TimeUnit.NANOSECONDS.toMillis(jNanoTime));
                sb.append("ms]");
                r90Var.e("ObjectQueueLeaser", sb.toString(), new Object[0]);
            } catch (Throwable th) {
                fileLock.release();
                randomAccessFile.close();
                throw th;
            }
        }
    }

    public final e32 a(final l2 l2Var) throws InterruptedException, IOException {
        vc0.j(l2Var, "callsite");
        long jNanoTime = System.nanoTime();
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("Acquiring [");
        sb.append(this.a);
        sb.append("] queue lease for [");
        r90Var.e("ObjectQueueLeaser", vd5.a(sb, !l2Var.a.isEmpty() ? (String) l2Var.a.get(0) : l2Var.toString(), ']'), new Object[0]);
        final RandomAccessFile randomAccessFile = new RandomAccessFile(this.b, "rw");
        FileChannel channel = randomAccessFile.getChannel();
        vc0.i(channel, "lockRaf.channel");
        final FileLock fileLockA = vi3.a(channel);
        AtomicLong atomicLong = new AtomicLong();
        try {
            final zx2 zx2Var = (zx2) this.c.a(new tc2(atomicLong));
            zx2Var.iterator();
            final long jNanoTime2 = System.nanoTime();
            long j = jNanoTime2 - jNanoTime;
            StringBuilder sb2 = new StringBuilder("Acquired [");
            sb2.append(this.a);
            sb2.append("] queue lease for [");
            sb2.append(!l2Var.a.isEmpty() ? (String) l2Var.a.get(0) : l2Var.toString());
            sb2.append("] in [");
            sb2.append(TimeUnit.NANOSECONDS.toMillis(j));
            sb2.append("ms]");
            r90Var.e("ObjectQueueLeaser", sb2.toString(), new Object[0]);
            final AtomicBoolean atomicBoolean = new AtomicBoolean();
            return new e32(zx2Var, atomicLong, new Closeable() { // from class: com.snap.camerakit.internal.zm2
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    an2.b(atomicBoolean, zx2Var, fileLockA, randomAccessFile, jNanoTime2, this, l2Var);
                }
            });
        } catch (IOException e) {
            fileLockA.release();
            throw e;
        }
    }
}
