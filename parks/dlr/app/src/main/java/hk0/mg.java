package hk0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mg implements uh, Runnable {
    public final MediaCodec a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final ReentrantLock d;
    public Handler e;
    public wg f;
    public boolean g;

    public mg(MediaCodec mediaCodec) {
        Intrinsics.checkNotNullParameter(mediaCodec, "mediaCodec");
        this.a = mediaCodec;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new ReentrantLock(true);
    }

    @Override // hk0.uh
    public final void a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.configure(mediaFormat, surface, mediaCrypto, i);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void b(int i) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.releaseOutputBuffer(i, false);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final ByteBuffer c(int i) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.a.getInputBuffer(i);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final Surface d() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.g = true;
            Surface surfaceCreateInputSurface = this.a.createInputSurface();
            Intrinsics.checkNotNullExpressionValue(surfaceCreateInputSurface, "mediaCodec.createInputSurface()");
            return surfaceCreateInputSurface;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void e() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.signalEndOfInputStream();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final MediaFormat f() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            MediaFormat outputFormat = this.a.getOutputFormat();
            reentrantLock.unlock();
            Intrinsics.checkNotNullExpressionValue(outputFormat, "lock.withLock { mediaCodec.outputFormat }");
            return outputFormat;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // hk0.uh
    public final void g() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.b.set(false);
            this.a.flush();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final String getName() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            String name = this.a.getName();
            reentrantLock.unlock();
            Intrinsics.checkNotNullExpressionValue(name, "lock.withLock { mediaCodec.name }");
            return name;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        wg wgVar;
        int iA;
        wg wgVar2;
        while (this.b.get()) {
            try {
                if (!this.g && (iA = a(0L)) >= 0 && (wgVar2 = this.f) != null) {
                    wgVar2.a(this.a, iA);
                }
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                int iD = d(bufferInfo, 0L);
                if (iD == -2) {
                    wg wgVar3 = this.f;
                    if (wgVar3 != null) {
                        MediaCodec mediaCodec = this.a;
                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                        Intrinsics.checkNotNullExpressionValue(outputFormat, "mediaCodec.outputFormat");
                        wgVar3.c(mediaCodec, outputFormat);
                    }
                } else if (iD >= 0 && (wgVar = this.f) != null) {
                    wgVar.b(this.a, iD, bufferInfo);
                }
                if ((bufferInfo.flags & 4) != 0) {
                    this.b.set(false);
                } else {
                    Thread.sleep(3L);
                }
            } catch (Exception e) {
                wg wgVar4 = this.f;
                if (wgVar4 != null) {
                    wgVar4.d(this.a, e);
                }
                this.b.set(false);
            }
        }
    }

    @Override // hk0.uh
    public final int a(long j) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.b.get() ? this.a.dequeueInputBuffer(j) : -1;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void b() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.b.set(false);
            if (this.c.getAndSet(false)) {
                this.a.stop();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void c() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            if (!this.c.getAndSet(true)) {
                this.a.start();
            }
            this.b.set(true);
            if (this.f != null) {
                Handler handler = this.e;
                Intrinsics.checkNotNull(handler);
                handler.post(this);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final int d(MediaCodec.BufferInfo info, long j) {
        Intrinsics.checkNotNullParameter(info, "info");
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.b.get() ? this.a.dequeueOutputBuffer(info, j) : -1;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void e(int i, int i2, long j, int i3) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.queueInputBuffer(i, 0, i2, j, i3);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void f(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.setInputSurface(surface);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void g(aa aaVar, Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.e = handler;
            this.f = aaVar;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final ByteBuffer a(int i) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.a.getOutputBuffer(i);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void a() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.release();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // hk0.uh
    public final void a(Bundle bundle) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.a.setParameters(bundle);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
