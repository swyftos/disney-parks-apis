package com.snap.camerakit.internal;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fd5 implements wi2 {
    public final MediaCodec a;
    public ByteBuffer[] b;
    public ByteBuffer[] c;

    public fd5(MediaCodec mediaCodec) {
        this.a = mediaCodec;
        if (up3.a < 21) {
            this.b = mediaCodec.getInputBuffers();
            this.c = mediaCodec.getOutputBuffers();
        }
    }

    @Override // com.snap.camerakit.internal.wi2
    public final int a() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void b(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final ByteBuffer c(int i) {
        return up3.a >= 21 ? this.a.getOutputBuffer(i) : this.c[i];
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
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.wi2
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && up3.a < 21) {
                this.c = this.a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.snap.camerakit.internal.wi2
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void h(final rk0 rk0Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.snap.camerakit.internal.ed5
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.a.k(rk0Var, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void i(long j, int i, int i2, int i3) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void j(int i, b54 b54Var, long j) {
        this.a.queueSecureInputBuffer(i, 0, b54Var.g, j, 0);
    }

    public final void k(y82 y82Var, MediaCodec mediaCodec, long j, long j2) {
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
        this.b = null;
        this.c = null;
        this.a.release();
    }

    @Override // com.snap.camerakit.internal.wi2
    public final ByteBuffer a(int i) {
        return up3.a >= 21 ? this.a.getInputBuffer(i) : this.b[i];
    }

    @Override // com.snap.camerakit.internal.wi2
    public final void a(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
