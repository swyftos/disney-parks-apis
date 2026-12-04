package androidx.media3.exoplayer.mediacodec;

import K0.y;
import N0.C;
import N0.G;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f10890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f10891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f10892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10894e;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.mediacodec.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsynchronousMediaCodecAdapter.java */
    public static final class C0118b implements h.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u5.r<HandlerThread> f10895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u5.r<HandlerThread> f10896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10897c;

        public C0118b(final int i5) {
            this(new u5.r() { // from class: W0.a
                public final Object get() {
                    return androidx.media3.exoplayer.mediacodec.b.C0118b.c(i5);
                }
            }, new u5.r() { // from class: W0.b
                public final Object get() {
                    return androidx.media3.exoplayer.mediacodec.b.C0118b.b(i5);
                }
            });
        }

        public static /* synthetic */ HandlerThread b(int i5) {
            return new HandlerThread(b.v(i5));
        }

        public static /* synthetic */ HandlerThread c(int i5) {
            return new HandlerThread(b.u(i5));
        }

        private static boolean f(K0.r rVar) {
            int i5 = G.f3052a;
            if (i5 < 34) {
                return false;
            }
            return i5 >= 35 || y.o(rVar.f1908n);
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
            String str = aVar.f10935a.f10941a;
            ?? r5 = 0;
            r5 = 0;
            try {
                C.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    int i5 = aVar.f10940f;
                    if (this.f10897c && f(aVar.f10937c)) {
                        cVar = new r(mediaCodecCreateByCodecName);
                        i5 |= 4;
                    } else {
                        cVar = new c(mediaCodecCreateByCodecName, (HandlerThread) this.f10896b.get());
                    }
                    b bVar = new b(mediaCodecCreateByCodecName, (HandlerThread) this.f10895a.get(), cVar);
                    try {
                        C.b();
                        bVar.x(aVar.f10936b, aVar.f10938d, aVar.f10939e, i5);
                        return bVar;
                    } catch (Exception e5) {
                        e = e5;
                        r5 = bVar;
                        if (r5 != 0) {
                            r5.a();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Exception e7) {
                e = e7;
                mediaCodecCreateByCodecName = null;
            }
        }

        public void e(boolean z4) {
            this.f10897c = z4;
        }

        C0118b(u5.r<HandlerThread> rVar, u5.r<HandlerThread> rVar2) {
            this.f10895a = rVar;
            this.f10896b = rVar2;
            this.f10897c = true;
        }
    }

    public static /* synthetic */ void q(b bVar, h.d dVar, MediaCodec mediaCodec, long j5, long j6) {
        bVar.getClass();
        dVar.a(bVar, j5, j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u(int i5) {
        return w(i5, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String v(int i5) {
        return w(i5, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String w(int i5, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i5 == 1) {
            sb.append("Audio");
        } else if (i5 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i5);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i5) {
        this.f10891b.h(this.f10890a);
        C.a("configureCodec");
        this.f10890a.configure(mediaFormat, surface, mediaCrypto, i5);
        C.b();
        this.f10892c.start();
        C.a("startCodec");
        this.f10890a.start();
        C.b();
        this.f10894e = 1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void a() {
        try {
            if (this.f10894e == 1) {
                this.f10892c.shutdown();
                this.f10891b.q();
            }
            this.f10894e = 2;
            if (this.f10893d) {
                return;
            }
            try {
                int i5 = G.f3052a;
                if (i5 >= 30 && i5 < 33) {
                    this.f10890a.stop();
                }
            } finally {
                this.f10890a.release();
                this.f10893d = true;
            }
        } catch (Throwable th) {
            if (!this.f10893d) {
                try {
                    int i6 = G.f3052a;
                    if (i6 >= 30 && i6 < 33) {
                        this.f10890a.stop();
                    }
                } finally {
                    this.f10890a.release();
                    this.f10893d = true;
                }
            }
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void b(int i5, int i6, int i7, long j5, int i8) {
        this.f10892c.b(i5, i6, i7, j5, i8);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void c(Bundle bundle) {
        this.f10892c.c(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void d(int i5, int i6, Q0.c cVar, long j5, int i7) {
        this.f10892c.d(i5, i6, cVar, j5, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean e(h.c cVar) {
        this.f10891b.p(cVar);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void f(final h.d dVar, Handler handler) {
        this.f10890a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: androidx.media3.exoplayer.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j5, long j6) {
                b.q(this.f10888a, dVar, mediaCodec, j5, j6);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void flush() {
        this.f10892c.flush();
        this.f10890a.flush();
        this.f10891b.e();
        this.f10890a.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public MediaFormat g() {
        return this.f10891b.g();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void h(int i5) {
        this.f10890a.setVideoScalingMode(i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer i(int i5) {
        return this.f10890a.getInputBuffer(i5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void j(Surface surface) {
        this.f10890a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public boolean k() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void l(int i5, long j5) {
        this.f10890a.releaseOutputBuffer(i5, j5);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int m() {
        this.f10892c.a();
        return this.f10891b.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public int n(MediaCodec.BufferInfo bufferInfo) {
        this.f10892c.a();
        return this.f10891b.d(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public void o(int i5, boolean z4) {
        this.f10890a.releaseOutputBuffer(i5, z4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.h
    public ByteBuffer p(int i5) {
        return this.f10890a.getOutputBuffer(i5);
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, i iVar) {
        this.f10890a = mediaCodec;
        this.f10891b = new e(handlerThread);
        this.f10892c = iVar;
        this.f10894e = 0;
    }
}
