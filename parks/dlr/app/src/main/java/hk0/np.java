package hk0;

import android.media.AudioTimestamp;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class np implements bg {
    public static final AtomicLong c = new AtomicLong();
    public final yk a;
    public final long b;

    public np(yk ykVar, long j) {
        this.a = ykVar;
        this.b = j;
    }

    @Override // hk0.bg
    public final int a(byte[] buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        try {
            BlockingQueue blockingQueue = (BlockingQueue) this.a.b.get(Long.valueOf(this.b));
            if (blockingQueue == null) {
                throw new IllegalStateException("MultipleAudioRecord has not been registered!");
            }
            h5 h5Var = (h5) blockingQueue.take();
            if (h5Var == null) {
                return -3;
            }
            int iMin = Math.min(i, h5Var.b);
            System.arraycopy(h5Var.a, 0, buffer, 0, iMin);
            return iMin;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -3;
        }
    }

    @Override // hk0.bg
    public final int b(byte[] buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        throw new UnsupportedOperationException("Not support for argument @readMode");
    }

    @Override // hk0.bg
    public final int c() {
        return this.a.c();
    }

    @Override // hk0.bg
    public final int d() {
        return this.a.d();
    }

    @Override // hk0.bg
    public final int e(AudioTimestamp audioTimestamp) {
        Intrinsics.checkNotNullParameter(audioTimestamp, "audioTimestamp");
        return -3;
    }

    @Override // hk0.bg
    public final boolean f() {
        return false;
    }

    @Override // hk0.bg
    public final int g() {
        return this.a.a();
    }

    @Override // hk0.bg
    public final void b() {
        yk ykVar = this.a;
        long j = this.b;
        synchronized (ykVar) {
            if (!ykVar.b.containsKey(Long.valueOf(j))) {
                throw new IllegalStateException("MultipleAudioRecord: " + j + " has been unregistered!");
            }
            String.format("MultipleAudioRecord: %d has been stopped, left memory usage: %d KB", Long.valueOf(j), Integer.valueOf((((BlockingQueue) ykVar.b.get(Long.valueOf(j))).size() * ykVar.a) / 1024));
            Object[] args = new Object[0];
            Intrinsics.checkNotNullParameter(args, "args");
            ykVar.b.remove(Long.valueOf(j));
            if (ykVar.h == yj.STARTED && ykVar.b.isEmpty()) {
                ykVar.d = true;
                ykVar.h = yj.STOPPED;
            }
        }
    }

    @Override // hk0.bg
    public final int c(ByteBuffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        throw new UnsupportedOperationException("Not support for argument @ByteBuffer");
    }

    @Override // hk0.bg
    public final int d(ByteBuffer buffer, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        throw new UnsupportedOperationException("Not support for argument @ByteBuffer and @readMode");
    }

    @Override // hk0.bg
    public final void e() {
        yk ykVar = this.a;
        long j = this.b;
        synchronized (ykVar) {
            try {
                if (ykVar.h == yj.INVALID) {
                    throw new IllegalStateException("Must initialize mAudioRecord before starting!");
                }
                if (ykVar.b.containsKey(Long.valueOf(j))) {
                    throw new IllegalStateException("MultipleAudioRecord: " + j + " has been registered!");
                }
                ykVar.b.put(Long.valueOf(j), new LinkedBlockingQueue());
                yj yjVar = ykVar.h;
                if (yjVar == yj.INITIALIZED || yjVar == yj.STOPPED) {
                    ykVar.d = false;
                    ykVar.e.execute(ykVar.g);
                    ykVar.h = yj.STARTED;
                    Object[] args = new Object[0];
                    Intrinsics.checkNotNullParameter(args, "args");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // hk0.bg
    public final void a() {
        this.a.e();
    }
}
