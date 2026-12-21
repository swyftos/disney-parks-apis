package androidx.media3.exoplayer.mediacodec;

import M0.C;
import M0.C1466a;
import M0.G;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.q;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f20308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer[] f20309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f20310c;

    /* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
    public static class b implements h.b {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.mediacodec.h.b
        public h a(h.a aVar) throws Throwable {
            MediaCodec mediaCodec = null;
            Object[] objArr = 0;
            try {
                MediaCodec mediaCodecB = b(aVar);
                try {
                    C.a("configureCodec");
                    mediaCodecB.configure(aVar.f20288b, aVar.f20290d, aVar.f20291e, aVar.f20292f);
                    C.b();
                    C.a("startCodec");
                    mediaCodecB.start();
                    C.b();
                    return new q(mediaCodecB);
                } catch (IOException | RuntimeException e10) {
                    e = e10;
                    mediaCodec = mediaCodecB;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException | RuntimeException e11) {
                e = e11;
            }
        }

        protected MediaCodec b(h.a aVar) throws IOException {
            C1466a.e(aVar.f20287a);
            String str = aVar.f20287a.f20293a;
            C.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            C.b();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void q(q qVar, h.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        qVar.getClass();
        dVar.a(qVar, j10, j11);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void a() {
        this.f20309b = null;
        this.f20310c = null;
        try {
            int i10 = G.f7399a;
            if (i10 >= 30 && i10 < 33) {
                this.f20308a.stop();
            }
        } finally {
            this.f20308a.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void b(int i10, int i11, int i12, long j10, int i13) {
        this.f20308a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void c(Bundle bundle) {
        this.f20308a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void d(int i10, int i11, P0.c cVar, long j10, int i12) {
        this.f20308a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void f(final h.d dVar, Handler handler) {
        this.f20308a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: V0.e
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                q.q(this.f11914a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void flush() {
        this.f20308a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public MediaFormat g() {
        return this.f20308a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void h(int i10) {
        this.f20308a.setVideoScalingMode(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer i(int i10) {
        return G.f7399a >= 21 ? this.f20308a.getInputBuffer(i10) : ((ByteBuffer[]) G.h(this.f20309b))[i10];
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void j(Surface surface) {
        this.f20308a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean k() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void l(int i10, long j10) {
        this.f20308a.releaseOutputBuffer(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int m() {
        return this.f20308a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int n(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f20308a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && G.f7399a < 21) {
                this.f20310c = this.f20308a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void o(int i10, boolean z10) {
        this.f20308a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer p(int i10) {
        return G.f7399a >= 21 ? this.f20308a.getOutputBuffer(i10) : ((ByteBuffer[]) G.h(this.f20310c))[i10];
    }

    private q(MediaCodec mediaCodec) {
        this.f20308a = mediaCodec;
        if (G.f7399a < 21) {
            this.f20309b = mediaCodec.getInputBuffers();
            this.f20310c = mediaCodec.getOutputBuffers();
        }
    }
}
