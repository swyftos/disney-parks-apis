package u6;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import h6.m0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c0 implements m {
    private final MediaCodec a;
    private final k b;

    public static class b implements m.b {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // u6.m.b
        @SuppressLint({"WrongConstant"})
        public m b(m.a aVar) throws Throwable {
            MediaCodec mediaCodec = null;
            Object[] objArr = 0;
            try {
                MediaCodec mediaCodecC = c(aVar);
                try {
                    m0.a("configureCodec");
                    Surface surface = aVar.d;
                    mediaCodecC.configure(aVar.b, surface, aVar.e, (surface == null && aVar.a.k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    m0.b();
                    m0.a("startCodec");
                    mediaCodecC.start();
                    m0.b();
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
            com.google.common.base.s.s(aVar.a);
            String str = aVar.a.a;
            m0.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            m0.b();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void h(c0 c0Var, m.d dVar, MediaCodec mediaCodec, long j, long j2) {
        c0Var.getClass();
        dVar.a(c0Var, j, j2);
    }

    @Override // u6.m
    public void a(int i, int i2, k6.c cVar, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, cVar.a(), j, i3);
    }

    @Override // u6.m
    public void b(List<String> list) {
        this.a.subscribeToVendorParameters(list);
    }

    @Override // u6.m
    public void d() {
        this.a.detachOutputSurface();
    }

    @Override // u6.m
    public int dequeueInputBufferIndex() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // u6.m
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // u6.m
    public void e(List<String> list) {
        this.a.unsubscribeFromVendorParameters(list);
    }

    @Override // u6.m
    public void f(final m.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: u6.b0
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                c0.h(this.a, dVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // u6.m
    public void flush() {
        this.a.flush();
    }

    @Override // u6.m
    public ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // u6.m
    public ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // u6.m
    public MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // u6.m
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // u6.m
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // u6.m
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

    @Override // u6.m
    public void releaseOutputBuffer(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // u6.m
    public void setOutputSurface(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // u6.m
    public void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // u6.m
    public void setVideoScalingMode(int i) {
        this.a.setVideoScalingMode(i);
    }

    private c0(MediaCodec mediaCodec, k kVar) {
        this.a = mediaCodec;
        this.b = kVar;
        if (Build.VERSION.SDK_INT < 35 || kVar == null) {
            return;
        }
        kVar.b(mediaCodec);
    }

    @Override // u6.m
    public void releaseOutputBuffer(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }
}
