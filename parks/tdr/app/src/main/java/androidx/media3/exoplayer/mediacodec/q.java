package androidx.media3.exoplayer.mediacodec;

import N0.C;
import N0.C0574a;
import N0.G;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.q;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f10956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer[] f10957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer[] f10958c;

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
                    mediaCodecB.configure(aVar.f10936b, aVar.f10938d, aVar.f10939e, aVar.f10940f);
                    C.b();
                    C.a("startCodec");
                    mediaCodecB.start();
                    C.b();
                    return new q(mediaCodecB);
                } catch (IOException | RuntimeException e5) {
                    e = e5;
                    mediaCodec = mediaCodecB;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException | RuntimeException e6) {
                e = e6;
            }
        }

        protected MediaCodec b(h.a aVar) throws IOException {
            C0574a.e(aVar.f10935a);
            String str = aVar.f10935a.f10941a;
            C.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            C.b();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void q(q qVar, h.d dVar, MediaCodec mediaCodec, long j5, long j6) {
        qVar.getClass();
        dVar.a(qVar, j5, j6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void a() {
        this.f10957b = null;
        this.f10958c = null;
        try {
            int i5 = G.f3052a;
            if (i5 >= 30 && i5 < 33) {
                this.f10956a.stop();
            }
        } finally {
            this.f10956a.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void b(int i5, int i6, int i7, long j5, int i8) {
        this.f10956a.queueInputBuffer(i5, i6, i7, j5, i8);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void c(Bundle bundle) {
        this.f10956a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void d(int i5, int i6, Q0.c cVar, long j5, int i7) {
        this.f10956a.queueSecureInputBuffer(i5, i6, cVar.a(), j5, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void f(final h.d dVar, Handler handler) {
        this.f10956a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: W0.e
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j5, long j6) {
                q.q(this.f4721a, dVar, mediaCodec, j5, j6);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void flush() {
        this.f10956a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public MediaFormat g() {
        return this.f10956a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void h(int i5) {
        this.f10956a.setVideoScalingMode(i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer i(int i5) {
        return G.f3052a >= 21 ? this.f10956a.getInputBuffer(i5) : ((ByteBuffer[]) G.h(this.f10957b))[i5];
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void j(Surface surface) {
        this.f10956a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean k() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void l(int i5, long j5) {
        this.f10956a.releaseOutputBuffer(i5, j5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int m() {
        return this.f10956a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int n(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f10956a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && G.f3052a < 21) {
                this.f10958c = this.f10956a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void o(int i5, boolean z4) {
        this.f10956a.releaseOutputBuffer(i5, z4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer p(int i5) {
        return G.f3052a >= 21 ? this.f10956a.getOutputBuffer(i5) : ((ByteBuffer[]) G.h(this.f10958c))[i5];
    }

    private q(MediaCodec mediaCodec) {
        this.f10956a = mediaCodec;
        if (G.f3052a < 21) {
            this.f10957b = mediaCodec.getInputBuffers();
            this.f10958c = mediaCodec.getOutputBuffers();
        }
    }
}
