package q6;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;
import z5.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c implements m {
    private final MediaCodec a;
    private final h b;
    private final n c;
    private final k d;
    private boolean e;
    private int f;

    public static final class b implements m.b {
        private final com.google.common.base.w<HandlerThread> b;
        private final com.google.common.base.w<HandlerThread> c;
        private boolean d;

        public b(final int i) {
            this(new com.google.common.base.w() { // from class: q6.d
                public final Object get() {
                    return c.b.d(i);
                }
            }, new com.google.common.base.w() { // from class: q6.e
                public final Object get() {
                    return c.b.c(i);
                }
            });
        }

        public static /* synthetic */ HandlerThread c(int i) {
            return new HandlerThread(c.z(i));
        }

        public static /* synthetic */ HandlerThread d(int i) {
            return new HandlerThread(c.y(i));
        }

        private static boolean g() {
            return Build.VERSION.SDK_INT >= 36;
        }

        @Override // q6.m.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c a(m.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            n fVar;
            int i;
            String str = aVar.a.a;
            c cVar = null;
            try {
                p0.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.d && g()) {
                        fVar = new d0(mediaCodecCreateByCodecName);
                        i = 4;
                    } else {
                        fVar = new f(mediaCodecCreateByCodecName, (HandlerThread) this.c.get());
                        i = 0;
                    }
                    c cVar2 = new c(mediaCodecCreateByCodecName, (HandlerThread) this.b.get(), fVar, aVar.f);
                    try {
                        p0.b();
                        Surface surface = aVar.d;
                        if (surface == null && aVar.a.k && Build.VERSION.SDK_INT >= 35) {
                            i |= 8;
                        }
                        cVar2.B(aVar.b, surface, aVar.e, i);
                        return cVar2;
                    } catch (Exception e) {
                        exc = e;
                        cVar = cVar2;
                        if (cVar != null) {
                            cVar.release();
                            throw exc;
                        }
                        if (mediaCodecCreateByCodecName == null) {
                            throw exc;
                        }
                        mediaCodecCreateByCodecName.release();
                        throw exc;
                    }
                } catch (Exception e2) {
                    exc = e2;
                }
            } catch (Exception e3) {
                exc = e3;
                mediaCodecCreateByCodecName = null;
            }
        }

        public void f(boolean z) {
            this.d = z;
        }

        public b(com.google.common.base.w<HandlerThread> wVar, com.google.common.base.w<HandlerThread> wVar2) {
            this.b = wVar;
            this.c = wVar2;
            this.d = true;
        }
    }

    private static String A(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        k kVar;
        this.b.h(this.a);
        p0.a("configureCodec");
        this.a.configure(mediaFormat, surface, mediaCrypto, i);
        p0.b();
        this.c.start();
        p0.a("startCodec");
        this.a.start();
        p0.b();
        if (Build.VERSION.SDK_INT >= 35 && (kVar = this.d) != null) {
            kVar.b(this.a);
        }
        this.f = 1;
    }

    public static /* synthetic */ void t(c cVar, m.d dVar, MediaCodec mediaCodec, long j, long j2) {
        cVar.getClass();
        dVar.a(cVar, j, j2);
    }

    public static /* synthetic */ void u(c cVar, Runnable runnable) {
        cVar.c.d();
        cVar.b.r(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String y(int i) {
        return A(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String z(int i) {
        return A(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    @Override // q6.m
    public void a(Bundle bundle) {
        this.c.a(bundle);
    }

    @Override // q6.m
    public void b(int i, int i2, e6.c cVar, long j, int i3) {
        this.c.b(i, i2, cVar, j, i3);
    }

    @Override // q6.m
    public void c(int i, int i2, int i3, long j, int i4) {
        this.c.c(i, i2, i3, j, i4);
    }

    @Override // q6.m
    public void d(List<String> list) {
        this.a.subscribeToVendorParameters(list);
    }

    @Override // q6.m
    public boolean e(m.c cVar) {
        this.b.p(cVar);
        return true;
    }

    @Override // q6.m
    public void f(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // q6.m
    public void flush() {
        this.c.flush();
        this.a.flush();
        this.b.e();
        this.a.start();
    }

    @Override // q6.m
    public boolean g() {
        return false;
    }

    @Override // q6.m
    public void h(final Runnable runnable) {
        this.b.r(new Runnable() { // from class: q6.b
            @Override // java.lang.Runnable
            public final void run() {
                c.u(this.a, runnable);
            }
        });
    }

    @Override // q6.m
    public void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // q6.m
    public int j(MediaCodec.BufferInfo bufferInfo) {
        this.c.d();
        return this.b.d(bufferInfo);
    }

    @Override // q6.m
    public void k(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // q6.m
    public void l(final m.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: q6.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                c.t(this.a, dVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // q6.m
    public MediaFormat m() {
        return this.b.g();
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
        this.c.d();
        return this.b.c();
    }

    @Override // q6.m
    public void release() {
        k kVar;
        k kVar2;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                this.b.q();
            }
            this.f = 2;
            if (this.e) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (kVar2 = this.d) != null) {
                    kVar2.d(this.a);
                }
                this.a.release();
                this.e = true;
            }
        } catch (Throwable th2) {
            if (!this.e) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (kVar = this.d) != null) {
                        kVar.d(this.a);
                    }
                    this.a.release();
                    this.e = true;
                }
            }
            throw th2;
        }
    }

    @Override // q6.m
    public ByteBuffer s(int i) {
        return this.a.getOutputBuffer(i);
    }

    private c(MediaCodec mediaCodec, HandlerThread handlerThread, n nVar, k kVar) {
        this.a = mediaCodec;
        this.b = new h(handlerThread);
        this.c = nVar;
        this.d = kVar;
        this.f = 0;
    }
}
