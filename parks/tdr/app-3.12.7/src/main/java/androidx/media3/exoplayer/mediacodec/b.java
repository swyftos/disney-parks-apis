package androidx.media3.exoplayer.mediacodec;

import J0.y;
import M0.C;
import M0.G;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f20242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f20243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f20244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20246e;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.mediacodec.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
    public static final class C0234b implements h.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p254t5.r<HandlerThread> f20247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p254t5.r<HandlerThread> f20248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f20249c;

        public C0234b(final int i10) {
            this(new p254t5.r() { // from class: V0.a
                @Override // p254t5.r
                public final Object get() {
                    return androidx.media3.exoplayer.mediacodec.b.C0234b.c(i10);
                }
            }, new p254t5.r() { // from class: V0.b
                @Override // p254t5.r
                public final Object get() {
                    return androidx.media3.exoplayer.mediacodec.b.C0234b.b(i10);
                }
            });
        }

        public static /* synthetic */ HandlerThread b(int i10) {
            return new HandlerThread(b.v(i10));
        }

        public static /* synthetic */ HandlerThread c(int i10) {
            return new HandlerThread(b.u(i10));
        }

        private static boolean f(J0.r rVar) {
            int i10 = G.f7399a;
            if (i10 < 34) {
                return false;
            }
            return i10 >= 35 || y.o(rVar.f3463n);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.mediacodec.b$a] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.mediacodec.b] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4 */
        @Override // androidx.media3.exoplayer.mediacodec.h.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a(h.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            i cVar;
            String str = aVar.f20287a.f20293a;
            ?? r10 = 0;
            r10 = 0;
            try {
                C.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    int i10 = aVar.f20292f;
                    if (this.f20249c && f(aVar.f20289c)) {
                        cVar = new r(mediaCodecCreateByCodecName);
                        i10 |= 4;
                    } else {
                        cVar = new c(mediaCodecCreateByCodecName, this.f20248b.get());
                    }
                    b bVar = new b(mediaCodecCreateByCodecName, this.f20247a.get(), cVar);
                    try {
                        C.b();
                        bVar.x(aVar.f20288b, aVar.f20290d, aVar.f20291e, i10);
                        return bVar;
                    } catch (Exception e10) {
                        e = e10;
                        r10 = bVar;
                        if (r10 != 0) {
                            r10.a();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Exception e12) {
                e = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        public void e(boolean z10) {
            this.f20249c = z10;
        }

        C0234b(p254t5.r<HandlerThread> rVar, p254t5.r<HandlerThread> rVar2) {
            this.f20247a = rVar;
            this.f20248b = rVar2;
            this.f20249c = true;
        }
    }

    public static /* synthetic */ void q(b bVar, h.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        bVar.getClass();
        dVar.a(bVar, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(int i10) {
        return w(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String v(int i10) {
        return w(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String w(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        this.f20243b.h(this.f20242a);
        C.a("configureCodec");
        this.f20242a.configure(mediaFormat, surface, mediaCrypto, i10);
        C.b();
        this.f20244c.start();
        C.a("startCodec");
        this.f20242a.start();
        C.b();
        this.f20246e = 1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void a() {
        try {
            if (this.f20246e == 1) {
                this.f20244c.shutdown();
                this.f20243b.q();
            }
            this.f20246e = 2;
            if (this.f20245d) {
                return;
            }
            try {
                int i10 = G.f7399a;
                if (i10 >= 30 && i10 < 33) {
                    this.f20242a.stop();
                }
            } finally {
                this.f20242a.release();
                this.f20245d = true;
            }
        } catch (Throwable th) {
            if (!this.f20245d) {
                try {
                    int i11 = G.f7399a;
                    if (i11 >= 30 && i11 < 33) {
                        this.f20242a.stop();
                    }
                } finally {
                    this.f20242a.release();
                    this.f20245d = true;
                }
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void b(int i10, int i11, int i12, long j10, int i13) {
        this.f20244c.b(i10, i11, i12, j10, i13);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void c(Bundle bundle) {
        this.f20244c.c(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void d(int i10, int i11, P0.c cVar, long j10, int i12) {
        this.f20244c.d(i10, i11, cVar, j10, i12);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean e(h.c cVar) {
        this.f20243b.p(cVar);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void f(final h.d dVar, Handler handler) {
        this.f20242a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                b.q(this.f20240a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void flush() {
        this.f20244c.flush();
        this.f20242a.flush();
        this.f20243b.e();
        this.f20242a.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public MediaFormat g() {
        return this.f20243b.g();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void h(int i10) {
        this.f20242a.setVideoScalingMode(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer i(int i10) {
        return this.f20242a.getInputBuffer(i10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void j(Surface surface) {
        this.f20242a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean k() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void l(int i10, long j10) {
        this.f20242a.releaseOutputBuffer(i10, j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int m() {
        this.f20244c.a();
        return this.f20243b.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int n(MediaCodec.BufferInfo bufferInfo) {
        this.f20244c.a();
        return this.f20243b.d(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void o(int i10, boolean z10) {
        this.f20242a.releaseOutputBuffer(i10, z10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer p(int i10) {
        return this.f20242a.getOutputBuffer(i10);
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, i iVar) {
        this.f20242a = mediaCodec;
        this.f20243b = new e(handlerThread);
        this.f20244c = iVar;
        this.f20246e = 0;
    }
}
