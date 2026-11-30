package u6;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import h6.m0;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class c implements m {
    private final MediaCodec a;
    private final h b;
    private final n c;
    private final k d;
    private boolean e;
    private int f;

    public static final class b implements m.b {
        private final com.google.common.base.z<HandlerThread> b;
        private final com.google.common.base.z<HandlerThread> c;
        private boolean d;

        public b(final int i) {
            this(new com.google.common.base.z() { // from class: u6.d
                public final Object get() {
                    return c.b.d(i);
                }
            }, new com.google.common.base.z() { // from class: u6.e
                public final Object get() {
                    return c.b.c(i);
                }
            });
        }

        public static /* synthetic */ HandlerThread c(int i) {
            return new HandlerThread(c.n(i));
        }

        public static /* synthetic */ HandlerThread d(int i) {
            return new HandlerThread(c.m(i));
        }

        private static boolean g() {
            return Build.VERSION.SDK_INT >= 36;
        }

        @Override // u6.m.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c b(m.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            n fVar;
            int i;
            String str = aVar.a.a;
            c cVar = null;
            try {
                m0.a("createCodec:" + str);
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
                        m0.b();
                        Surface surface = aVar.d;
                        if (surface == null && aVar.a.k && Build.VERSION.SDK_INT >= 35) {
                            i |= 8;
                        }
                        cVar2.p(aVar.b, surface, aVar.e, i);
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

        public b(com.google.common.base.z<HandlerThread> zVar, com.google.common.base.z<HandlerThread> zVar2) {
            this.b = zVar;
            this.c = zVar2;
            this.d = true;
        }
    }

    public static /* synthetic */ void h(c cVar, m.d dVar, MediaCodec mediaCodec, long j, long j2) {
        cVar.getClass();
        dVar.a(cVar, j, j2);
    }

    public static /* synthetic */ void i(c cVar, Runnable runnable) {
        cVar.c.b();
        cVar.b.r(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(int i) {
        return o(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String n(int i) {
        return o(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String o(int i, String str) {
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
    public void p(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        k kVar;
        this.b.h(this.a);
        m0.a("configureCodec");
        this.a.configure(mediaFormat, surface, mediaCrypto, i);
        m0.b();
        this.c.start();
        m0.a("startCodec");
        this.a.start();
        m0.b();
        if (Build.VERSION.SDK_INT >= 35 && (kVar = this.d) != null) {
            kVar.b(this.a);
        }
        this.f = 1;
    }

    @Override // u6.m
    public void a(int i, int i2, k6.c cVar, long j, int i3) {
        this.c.a(i, i2, cVar, j, i3);
    }

    @Override // u6.m
    public void b(List<String> list) {
        this.a.subscribeToVendorParameters(list);
    }

    @Override // u6.m
    public void c(final Runnable runnable) {
        this.b.r(new Runnable() { // from class: u6.b
            @Override // java.lang.Runnable
            public final void run() {
                c.i(this.a, runnable);
            }
        });
    }

    @Override // u6.m
    public void d() {
        this.a.detachOutputSurface();
    }

    @Override // u6.m
    public int dequeueInputBufferIndex() {
        this.c.b();
        return this.b.c();
    }

    @Override // u6.m
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        this.c.b();
        return this.b.d(bufferInfo);
    }

    @Override // u6.m
    public void e(List<String> list) {
        this.a.unsubscribeFromVendorParameters(list);
    }

    @Override // u6.m
    public void f(final m.d dVar, Handler handler) {
        this.a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: u6.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                c.h(this.a, dVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // u6.m
    public void flush() {
        this.c.flush();
        this.a.flush();
        this.b.e();
        this.a.start();
    }

    @Override // u6.m
    public boolean g(m.c cVar) {
        this.b.p(cVar);
        return true;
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
        return this.b.g();
    }

    @Override // u6.m
    public boolean needsReconfiguration() {
        return false;
    }

    @Override // u6.m
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.c.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // u6.m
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
        this.c.setParameters(bundle);
    }

    @Override // u6.m
    public void setVideoScalingMode(int i) {
        this.a.setVideoScalingMode(i);
    }

    private c(MediaCodec mediaCodec, HandlerThread handlerThread, n nVar, k kVar) {
        this.a = mediaCodec;
        this.b = new h(handlerThread);
        this.c = nVar;
        this.d = kVar;
        this.f = 0;
    }

    @Override // u6.m
    public void releaseOutputBuffer(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }
}
