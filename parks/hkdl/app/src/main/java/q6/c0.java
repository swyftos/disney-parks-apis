package q6;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import z5.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c0 implements m {
    private final MediaCodec a;
    private final k b;

    public static class b implements m.b {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // q6.m.b
        @SuppressLint({"WrongConstant"})
        public m a(m.a aVar) throws Throwable {
            MediaCodec mediaCodec = null;
            Object[] objArr = 0;
            try {
                MediaCodec mediaCodecC = c(aVar);
                try {
                    p0.a("configureCodec");
                    Surface surface = aVar.d;
                    mediaCodecC.configure(aVar.b, surface, aVar.e, (surface == null && aVar.a.k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    p0.b();
                    p0.a("startCodec");
                    mediaCodecC.start();
                    p0.b();
                    return new c0(mediaCodecC, aVar.f);
                } catch (IOException | RuntimeException e) {
                    e = e;
                    mediaCodec = mediaCodecC;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException | RuntimeException e2) {
                e = e2;
            }
        }

        protected MediaCodec c(m.a aVar) throws IOException {
            com.google.common.base.p.s(aVar.a);
            String str = aVar.a.a;
            p0.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            p0.b();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void t(c0 c0Var, m.d dVar, MediaCodec mediaCodec, long j, long j2) {
        c0Var.getClass();
        dVar.a(c0Var, j, j2);
    }

    @Override // q6.m
    public void a(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // q6.m
    public void b(int i, int i2, e6.c cVar, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, cVar.a(), j, i3);
    }

    @Override // q6.m
    public void c(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // q6.m
    public void d(List<String> list) {
        this.a.subscribeToVendorParameters(list);
    }

    @Override // q6.m
    public void f(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // q6.m
    public void flush() {
        this.a.flush();
    }

    @Override // q6.m
    public boolean g() {
        return false;
    }

    @Override // q6.m
    public void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // q6.m
    public int j(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // q6.m
    public void k(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // q6.m
    public void l(final m.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: q6.b0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                c0.t(this.a, dVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // q6.m
    public MediaFormat m() {
        return this.a.getOutputFormat();
    }

    @Override // q6.m
    public void n() {
        this.a.detachOutputSurface();
    }

    @Override // q6.m
    public void o(List<String> list) {
        this.a.unsubscribeFromVendorParameters(list);
    }

    @Override // q6.m
    public ByteBuffer p(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // q6.m
    public void q(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // q6.m
    public int r() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // q6.m
    public void release() {
        k kVar;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                this.a.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (kVar = this.b) != null) {
                kVar.d(this.a);
            }
            this.a.release();
        }
    }

    @Override // q6.m
    public ByteBuffer s(int i) {
        return this.a.getOutputBuffer(i);
    }

    private c0(MediaCodec mediaCodec, k kVar) {
        this.a = mediaCodec;
        this.b = kVar;
        if (Build.VERSION.SDK_INT < 35 || kVar == null) {
            return;
        }
        kVar.b(mediaCodec);
    }
}
