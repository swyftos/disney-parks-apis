package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q1 implements wi2 {
    public final MediaCodec a;
    public final q60 b;
    public final iw c;
    public final boolean d;
    public boolean e;
    public int f = 0;

    public q1(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z) {
        this.a = mediaCodec;
        this.b = new q60(handlerThread);
        this.c = new iw(mediaCodec, handlerThread2);
        this.d = z;
    }

    public static void k(q1 q1Var, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        q1Var.b.d(q1Var.a);
        to1.b("configureCodec");
        q1Var.a.configure(mediaFormat, surface, mediaCrypto, 0);
        to1.a();
        iw iwVar = q1Var.c;
        if (!iwVar.f) {
            iwVar.b.start();
            iwVar.c = new hb(iwVar, iwVar.b.getLooper());
            iwVar.f = true;
        }
        to1.b("startCodec");
        q1Var.a.start();
        to1.a();
        q1Var.f = 1;
    }

    @Override // com.snap.camerakit.internal.wi2
    public final int a() {
        q60 q60Var = this.b;
        synchronized (q60Var.a) {
            try {
                int i = -1;
                if (q60Var.k <= 0 && !q60Var.l) {
                    IllegalStateException illegalStateException = q60Var.m;
                    if (illegalStateException != null) {
                        q60Var.m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = q60Var.j;
                    if (codecException != null) {
                        q60Var.j = null;
                        throw codecException;
                    }
                    pg1 pg1Var = q60Var.d;
                    int i2 = pg1Var.c;
                    if (i2 != 0) {
                        if (i2 == 0) {
                            throw new NoSuchElementException();
                        }
                        int[] iArr = pg1Var.d;
                        int i3 = pg1Var.a;
                        i = iArr[i3];
                        pg1Var.a = (i3 + 1) & pg1Var.e;
                        pg1Var.c = i2 - 1;
                    }
                    return i;
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void b(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final ByteBuffer c(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void d(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void e(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void f(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void flush() {
        this.c.a();
        this.a.flush();
        if (!this.d) {
            this.b.b(this.a);
        } else {
            this.b.b(null);
            this.a.start();
        }
    }

    @Override // com.snap.camerakit.internal.wi2
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        return this.b.a(bufferInfo);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final MediaFormat getOutputFormat() {
        MediaFormat mediaFormat;
        q60 q60Var = this.b;
        synchronized (q60Var.a) {
            try {
                mediaFormat = q60Var.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void h(final rk0 rk0Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.snap.camerakit.internal.j1
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.a.l(rk0Var, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void i(long j, int i, int i2, int i3) {
        iw iwVar = this.c;
        RuntimeException runtimeException = (RuntimeException) iwVar.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        tl tlVarE = iw.e();
        tlVarE.a = i;
        tlVarE.b = i2;
        tlVarE.d = j;
        tlVarE.e = i3;
        hb hbVar = iwVar.c;
        int i4 = up3.a;
        hbVar.obtainMessage(0, tlVarE).sendToTarget();
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void j(int i, b54 b54Var, long j) {
        this.c.b(i, b54Var, j);
    }

    public final void l(y82 y82Var, MediaCodec mediaCodec, long j, long j2) {
        rk0 rk0Var = (rk0) y82Var;
        rk0Var.getClass();
        if (up3.a < 30) {
            rk0Var.a.sendMessageAtFrontOfQueue(Message.obtain(rk0Var.a, 0, (int) (j >> 32), (int) j));
            return;
        }
        fv0 fv0Var = rk0Var.b;
        if (rk0Var != fv0Var.j1) {
            return;
        }
        if (j == LongCompanionObject.MAX_VALUE) {
            fv0Var.w0 = true;
            return;
        }
        try {
            fv0Var.O(j);
            fv0Var.o0();
            fv0Var.y0.getClass();
            fv0Var.R0 = true;
            if (!fv0Var.P0) {
                fv0Var.P0 = true;
                fv0Var.F0.g(fv0Var.L0);
                fv0Var.N0 = true;
            }
            fv0Var.B(j);
        } catch (mi1 e) {
            rk0Var.b.x0 = e;
        }
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void release() {
        try {
            if (this.f == 1) {
                iw iwVar = this.c;
                if (iwVar.f) {
                    iwVar.a();
                    iwVar.b.quit();
                }
                iwVar.f = false;
                q60 q60Var = this.b;
                synchronized (q60Var.a) {
                    try {
                        q60Var.l = true;
                        q60Var.b.quit();
                        if (!q60Var.g.isEmpty()) {
                            q60Var.i = (MediaFormat) q60Var.g.getLast();
                        }
                        pg1 pg1Var = q60Var.d;
                        pg1Var.a = 0;
                        pg1Var.b = -1;
                        pg1Var.c = 0;
                        pg1 pg1Var2 = q60Var.e;
                        pg1Var2.a = 0;
                        pg1Var2.b = -1;
                        pg1Var2.c = 0;
                        q60Var.f.clear();
                        q60Var.g.clear();
                        q60Var.j = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f = 2;
            if (this.e) {
                return;
            }
            this.a.release();
            this.e = true;
        } catch (Throwable th2) {
            if (!this.e) {
                this.a.release();
                this.e = true;
            }
            throw th2;
        }
    }

    @Override // com.snap.camerakit.internal.wi2
    public final ByteBuffer a(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void a(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
