package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.d3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class q0 extends e6.e implements ExoPlayer {
    private final q2 A;
    private long A0;
    private final h6.v0 B;
    private long B0;
    private final h6.a1 C;
    private e6.t C0;
    private final long D;
    private e2 D0;
    private final s2 E;
    private int E0;
    private final h6.e<Integer> F;
    private long F0;
    private final h6.g0 G;
    private final g H;
    private final c I;
    private final c J;
    private int K;
    private boolean L;
    private int M;
    private int N;
    private boolean O;
    private boolean P;
    private com.google.common.collect.e1<Integer> Q;
    private l6.c0 R;
    private l6.d0 S;
    private b7.d1 T;
    private ExoPlayer.c U;
    private boolean V;
    private e6.z.b W;
    private e6.t X;
    private e6.t Y;
    private androidx.media3.common.a Z;
    private androidx.media3.common.a a0;
    private Object b0;
    final e7.y c;
    private Surface c0;
    final e6.z.b d;
    private SurfaceHolder d0;
    private final h6.j e = new h6.j();
    private SphericalGLSurfaceView e0;
    private final Context f;
    private boolean f0;
    private final e6.z g;
    private TextureView g0;
    private final h2[] h;
    private int h0;
    private final h2[] i;
    private int i0;
    private final e7.x j;
    private h6.e0 j0;
    private final h6.p k;
    private l6.c k0;
    private final i1.f l;
    private l6.c l0;
    private final i1 m;
    private e6.c m0;
    private final h6.s<e6.z.d> n;
    private float n0;
    private final CopyOnWriteArraySet<ExoPlayer.a> o;
    private float o0;
    private final e6.d0.b p;
    private boolean p0;
    private final List<f> q;
    private g6.c q0;
    private final boolean r;
    private boolean r0;
    private final b7.d0.a s;
    private boolean s0;
    private final m6.a t;
    private int t0;
    private final Looper u;
    private e6.a0 u0;
    private final f7.d v;
    private boolean v0;
    private final h6.g w;
    private boolean w0;
    private final d x;
    private e6.k x0;
    private final e y;
    private e6.m0 y0;
    private final f6.c z;
    private long z0;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {
        public static /* synthetic */ void a(Context context, boolean z, q0 q0Var, m6.k2 k2Var) {
            m6.h2 h2VarH0 = m6.h2.H0(context);
            if (h2VarH0 == null) {
                h6.t.h("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return;
            }
            if (z) {
                q0Var.G0(h2VarH0);
            }
            k2Var.b(h2VarH0.O0());
        }

        public static void b(final Context context, final q0 q0Var, final boolean z, final m6.k2 k2Var) {
            q0Var.R0().createHandler(q0Var.W0(), null).post(new Runnable() { // from class: androidx.media3.exoplayer.r0
                @Override // java.lang.Runnable
                public final void run() {
                    q0.b.a(context, z, q0Var, k2Var);
                }
            });
        }
    }

    private final class c {
        private final int a;
        private final Map<l6.b, List<String>> b;
        private androidx.media3.exoplayer.b c;

        private androidx.media3.exoplayer.b b(androidx.media3.exoplayer.b bVar, List<String> list) {
            androidx.media3.exoplayer.b.C0030b c0030bC = bVar.c();
            HashSet hashSet = new HashSet(list);
            for (String str : bVar.e()) {
                if (!hashSet.contains(str)) {
                    c0030bC.b(str);
                }
            }
            return c0030bC.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(androidx.media3.exoplayer.b bVar) {
            for (Map.Entry entry : new HashMap(this.b).entrySet()) {
                l6.b bVar2 = (l6.b) entry.getKey();
                List<String> list = (List) entry.getValue();
                androidx.media3.exoplayer.b bVarB = b(bVar, list);
                if (!bVarB.equals(b(this.c, list))) {
                    bVar2.a(bVarB);
                }
            }
            this.c = bVar;
        }

        private c(int i) {
            this.a = i;
            this.b = new HashMap();
            this.c = androidx.media3.exoplayer.b.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d implements h7.k0, n6.u, d7.h, v6.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, f6.c.InterfaceC0198c, q2.b, ExoPlayer.a, h6.g0.b {
        private d() {
        }

        @Override // n6.u
        public void a(n6.v.a aVar) {
            q0.this.t.a(aVar);
        }

        @Override // n6.u
        public void b(n6.v.a aVar) {
            q0.this.t.b(aVar);
        }

        @Override // n6.u
        public void c(androidx.media3.common.a aVar, l6.d dVar) {
            q0.this.a0 = aVar;
            q0.this.t.c(aVar, dVar);
        }

        @Override // n6.u
        public void d(l6.c cVar) {
            q0.this.l0 = cVar;
            q0.this.t.d(cVar);
        }

        @Override // n6.u
        public void e(l6.c cVar) {
            q0.this.t.e(cVar);
            q0.this.a0 = null;
            q0.this.l0 = null;
        }

        @Override // h7.k0
        public void f(l6.c cVar) {
            q0.this.k0 = cVar;
            q0.this.t.f(cVar);
        }

        @Override // h7.k0
        public void g(androidx.media3.common.a aVar, l6.d dVar) {
            q0.this.Z = aVar;
            q0.this.t.g(aVar, dVar);
        }

        @Override // h7.k0
        public void h(l6.c cVar) {
            q0.this.t.h(cVar);
            q0.this.Z = null;
            q0.this.k0 = null;
        }

        @Override // h7.k0
        public void i(androidx.media3.exoplayer.b bVar) {
            q0.this.J.c(bVar);
        }

        @Override // n6.u
        public void j(androidx.media3.exoplayer.b bVar) {
            q0.this.I.c(bVar);
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void l(boolean z) {
            q0.this.C1();
        }

        @Override // h6.g0.b
        public void m(h6.h0 h0Var) {
            q0.this.x1(m.d(h0Var, 1003));
        }

        @Override // f6.c.InterfaceC0198c
        public void onAudioBecomingNoisy() {
            q0.this.z1(false, 3);
        }

        @Override // n6.u
        public void onAudioCodecError(Exception exc) {
            q0.this.t.onAudioCodecError(exc);
        }

        @Override // n6.u
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            q0.this.t.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // n6.u
        public void onAudioDecoderReleased(String str) {
            q0.this.t.onAudioDecoderReleased(str);
        }

        @Override // n6.u
        public void onAudioPositionAdvancing(long j) {
            q0.this.t.onAudioPositionAdvancing(j);
        }

        @Override // n6.u
        public void onAudioSessionIdChanged(final int i) {
            q0.this.F.h(new com.google.common.base.k() { // from class: androidx.media3.exoplayer.a1
                public final Object apply(Object obj) {
                    return Integer.valueOf(i);
                }
            }, new com.google.common.base.k() { // from class: androidx.media3.exoplayer.b1
                public final Object apply(Object obj) {
                    return Integer.valueOf(i);
                }
            });
        }

        @Override // n6.u
        public void onAudioSinkError(Exception exc) {
            q0.this.t.onAudioSinkError(exc);
        }

        @Override // n6.u
        public void onAudioUnderrun(int i, long j, long j2) {
            q0.this.t.onAudioUnderrun(i, j, j2);
        }

        @Override // d7.h
        public void onCues(final List<g6.a> list) {
            q0.this.n.j(27, new h6.s.a() { // from class: androidx.media3.exoplayer.w0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onCues((List<g6.a>) list);
                }
            });
        }

        @Override // h7.k0
        public void onDroppedFrames(int i, long j) {
            q0.this.t.onDroppedFrames(i, j);
        }

        @Override // v6.b
        public void onMetadata(final e6.u uVar) {
            q0 q0Var = q0.this;
            q0Var.C0 = q0Var.C0.a().N(uVar).K();
            e6.t tVarJ0 = q0.this.J0();
            if (!tVarJ0.equals(q0.this.X)) {
                q0.this.X = tVarJ0;
                q0.this.n.g(14, new h6.s.a() { // from class: androidx.media3.exoplayer.u0
                    @Override // h6.s.a
                    public final void invoke(Object obj) {
                        ((e6.z.d) obj).onMediaMetadataChanged(q0.this.X);
                    }
                });
            }
            q0.this.n.g(28, new h6.s.a() { // from class: androidx.media3.exoplayer.v0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onMetadata(uVar);
                }
            });
            q0.this.n.e();
        }

        @Override // h7.k0
        public void onRenderedFirstFrame(Object obj, long j) {
            q0.this.t.onRenderedFirstFrame(obj, j);
            if (q0.this.b0 == obj) {
                q0.this.n.j(26, new h6.s.a() { // from class: l6.t
                    @Override // h6.s.a
                    public final void invoke(Object obj2) {
                        ((e6.z.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // n6.u
        public void onSkipSilenceEnabledChanged(final boolean z) {
            if (q0.this.p0 == z) {
                return;
            }
            q0.this.p0 = z;
            q0.this.n.j(23, new h6.s.a() { // from class: androidx.media3.exoplayer.t0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onSkipSilenceEnabledChanged(z);
                }
            });
        }

        @Override // androidx.media3.exoplayer.q2.b
        public void onStreamTypeChanged(int i) {
            final e6.k kVarM0 = q0.M0(q0.this.A);
            if (kVarM0.equals(q0.this.x0)) {
                return;
            }
            q0.this.x0 = kVarM0;
            q0.this.n.j(29, new h6.s.a() { // from class: androidx.media3.exoplayer.y0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onDeviceInfoChanged(kVarM0);
                }
            });
        }

        @Override // androidx.media3.exoplayer.q2.b
        public void onStreamVolumeChanged(final int i, final boolean z) {
            q0.this.n.j(30, new h6.s.a() { // from class: androidx.media3.exoplayer.z0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            q0.this.u1(surfaceTexture);
            q0.this.f1(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            q0.this.v1(null);
            q0.this.f1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            q0.this.f1(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // h7.k0
        public void onVideoCodecError(Exception exc) {
            q0.this.t.onVideoCodecError(exc);
        }

        @Override // h7.k0
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            q0.this.t.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // h7.k0
        public void onVideoDecoderReleased(String str) {
            q0.this.t.onVideoDecoderReleased(str);
        }

        @Override // h7.k0
        public void onVideoFrameProcessingOffset(long j, int i) {
            q0.this.t.onVideoFrameProcessingOffset(j, i);
        }

        @Override // h7.k0
        public void onVideoSizeChanged(final e6.m0 m0Var) {
            q0.this.y0 = m0Var;
            q0.this.n.j(25, new h6.s.a() { // from class: androidx.media3.exoplayer.x0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onVideoSizeChanged(m0Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceCreated(Surface surface) {
            q0.this.v1(surface);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void onVideoSurfaceDestroyed(Surface surface) {
            q0.this.v1(null);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            q0.this.f1(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (q0.this.f0) {
                q0.this.v1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (q0.this.f0) {
                q0.this.v1(null);
            }
            q0.this.f1(0, 0);
        }

        @Override // d7.h
        public void onCues(final g6.c cVar) {
            q0.this.q0 = cVar;
            q0.this.n.j(27, new h6.s.a() { // from class: androidx.media3.exoplayer.s0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onCues(cVar);
                }
            });
        }
    }

    private static final class e implements h7.t, i7.a, f2.b {
        private h7.t a;
        private i7.a b;
        private h7.t c;
        private i7.a d;

        private e() {
        }

        @Override // h7.t
        public void c(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
            h7.t tVar = this.c;
            if (tVar != null) {
                tVar.c(j, j2, aVar, mediaFormat);
            }
            h7.t tVar2 = this.a;
            if (tVar2 != null) {
                tVar2.c(j, j2, aVar, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.f2.b
        public void handleMessage(int i, Object obj) {
            if (i == 7) {
                this.a = (h7.t) obj;
                return;
            }
            if (i == 8) {
                this.b = (i7.a) obj;
                return;
            }
            if (i != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.c = null;
                this.d = null;
            } else {
                this.c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.d = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // i7.a
        public void onCameraMotion(long j, float[] fArr) {
            i7.a aVar = this.d;
            if (aVar != null) {
                aVar.onCameraMotion(j, fArr);
            }
            i7.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.onCameraMotion(j, fArr);
            }
        }

        @Override // i7.a
        public void onCameraMotionReset() {
            i7.a aVar = this.d;
            if (aVar != null) {
                aVar.onCameraMotionReset();
            }
            i7.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.onCameraMotionReset();
            }
        }
    }

    private static final class f implements p1 {
        private final Object a;
        private final b7.d0 b;
        private e6.d0 c;

        public f(Object obj, b7.a0 a0Var) {
            this.a = obj;
            this.b = a0Var;
            this.c = a0Var.V();
        }

        public void a(e6.d0 d0Var) {
            this.c = d0Var;
        }

        @Override // androidx.media3.exoplayer.p1
        public e6.d0 getTimeline() {
            return this.c;
        }

        @Override // androidx.media3.exoplayer.p1
        public Object getUid() {
            return this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g {
        private final WeakReference<Context> a;
        private final IntConsumer b;

        /* JADX INFO: Access modifiers changed from: private */
        public void c(int i) {
            if (q0.this.w0) {
                return;
            }
            q0.this.n1(1, 19, Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            Context context = this.a.get();
            if (context == null) {
                return;
            }
            context.unregisterDeviceIdChangeListener(this.b);
        }

        private g(Context context) {
            this.a = new WeakReference<>(context);
            IntConsumer intConsumer = new IntConsumer() { // from class: androidx.media3.exoplayer.c1
                @Override // java.util.function.IntConsumer
                public final void accept(int i) {
                    this.a.c(i);
                }
            };
            this.b = intConsumer;
            h6.p pVarCreateHandler = q0.this.w.createHandler(q0.this.u, null);
            Objects.requireNonNull(pVarCreateHandler);
            context.registerDeviceIdChangeListener(new l6.u(pVarCreateHandler), intConsumer);
        }
    }

    static {
        e6.s.a("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public q0(ExoPlayer.b bVar, e6.z zVar) {
        h6.g gVar;
        try {
            h6.t.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.2] [" + h6.q0.e + "]");
            this.f = bVar.a.getApplicationContext();
            this.t = (m6.a) bVar.i.apply(bVar.b);
            this.t0 = bVar.l;
            this.u0 = bVar.m;
            this.m0 = bVar.n;
            this.h0 = bVar.u;
            this.i0 = bVar.v;
            this.p0 = bVar.s;
            this.D = bVar.E;
            d dVar = new d();
            this.x = dVar;
            this.y = new e();
            Handler handler = new Handler(bVar.k);
            l6.b0 b0Var = (l6.b0) bVar.d.get();
            h2[] h2VarArrA = b0Var.a(handler, dVar, dVar, dVar, dVar);
            this.h = h2VarArrA;
            com.google.common.base.s.y(h2VarArrA.length > 0);
            this.i = new h2[h2VarArrA.length];
            int i = 0;
            while (true) {
                h2[] h2VarArr = this.i;
                if (i >= h2VarArr.length) {
                    break;
                }
                h2 h2Var = this.h[i];
                d dVar2 = this.x;
                h2VarArr[i] = b0Var.b(h2Var, handler, dVar2, dVar2, dVar2, dVar2);
                i++;
            }
            e7.x xVar = (e7.x) bVar.f.get();
            this.j = xVar;
            this.s = (b7.d0.a) bVar.e.get();
            f7.d dVar3 = (f7.d) bVar.h.get();
            this.v = dVar3;
            this.r = bVar.w;
            this.S = bVar.x;
            this.z0 = bVar.z;
            this.A0 = bVar.A;
            this.B0 = bVar.B;
            this.R = bVar.y;
            this.V = bVar.J;
            Looper looper = bVar.k;
            this.u = looper;
            h6.g gVar2 = bVar.b;
            this.w = gVar2;
            e6.z zVar2 = zVar == null ? this : zVar;
            this.g = zVar2;
            this.n = new h6.s<>(looper, gVar2, new h6.s.b() { // from class: androidx.media3.exoplayer.w
                @Override // h6.s.b
                public final void a(Object obj, e6.n nVar) {
                    ((e6.z.d) obj).onEvents(this.a.g, new e6.z.c(nVar));
                }
            });
            this.o = new CopyOnWriteArraySet<>();
            this.q = new ArrayList();
            this.T = new b7.d1.a(0);
            this.U = ExoPlayer.c.b;
            h2[] h2VarArr2 = this.h;
            e7.y yVar = new e7.y(new l6.a0[h2VarArr2.length], new e7.r[h2VarArr2.length], e6.h0.b, null);
            this.c = yVar;
            this.p = new e6.d0.b();
            e6.z.b bVarE = new e6.z.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).d(29, xVar.h()).d(23, bVar.t).d(25, bVar.t).d(33, bVar.t).d(26, bVar.t).d(34, bVar.t).e();
            this.d = bVarE;
            this.W = new e6.z.b.a().b(bVarE).a(4).a(10).e();
            this.k = gVar2.createHandler(looper, null);
            i1.f fVar = new i1.f() { // from class: androidx.media3.exoplayer.x
                @Override // androidx.media3.exoplayer.i1.f
                public final void a(i1.e eVar) {
                    q0 q0Var = this.a;
                    q0Var.k.post(new Runnable() { // from class: androidx.media3.exoplayer.d0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a1(eVar);
                        }
                    });
                }
            };
            this.l = fVar;
            this.D0 = e2.k(yVar);
            this.t.t(zVar2, looper);
            m6.k2 k2Var = new m6.k2(bVar.O);
            i1 i1Var = new i1(this.f, this.h, this.i, xVar, yVar, (j1) bVar.g.get(), dVar3, this.K, this.L, this.t, this.S, bVar.C, bVar.D, this.V, bVar.P, looper, gVar2, fVar, k2Var, bVar.L, this.U, this.y, bVar.R);
            this.m = i1Var;
            Looper looperL = i1Var.L();
            this.n0 = 1.0f;
            this.K = 0;
            e6.t tVar = e6.t.J;
            this.X = tVar;
            this.Y = tVar;
            this.C0 = tVar;
            this.E0 = -1;
            this.q0 = g6.c.d;
            this.r0 = true;
            i(this.t);
            dVar3.b(new Handler(looper), this.t);
            H0(this.x);
            long j = bVar.c;
            if (j > 0) {
                i1Var.D(j);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31) {
                b.b(this.f, this, bVar.K, k2Var);
            }
            h6.e<Integer> eVar = new h6.e<>(0, looperL, looper, gVar2, new h6.e.a() { // from class: androidx.media3.exoplayer.z
                @Override // h6.e.a
                public final void a(Object obj, Object obj2) {
                    this.a.h1(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            this.F = eVar;
            eVar.e(new Runnable() { // from class: androidx.media3.exoplayer.a0
                @Override // java.lang.Runnable
                public final void run() {
                    q0 q0Var = this.a;
                    q0Var.F.g(Integer.valueOf(h6.q0.J(q0Var.f)));
                }
            });
            f6.c cVar = new f6.c(bVar.a, looperL, bVar.k, this.x, gVar2);
            h6.g gVar3 = gVar2;
            this.z = cVar;
            cVar.d(bVar.r);
            if (bVar.N) {
                s2 s2Var = bVar.Q;
                this.E = s2Var;
                s2Var.b(new s2.a() { // from class: androidx.media3.exoplayer.b0
                    @Override // androidx.media3.exoplayer.s2.a
                    public final void a(boolean z) {
                        this.a.i1(z);
                    }
                }, this.f, looper, looperL, gVar3);
                gVar3 = gVar3;
            } else {
                this.E = null;
            }
            if (bVar.t) {
                h6.g gVar4 = gVar3;
                gVar = gVar4;
                this.A = new q2(bVar.a, this.x, this.m0.b(), looperL, looper, gVar4);
            } else {
                gVar = gVar3;
                this.A = null;
            }
            int i3 = bVar.q ? bVar.p : (bVar.F == Integer.MAX_VALUE || bVar.G == Integer.MAX_VALUE || bVar.H == Integer.MAX_VALUE || bVar.I == Integer.MAX_VALUE) ? 0 : 1;
            h6.v0 v0Var = new h6.v0(bVar.a, r16, gVar);
            this.B = v0Var;
            v0Var.f(i3 != 0);
            h6.a1 a1Var = new h6.a1(bVar.a, looperL, gVar);
            this.C = a1Var;
            int i4 = 2;
            a1Var.f(i3 == 2);
            this.x0 = e6.k.e;
            this.y0 = e6.m0.e;
            this.j0 = h6.e0.c;
            this.H = i2 >= 34 ? new g(bVar.a) : null;
            this.I = new c(1);
            this.J = new c(i4);
            this.G = new h6.g0(this, this.x, gVar, bVar.F, bVar.G, bVar.H, bVar.I);
            i1Var.w1(this.R);
            i1Var.f1(this.m0, bVar.o);
            n1(1, 3, this.m0);
            n1(2, 4, Integer.valueOf(this.h0));
            n1(2, 5, Integer.valueOf(this.i0));
            n1(1, 9, Boolean.valueOf(this.p0));
            n1(6, 8, this.y);
            o1(16, Integer.valueOf(this.t0));
            n6.f fVar2 = bVar.j;
            if (fVar2 != null) {
                n1(1, 20, fVar2);
            }
        } finally {
            this.e.f();
        }
    }

    private void A1(final e2 e2Var, final int i, boolean z, final int i2, long j, int i3, boolean z2) {
        e2 e2Var2 = this.D0;
        this.D0 = e2Var;
        boolean zEquals = e2Var2.a.equals(e2Var.a);
        Pair<Boolean, Integer> pairQ0 = Q0(e2Var, e2Var2, z, i2, !zEquals, z2);
        boolean zBooleanValue = ((Boolean) pairQ0.first).booleanValue();
        final int iIntValue = ((Integer) pairQ0.second).intValue();
        final e6.r rVar = null;
        if (zBooleanValue) {
            if (!e2Var.a.q()) {
                rVar = e2Var.a.n(e2Var.a.h(e2Var.b.a, this.p).c, this.b).c;
            }
            this.C0 = e6.t.J;
        }
        if (zBooleanValue || !e2Var2.j.equals(e2Var.j)) {
            this.C0 = this.C0.a().O(e2Var.j).K();
        }
        e6.t tVarJ0 = J0();
        boolean zEquals2 = tVarJ0.equals(this.X);
        this.X = tVarJ0;
        boolean z3 = e2Var2.l != e2Var.l;
        boolean z4 = e2Var2.e != e2Var.e;
        if (z4 || z3) {
            C1();
        }
        boolean z10 = e2Var2.g;
        boolean z11 = e2Var.g;
        boolean z12 = z10 != z11;
        if (z12) {
            B1(z11);
        }
        if (!zEquals) {
            this.n.g(0, new h6.s.a() { // from class: androidx.media3.exoplayer.n
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    e6.z.d dVar = (e6.z.d) obj;
                    dVar.onTimelineChanged(e2Var.a, i);
                }
            });
        }
        if (z) {
            final e6.z.e eVarY0 = Y0(i2, e2Var2, i3);
            final e6.z.e eVarX0 = X0(j);
            this.n.g(11, new h6.s.a() { // from class: androidx.media3.exoplayer.l0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    q0.y(i2, eVarY0, eVarX0, (e6.z.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.n.g(1, new h6.s.a() { // from class: androidx.media3.exoplayer.m0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onMediaItemTransition(rVar, iIntValue);
                }
            });
        }
        if (e2Var2.f != e2Var.f) {
            this.n.g(10, new h6.s.a() { // from class: androidx.media3.exoplayer.n0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onPlayerErrorChanged(e2Var.f);
                }
            });
            if (e2Var.f != null) {
                this.n.g(10, new h6.s.a() { // from class: androidx.media3.exoplayer.o0
                    @Override // h6.s.a
                    public final void invoke(Object obj) {
                        ((e6.z.d) obj).onPlayerError(e2Var.f);
                    }
                });
            }
        }
        e7.y yVar = e2Var2.i;
        e7.y yVar2 = e2Var.i;
        if (yVar != yVar2) {
            this.j.i(yVar2.e);
            this.n.g(2, new h6.s.a() { // from class: androidx.media3.exoplayer.p0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onTracksChanged(e2Var.i.d);
                }
            });
        }
        if (!zEquals2) {
            final e6.t tVar = this.X;
            this.n.g(14, new h6.s.a() { // from class: androidx.media3.exoplayer.o
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onMediaMetadataChanged(tVar);
                }
            });
        }
        if (z12) {
            this.n.g(3, new h6.s.a() { // from class: androidx.media3.exoplayer.p
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    q0.P(e2Var, (e6.z.d) obj);
                }
            });
        }
        if (z4 || z3) {
            this.n.g(-1, new h6.s.a() { // from class: androidx.media3.exoplayer.q
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    e2 e2Var3 = e2Var;
                    ((e6.z.d) obj).onPlayerStateChanged(e2Var3.l, e2Var3.e);
                }
            });
        }
        if (z4) {
            this.n.g(4, new h6.s.a() { // from class: androidx.media3.exoplayer.r
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onPlaybackStateChanged(e2Var.e);
                }
            });
        }
        if (z3 || e2Var2.m != e2Var.m) {
            this.n.g(5, new h6.s.a() { // from class: androidx.media3.exoplayer.y
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    e2 e2Var3 = e2Var;
                    ((e6.z.d) obj).onPlayWhenReadyChanged(e2Var3.l, e2Var3.m);
                }
            });
        }
        if (e2Var2.n != e2Var.n) {
            this.n.g(6, new h6.s.a() { // from class: androidx.media3.exoplayer.i0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onPlaybackSuppressionReasonChanged(e2Var.n);
                }
            });
        }
        if (e2Var2.n() != e2Var.n()) {
            this.n.g(7, new h6.s.a() { // from class: androidx.media3.exoplayer.j0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onIsPlayingChanged(e2Var.n());
                }
            });
        }
        if (!e2Var2.o.equals(e2Var.o)) {
            this.n.g(12, new h6.s.a() { // from class: androidx.media3.exoplayer.k0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onPlaybackParametersChanged(e2Var.o);
                }
            });
        }
        y1();
        this.n.e();
        if (e2Var2.p != e2Var.p) {
            Iterator<ExoPlayer.a> it = this.o.iterator();
            while (it.hasNext()) {
                it.next().l(e2Var.p);
            }
        }
    }

    private void B1(boolean z) {
        e6.a0 a0Var = this.u0;
        if (a0Var != null) {
            if (z && !this.v0) {
                a0Var.a(this.t0);
                this.v0 = true;
            } else {
                if (z || !this.v0) {
                    return;
                }
                a0Var.b(this.t0);
                this.v0 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1() {
        int playbackState = getPlaybackState();
        boolean z = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean zB1 = b1();
                h6.v0 v0Var = this.B;
                if (getPlayWhenReady() && !zB1) {
                    z = true;
                }
                v0Var.g(z);
                this.C.g(getPlayWhenReady());
                return;
            }
            if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.B.g(false);
        this.C.g(false);
    }

    private void D1() {
        this.e.b();
        if (Thread.currentThread() != getApplicationLooper().getThread()) {
            String strG = h6.q0.G("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), getApplicationLooper().getThread().getName());
            if (this.r0) {
                throw new IllegalStateException(strG);
            }
            h6.t.i("ExoPlayerImpl", strG, this.s0 ? null : new IllegalStateException());
            this.s0 = true;
        }
    }

    private static e6.g0 I0(e6.g0 g0Var, com.google.common.collect.e1<Integer> e1Var) {
        e6.g0.c cVarA = g0Var.a();
        d3 d3VarJ = e1Var.j();
        while (d3VarJ.hasNext()) {
            cVarA.U(((Integer) d3VarJ.next()).intValue(), true);
        }
        return cVarA.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e6.t J0() {
        e6.d0 currentTimeline = getCurrentTimeline();
        if (currentTimeline.q()) {
            return this.C0;
        }
        return this.C0.a().M(currentTimeline.n(getCurrentMediaItemIndex(), this.b).c.e).K();
    }

    private int L0(boolean z) {
        if (this.P) {
            return 4;
        }
        s2 s2Var = this.E;
        if (s2Var == null || s2Var.a()) {
            return (this.D0.n != 1 || z) ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e6.k M0(q2 q2Var) {
        return new e6.k.b(0).g(q2Var != null ? q2Var.l() : 0).f(q2Var != null ? q2Var.k() : 0).e();
    }

    private e6.d0 N0() {
        return new g2(this.q, this.T);
    }

    private List<b7.d0> O0(List<e6.r> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.s.g(list.get(i)));
        }
        return arrayList;
    }

    public static /* synthetic */ void P(e2 e2Var, e6.z.d dVar) {
        dVar.onLoadingChanged(e2Var.g);
        dVar.onIsLoadingChanged(e2Var.g);
    }

    private f2 P0(f2.b bVar) {
        int iU0 = U0(this.D0);
        i1 i1Var = this.m;
        e6.d0 d0Var = this.D0.a;
        if (iU0 == -1) {
            iU0 = 0;
        }
        return new f2(i1Var, bVar, d0Var, iU0, this.w, i1Var.L());
    }

    private Pair<Boolean, Integer> Q0(e2 e2Var, e2 e2Var2, boolean z, int i, boolean z2, boolean z3) {
        e6.d0 d0Var = e2Var2.a;
        e6.d0 d0Var2 = e2Var.a;
        if (d0Var2.q() && d0Var.q()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (d0Var2.q() != d0Var.q()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (d0Var.n(d0Var.h(e2Var2.b.a, this.p).c, this.b).a.equals(d0Var2.n(d0Var2.h(e2Var.b.a, this.p).c, this.b).a)) {
            if (z && i == 0 && e2Var2.b.d < e2Var.b.d) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            return (z && i == 1 && z3) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i2));
    }

    private long S0(e2 e2Var) {
        if (!e2Var.b.b()) {
            return h6.q0.A1(T0(e2Var));
        }
        e2Var.a.h(e2Var.b.a, this.p);
        return e2Var.c == -9223372036854775807L ? e2Var.a.n(U0(e2Var), this.b).b() : this.p.n() + h6.q0.A1(e2Var.c);
    }

    private long T0(e2 e2Var) {
        if (e2Var.a.q()) {
            return h6.q0.U0(this.F0);
        }
        long jM = e2Var.p ? e2Var.m() : e2Var.s;
        return e2Var.b.b() ? jM : j1(e2Var.a, e2Var.b, jM);
    }

    private int U0(e2 e2Var) {
        return e2Var.a.q() ? this.E0 : e2Var.a.h(e2Var.b.a, this.p).c;
    }

    private Pair<Object, Long> V0(e6.d0 d0Var, e6.d0 d0Var2, int i, long j) {
        if (d0Var.q() || d0Var2.q()) {
            boolean z = !d0Var.q() && d0Var2.q();
            return e1(d0Var2, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair<Object, Long> pairJ = d0Var.j(this.b, this.p, i, h6.q0.U0(j));
        Object obj = ((Pair) h6.q0.i(pairJ)).first;
        if (d0Var2.b(obj) != -1) {
            return pairJ;
        }
        int iU0 = i1.U0(this.b, this.p, this.K, this.L, obj, d0Var, d0Var2);
        return iU0 != -1 ? e1(d0Var2, iU0, d0Var2.n(iU0, this.b).b()) : e1(d0Var2, -1, -9223372036854775807L);
    }

    private e6.z.e X0(long j) {
        Object obj;
        e6.r rVar;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        int currentPeriodIndex = getCurrentPeriodIndex();
        if (this.D0.a.q()) {
            obj = null;
            rVar = null;
            obj2 = null;
        } else {
            e2 e2Var = this.D0;
            Object obj3 = e2Var.b.a;
            e2Var.a.h(obj3, this.p);
            currentPeriodIndex = this.D0.a.b(obj3);
            obj2 = obj3;
            obj = this.D0.a.n(currentMediaItemIndex, this.b).a;
            rVar = this.b.c;
        }
        int i = currentPeriodIndex;
        long jA1 = h6.q0.A1(j);
        long jA2 = this.D0.b.b() ? h6.q0.A1(Z0(this.D0)) : jA1;
        b7.d0.b bVar = this.D0.b;
        return new e6.z.e(obj, currentMediaItemIndex, rVar, obj2, i, jA1, jA2, bVar.b, bVar.c);
    }

    private e6.z.e Y0(int i, e2 e2Var, int i2) {
        int i3;
        int i4;
        Object obj;
        e6.r rVar;
        Object obj2;
        long jZ0;
        long jZ1;
        e6.d0.b bVar = new e6.d0.b();
        if (e2Var.a.q()) {
            i3 = i2;
            i4 = i3;
            obj = null;
            rVar = null;
            obj2 = null;
        } else {
            Object obj3 = e2Var.b.a;
            e2Var.a.h(obj3, bVar);
            int i5 = bVar.c;
            int iB = e2Var.a.b(obj3);
            Object obj4 = e2Var.a.n(i5, this.b).a;
            rVar = this.b.c;
            obj2 = obj3;
            i4 = iB;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (e2Var.b.b()) {
                b7.d0.b bVar2 = e2Var.b;
                jZ0 = bVar.b(bVar2.b, bVar2.c);
                jZ1 = Z0(e2Var);
            } else {
                jZ0 = e2Var.b.e != -1 ? Z0(this.D0) : bVar.e + bVar.d;
                jZ1 = jZ0;
            }
        } else if (e2Var.b.b()) {
            jZ0 = e2Var.s;
            jZ1 = Z0(e2Var);
        } else {
            jZ0 = bVar.e + e2Var.s;
            jZ1 = jZ0;
        }
        long jA1 = h6.q0.A1(jZ0);
        long jA2 = h6.q0.A1(jZ1);
        b7.d0.b bVar3 = e2Var.b;
        return new e6.z.e(obj, i3, rVar, obj2, i4, jA1, jA2, bVar3.b, bVar3.c);
    }

    private static long Z0(e2 e2Var) {
        e6.d0.c cVar = new e6.d0.c();
        e6.d0.b bVar = new e6.d0.b();
        e2Var.a.h(e2Var.b.a, bVar);
        return e2Var.c == -9223372036854775807L ? e2Var.a.n(bVar.c, cVar).c() : bVar.o() + e2Var.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1(i1.e eVar) {
        int i;
        long j;
        boolean z;
        long jJ1;
        int i2 = this.M - eVar.c;
        this.M = i2;
        boolean z2 = true;
        if (eVar.d) {
            this.N = eVar.e;
            this.O = true;
        }
        if (i2 == 0) {
            e6.d0 d0Var = eVar.b.a;
            int currentMediaItemIndex = -1;
            if (!this.D0.a.q() && d0Var.q()) {
                this.E0 = -1;
                this.F0 = 0L;
            }
            if (!d0Var.q()) {
                List<e6.d0> listF = ((g2) d0Var).F();
                com.google.common.base.s.y(listF.size() == this.q.size());
                for (int i3 = 0; i3 < listF.size(); i3++) {
                    this.q.get(i3).a(listF.get(i3));
                }
            }
            long j2 = -9223372036854775807L;
            if (this.O) {
                boolean z3 = eVar.b.a.q() && this.D0.a.q();
                boolean zEquals = eVar.b.b.equals(this.D0.b);
                boolean z4 = eVar.b.d == this.D0.s;
                if (z3 || (zEquals && z4)) {
                    z2 = false;
                }
                if (z2) {
                    currentMediaItemIndex = getCurrentMediaItemIndex();
                    if (d0Var.q() || eVar.b.b.b()) {
                        jJ1 = eVar.b.d;
                    } else {
                        e2 e2Var = eVar.b;
                        jJ1 = j1(d0Var, e2Var.b, e2Var.d);
                    }
                    j2 = jJ1;
                }
                z = z2;
                long j3 = j2;
                i = currentMediaItemIndex;
                j = j3;
            } else {
                i = -1;
                j = -9223372036854775807L;
                z = false;
            }
            this.O = false;
            A1(eVar.b, 1, z, this.N, j, i, false);
        }
    }

    private static e2 c1(e2 e2Var, int i) {
        e2 e2VarH = e2Var.h(i);
        return (i == 1 || i == 4) ? e2VarH.b(false) : e2VarH;
    }

    private e2 d1(e2 e2Var, e6.d0 d0Var, Pair<Object, Long> pair) {
        com.google.common.base.s.d(d0Var.q() || pair != null);
        e6.d0 d0Var2 = e2Var.a;
        long jS0 = S0(e2Var);
        e2 e2VarJ = e2Var.j(d0Var);
        if (d0Var.q()) {
            b7.d0.b bVarL = e2.l();
            long jU0 = h6.q0.U0(this.F0);
            e2 e2VarC = e2VarJ.d(bVarL, jU0, jU0, jU0, 0L, b7.l1.d, this.c, com.google.common.collect.v0.y()).c(bVarL);
            e2VarC.q = e2VarC.s;
            return e2VarC;
        }
        Object obj = e2VarJ.b.a;
        boolean zEquals = obj.equals(((Pair) h6.q0.i(pair)).first);
        b7.d0.b bVar = !zEquals ? new b7.d0.b(pair.first) : e2VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jU1 = h6.q0.U0(jS0);
        if (!d0Var2.q()) {
            jU1 -= d0Var2.h(obj, this.p).o();
            if (zEquals && jU1 - jLongValue == 1 && jU1 == d0Var2.h(obj, this.p).d) {
                jU1--;
            }
        }
        if (!zEquals || jLongValue < jU1) {
            b7.d0.b bVar2 = bVar;
            com.google.common.base.s.y(!bVar2.b());
            e2 e2VarC2 = e2VarJ.d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? b7.l1.d : e2VarJ.h, !zEquals ? this.c : e2VarJ.i, !zEquals ? com.google.common.collect.v0.y() : e2VarJ.j).c(bVar2);
            e2VarC2.q = jLongValue;
            return e2VarC2;
        }
        if (jLongValue != jU1) {
            b7.d0.b bVar3 = bVar;
            com.google.common.base.s.y(!bVar3.b());
            long jMax = Math.max(0L, e2VarJ.r - (jLongValue - jU1));
            long j = e2VarJ.q;
            if (e2VarJ.k.equals(e2VarJ.b)) {
                j = jLongValue + jMax;
            }
            e2 e2VarD = e2VarJ.d(bVar3, jLongValue, jLongValue, jLongValue, jMax, e2VarJ.h, e2VarJ.i, e2VarJ.j);
            e2VarD.q = j;
            return e2VarD;
        }
        int iB = d0Var.b(e2VarJ.k.a);
        if (iB != -1 && d0Var.f(iB, this.p).c == d0Var.h(bVar.a, this.p).c) {
            return e2VarJ;
        }
        d0Var.h(bVar.a, this.p);
        long jB = bVar.b() ? this.p.b(bVar.b, bVar.c) : this.p.d;
        b7.d0.b bVar4 = bVar;
        e2 e2VarC3 = e2VarJ.d(bVar4, e2VarJ.s, e2VarJ.s, e2VarJ.d, jB - e2VarJ.s, e2VarJ.h, e2VarJ.i, e2VarJ.j).c(bVar4);
        e2VarC3.q = jB;
        return e2VarC3;
    }

    private Pair<Object, Long> e1(e6.d0 d0Var, int i, long j) {
        if (d0Var.q()) {
            this.E0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.F0 = j;
            return null;
        }
        if (i == -1 || i >= d0Var.p()) {
            i = d0Var.a(this.L);
            j = d0Var.n(i, this.b).b();
        }
        return d0Var.j(this.b, this.p, i, h6.q0.U0(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1(final int i, final int i2) {
        if (i == this.j0.b() && i2 == this.j0.a()) {
            return;
        }
        this.j0 = new h6.e0(i, i2);
        this.n.j(24, new h6.s.a() { // from class: androidx.media3.exoplayer.t
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((e6.z.d) obj).onSurfaceSizeChanged(i, i2);
            }
        });
        n1(2, 14, new h6.e0(i, i2));
    }

    private void g1() {
        e2 e2Var = this.D0;
        z1(e2Var.l, e2Var.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(int i, final int i2) {
        D1();
        n1(1, 10, Integer.valueOf(i2));
        n1(2, 10, Integer.valueOf(i2));
        this.n.j(21, new h6.s.a() { // from class: androidx.media3.exoplayer.g0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((e6.z.d) obj).onAudioSessionIdChanged(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i1(boolean z) {
        if (this.w0) {
            return;
        }
        if (!z) {
            g1();
        } else if (this.D0.n == 3) {
            g1();
        }
    }

    private long j1(e6.d0 d0Var, b7.d0.b bVar, long j) {
        d0Var.h(bVar.a, this.p);
        return j + this.p.o();
    }

    private e2 k1(e2 e2Var, int i, int i2) {
        int iU0 = U0(e2Var);
        long jS0 = S0(e2Var);
        e6.d0 d0Var = e2Var.a;
        this.M++;
        l1(i, i2);
        e6.d0 d0VarN0 = N0();
        e2 e2VarD1 = d1(e2Var, d0VarN0, V0(d0Var, d0VarN0, iU0, jS0));
        int i3 = e2VarD1.e;
        if (i3 != 1 && i3 != 4 && iU0 >= i && iU0 < i2) {
            if (i1.U0(this.b, this.p, this.K, this.L, e2Var.b.a, d0Var, d0VarN0) == -1) {
                e2VarD1 = c1(e2VarD1, 4);
            }
        }
        this.m.J0(i, i2, this.T);
        return e2VarD1;
    }

    private void l1(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.q.remove(i3);
        }
        this.T = this.T.cloneAndRemove(i, i2);
    }

    private void m1() {
        if (this.e0 != null) {
            P0(this.y).m(10000).l(null).k();
            this.e0.g(this.x);
            this.e0 = null;
        }
        TextureView textureView = this.g0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.x) {
                h6.t.h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.g0.setSurfaceTextureListener(null);
            }
            this.g0 = null;
        }
        SurfaceHolder surfaceHolder = this.d0;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.x);
            this.d0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1(int i, int i2, Object obj) {
        for (h2 h2Var : this.h) {
            if (i == -1 || h2Var.getTrackType() == i) {
                P0(h2Var).m(i2).l(obj).k();
            }
        }
        for (h2 h2Var2 : this.i) {
            if (h2Var2 != null && (i == -1 || h2Var2.getTrackType() == i)) {
                P0(h2Var2).m(i2).l(obj).k();
            }
        }
    }

    private void o1(int i, Object obj) {
        n1(-1, i, obj);
    }

    private List<d2.c> p1(List<b7.d0> list, int i) {
        this.q.clear();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            d2.c cVar = new d2.c(list.get(i2), this.r);
            arrayList.add(cVar);
            this.q.add(i2, new f(cVar.b, cVar.a));
        }
        this.T = this.T.a(arrayList.size(), i);
        return arrayList;
    }

    private void s1(List<b7.d0> list, int i, long j, boolean z) {
        long j2;
        int iA;
        int i2;
        int iU0 = U0(this.D0);
        long currentPosition = getCurrentPosition();
        this.M++;
        List<d2.c> listP1 = p1(list, i);
        e6.d0 d0VarN0 = N0();
        if (!d0VarN0.q() && i >= d0VarN0.p()) {
            throw new e6.p(d0VarN0, i, j);
        }
        if (z) {
            j2 = -9223372036854775807L;
            iA = d0VarN0.a(this.L);
        } else if (i == -1) {
            iA = iU0;
            j2 = currentPosition;
        } else {
            j2 = j;
            iA = i;
        }
        e2 e2VarD1 = d1(this.D0, d0VarN0, e1(d0VarN0, iA, j2));
        if (e2VarD1.e == 1) {
            i2 = 1;
        } else {
            i2 = 4;
            if (!d0VarN0.q()) {
                if (iA == -1) {
                    i2 = e2VarD1.e;
                } else if (iA < d0VarN0.p()) {
                    i2 = 2;
                }
            }
        }
        e2 e2VarC1 = c1(e2VarD1, i2);
        this.m.k1(listP1, iA, h6.q0.U0(j2), this.T);
        A1(e2VarC1, 0, (this.D0.b.a.equals(e2VarC1.b.a) || this.D0.a.q()) ? false : true, 4, T0(e2VarC1), -1, false);
    }

    private void t1(SurfaceHolder surfaceHolder) {
        this.f0 = false;
        this.d0 = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.d0.getSurface();
        if (surface == null || !surface.isValid()) {
            f1(0, 0);
        } else {
            Rect surfaceFrame = this.d0.getSurfaceFrame();
            f1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        v1(surface);
        this.c0 = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v1(Object obj) {
        Object obj2 = this.b0;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        boolean zE1 = this.m.E1(obj, z ? this.D : -9223372036854775807L);
        if (z) {
            Object obj3 = this.b0;
            Surface surface = this.c0;
            if (obj3 == surface) {
                surface.release();
                this.c0 = null;
            }
        }
        this.b0 = obj;
        if (zE1) {
            return;
        }
        x1(m.d(new l6.v(3), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x1(m mVar) {
        e2 e2Var = this.D0;
        e2 e2VarC = e2Var.c(e2Var.b);
        e2VarC.q = e2VarC.s;
        e2VarC.r = 0L;
        e2 e2VarC1 = c1(e2VarC, 1);
        if (mVar != null) {
            e2VarC1 = e2VarC1.f(mVar);
        }
        this.M++;
        this.m.P1();
        A1(e2VarC1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public static /* synthetic */ void y(int i, e6.z.e eVar, e6.z.e eVar2, e6.z.d dVar) {
        dVar.onPositionDiscontinuity(i);
        dVar.onPositionDiscontinuity(eVar, eVar2, i);
    }

    private void y1() {
        e6.z.b bVar = this.W;
        e6.z.b bVarO = h6.q0.O(this.g, this.d);
        this.W = bVarO;
        if (bVarO.equals(bVar)) {
            return;
        }
        this.n.g(13, new h6.s.a() { // from class: androidx.media3.exoplayer.e0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((e6.z.d) obj).onAvailableCommandsChanged(this.a.W);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z1(boolean z, int i) {
        int iL0 = L0(z);
        e2 e2VarA = this.D0;
        if (e2VarA.l == z && e2VarA.n == iL0 && e2VarA.m == i) {
            return;
        }
        this.M++;
        if (e2VarA.p) {
            e2VarA = e2VarA.a();
        }
        e2 e2VarE = e2VarA.e(z, i, iL0);
        this.m.n1(z, i, iL0);
        A1(e2VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public void G0(m6.b bVar) {
        this.t.j((m6.b) com.google.common.base.s.s(bVar));
    }

    public void H0(ExoPlayer.a aVar) {
        this.o.add(aVar);
    }

    public void K0(SurfaceHolder surfaceHolder) {
        D1();
        if (surfaceHolder == null || surfaceHolder != this.d0) {
            return;
        }
        clearVideoSurface();
    }

    public h6.g R0() {
        return this.w;
    }

    public Looper W0() {
        return this.m.L();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void a(b7.d0 d0Var, boolean z) {
        D1();
        r1(Collections.singletonList(d0Var), z);
    }

    @Override // e6.z
    public void b(e6.y yVar) {
        D1();
        if (yVar == null) {
            yVar = e6.y.d;
        }
        if (this.D0.o.equals(yVar)) {
            return;
        }
        e2 e2VarG = this.D0.g(yVar);
        this.M++;
        this.m.p1(yVar);
        A1(e2VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public boolean b1() {
        D1();
        return this.D0.p;
    }

    @Override // e6.z
    public void clearVideoSurface() {
        D1();
        m1();
        v1(null);
        f1(0, 0);
    }

    @Override // e6.z
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        D1();
        K0(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // e6.z
    public void clearVideoTextureView(TextureView textureView) {
        D1();
        if (textureView == null || textureView != this.g0) {
            return;
        }
        clearVideoSurface();
    }

    @Override // e6.z
    public e6.h0 d() {
        D1();
        return this.D0.i.d;
    }

    @Override // e6.z
    public void e(final e6.c cVar, boolean z) {
        D1();
        if (this.w0) {
            return;
        }
        if (!Objects.equals(this.m0, cVar)) {
            this.m0 = cVar;
            n1(1, 3, cVar);
            q2 q2Var = this.A;
            if (q2Var != null) {
                q2Var.o(cVar.b());
            }
            this.n.g(20, new h6.s.a() { // from class: androidx.media3.exoplayer.c0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onAudioAttributesChanged(cVar);
                }
            });
        }
        this.m.f1(this.m0, z);
        this.n.e();
    }

    @Override // e6.z
    public void f(e6.z.d dVar) {
        D1();
        this.n.i((e6.z.d) com.google.common.base.s.s(dVar));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void g(b7.d0 d0Var) {
        D1();
        q1(Collections.singletonList(d0Var));
    }

    @Override // e6.z
    public Looper getApplicationLooper() {
        return this.u;
    }

    @Override // e6.z
    public e6.z.b getAvailableCommands() {
        D1();
        return this.W;
    }

    @Override // e6.z
    public long getBufferedPosition() {
        D1();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        e2 e2Var = this.D0;
        return e2Var.k.equals(e2Var.b) ? h6.q0.A1(this.D0.q) : getDuration();
    }

    @Override // e6.z
    public long getContentBufferedPosition() {
        D1();
        if (this.D0.a.q()) {
            return this.F0;
        }
        e2 e2Var = this.D0;
        if (e2Var.k.d != e2Var.b.d) {
            return e2Var.a.n(getCurrentMediaItemIndex(), this.b).d();
        }
        long j = e2Var.q;
        if (this.D0.k.b()) {
            e2 e2Var2 = this.D0;
            e6.d0.b bVarH = e2Var2.a.h(e2Var2.k.a, this.p);
            long jF = bVarH.f(this.D0.k.b);
            j = jF == Long.MIN_VALUE ? bVarH.d : jF;
        }
        e2 e2Var3 = this.D0;
        return h6.q0.A1(j1(e2Var3.a, e2Var3.k, j));
    }

    @Override // e6.z
    public long getContentPosition() {
        D1();
        return S0(this.D0);
    }

    @Override // e6.z
    public int getCurrentAdGroupIndex() {
        D1();
        if (isPlayingAd()) {
            return this.D0.b.b;
        }
        return -1;
    }

    @Override // e6.z
    public int getCurrentAdIndexInAdGroup() {
        D1();
        if (isPlayingAd()) {
            return this.D0.b.c;
        }
        return -1;
    }

    @Override // e6.z
    public g6.c getCurrentCues() {
        D1();
        return this.q0;
    }

    @Override // e6.z
    public int getCurrentMediaItemIndex() {
        D1();
        int iU0 = U0(this.D0);
        if (iU0 == -1) {
            return 0;
        }
        return iU0;
    }

    @Override // e6.z
    public int getCurrentPeriodIndex() {
        D1();
        if (!this.D0.a.q()) {
            e2 e2Var = this.D0;
            return e2Var.a.b(e2Var.b.a);
        }
        int i = this.E0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // e6.z
    public long getCurrentPosition() {
        D1();
        return h6.q0.A1(T0(this.D0));
    }

    @Override // e6.z
    public e6.d0 getCurrentTimeline() {
        D1();
        return this.D0.a;
    }

    @Override // e6.z
    public long getDuration() {
        D1();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        e2 e2Var = this.D0;
        b7.d0.b bVar = e2Var.b;
        e2Var.a.h(bVar.a, this.p);
        return h6.q0.A1(this.p.b(bVar.b, bVar.c));
    }

    @Override // e6.z
    public long getMaxSeekToPreviousPosition() {
        D1();
        return this.B0;
    }

    @Override // e6.z
    public e6.t getMediaMetadata() {
        D1();
        return this.X;
    }

    @Override // e6.z
    public boolean getPlayWhenReady() {
        D1();
        return this.D0.l;
    }

    @Override // e6.z
    public e6.y getPlaybackParameters() {
        D1();
        return this.D0.o;
    }

    @Override // e6.z
    public int getPlaybackState() {
        D1();
        return this.D0.e;
    }

    @Override // e6.z
    public int getPlaybackSuppressionReason() {
        D1();
        return this.D0.n;
    }

    @Override // e6.z
    public int getRepeatMode() {
        D1();
        return this.K;
    }

    @Override // e6.z
    public long getSeekBackIncrement() {
        D1();
        return this.z0;
    }

    @Override // e6.z
    public long getSeekForwardIncrement() {
        D1();
        return this.A0;
    }

    @Override // e6.z
    public boolean getShuffleModeEnabled() {
        D1();
        return this.L;
    }

    @Override // e6.z
    public long getTotalBufferedDuration() {
        D1();
        return h6.q0.A1(this.D0.r);
    }

    @Override // e6.z
    public e6.g0 getTrackSelectionParameters() {
        D1();
        e6.g0 g0VarC = this.j.c();
        return this.P ? g0VarC.a().O(this.Q).J() : g0VarC;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public e7.x getTrackSelector() {
        D1();
        return this.j;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.common.a getVideoFormat() {
        D1();
        return this.Z;
    }

    @Override // e6.z
    public e6.m0 getVideoSize() {
        D1();
        return this.y0;
    }

    @Override // e6.z
    public float getVolume() {
        D1();
        return this.n0;
    }

    @Override // e6.z
    public void h(final e6.g0 g0Var) {
        e6.g0 g0VarI0;
        D1();
        if (this.j.h()) {
            e6.g0 trackSelectionParameters = getTrackSelectionParameters();
            if (this.P) {
                this.Q = g0Var.I;
                g0VarI0 = I0(g0Var, this.R.a);
            } else {
                g0VarI0 = g0Var;
            }
            if (!g0VarI0.equals(this.j.c())) {
                this.j.m(g0VarI0);
            }
            if (trackSelectionParameters.equals(g0Var)) {
                return;
            }
            this.n.j(19, new h6.s.a() { // from class: androidx.media3.exoplayer.h0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onTrackSelectionParametersChanged(g0Var);
                }
            });
        }
    }

    @Override // e6.z
    public void i(e6.z.d dVar) {
        this.n.c((e6.z.d) com.google.common.base.s.s(dVar));
    }

    @Override // e6.z
    public boolean isPlayingAd() {
        D1();
        return this.D0.b.b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        D1();
        return this.P;
    }

    @Override // e6.e
    protected void o(int i, long j, int i2, boolean z) {
        D1();
        if (i == -1) {
            return;
        }
        com.google.common.base.s.d(i >= 0);
        e6.d0 d0Var = this.D0.a;
        if (d0Var.q() || i < d0Var.p()) {
            this.t.n();
            this.M++;
            if (isPlayingAd()) {
                h6.t.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                i1.e eVar = new i1.e(this.D0);
                eVar.b(1);
                this.l.a(eVar);
                return;
            }
            e2 e2VarC1 = this.D0;
            int i3 = e2VarC1.e;
            if (i3 == 3 || (i3 == 4 && !d0Var.q())) {
                e2VarC1 = c1(this.D0, 2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            e2 e2VarD1 = d1(e2VarC1, d0Var, e1(d0Var, i, j));
            this.m.W0(d0Var, i, h6.q0.U0(j));
            A1(e2VarD1, 0, true, 1, T0(e2VarD1), currentMediaItemIndex, z);
        }
    }

    @Override // e6.z
    public void prepare() {
        D1();
        e2 e2Var = this.D0;
        if (e2Var.e != 1) {
            return;
        }
        e2 e2VarF = e2Var.f(null);
        e2 e2VarC1 = c1(e2VarF, e2VarF.a.q() ? 4 : 2);
        this.M++;
        this.m.D0();
        A1(e2VarC1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public void q1(List<b7.d0> list) {
        D1();
        r1(list, true);
    }

    public void r1(List<b7.d0> list, boolean z) {
        D1();
        s1(list, -1, -9223372036854775807L, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void release() {
        h6.t.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.2] [" + h6.q0.e + "] [" + e6.s.b() + "]");
        D1();
        this.z.d(false);
        q2 q2Var = this.A;
        if (q2Var != null) {
            q2Var.n();
        }
        this.B.g(false);
        this.C.g(false);
        s2 s2Var = this.E;
        if (s2Var != null) {
            s2Var.disable();
        }
        g gVar = this.H;
        if (gVar != null && Build.VERSION.SDK_INT >= 34) {
            gVar.d();
        }
        this.G.j();
        if (!this.m.F0()) {
            this.n.j(10, new h6.s.a() { // from class: androidx.media3.exoplayer.u
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onPlayerError(m.d(new l6.v(1), 1003));
                }
            });
        }
        this.n.h();
        this.k.removeCallbacksAndMessages(null);
        this.v.e(this.t);
        e2 e2Var = this.D0;
        if (e2Var.p) {
            this.D0 = e2Var.a();
        }
        e2 e2VarC1 = c1(this.D0, 1);
        this.D0 = e2VarC1;
        e2 e2VarC = e2VarC1.c(e2VarC1.b);
        this.D0 = e2VarC;
        e2VarC.q = e2VarC.s;
        this.D0.r = 0L;
        this.t.release();
        m1();
        Surface surface = this.c0;
        if (surface != null) {
            surface.release();
            this.c0 = null;
        }
        if (this.v0) {
            ((e6.a0) com.google.common.base.s.s(this.u0)).b(this.t0);
            this.v0 = false;
        }
        this.q0 = g6.c.d;
        this.w0 = true;
    }

    @Override // e6.z
    public void removeMediaItems(int i, int i2) {
        D1();
        com.google.common.base.s.d(i >= 0 && i2 >= i);
        int size = this.q.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        e2 e2VarK1 = k1(this.D0, i, iMin);
        A1(e2VarK1, 0, !e2VarK1.b.a.equals(this.D0.b.a), 4, T0(e2VarK1), -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        D1();
        n1(4, 15, imageOutput);
    }

    @Override // e6.z
    public void setMediaItems(List<e6.r> list, boolean z) {
        D1();
        r1(O0(list), z);
    }

    @Override // e6.z
    public void setPlayWhenReady(boolean z) {
        D1();
        z1(z, 1);
    }

    @Override // e6.z
    public void setRepeatMode(final int i) {
        D1();
        if (this.K != i) {
            this.K = i;
            this.m.s1(i);
            this.n.g(8, new h6.s.a() { // from class: androidx.media3.exoplayer.v
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onRepeatModeChanged(i);
                }
            });
            y1();
            this.n.e();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z) {
        e6.g0 g0VarJ;
        D1();
        if (z == this.P) {
            return;
        }
        this.P = z;
        if (!this.R.a.isEmpty() && this.j.h()) {
            e6.g0 g0VarC = this.j.c();
            if (z) {
                this.Q = g0VarC.I;
                g0VarJ = I0(g0VarC, this.R.a);
            } else {
                g0VarJ = g0VarC.a().O(this.Q).J();
                this.Q = null;
            }
            if (!g0VarJ.equals(g0VarC)) {
                this.j.m(g0VarJ);
            }
        }
        this.m.u1(z);
        g1();
    }

    @Override // e6.z
    public void setShuffleModeEnabled(final boolean z) {
        D1();
        if (this.L != z) {
            this.L = z;
            this.m.z1(z);
            this.n.g(9, new h6.s.a() { // from class: androidx.media3.exoplayer.f0
                @Override // h6.s.a
                public final void invoke(Object obj) {
                    ((e6.z.d) obj).onShuffleModeEnabledChanged(z);
                }
            });
            y1();
            this.n.e();
        }
    }

    @Override // e6.z
    public void setVideoSurface(Surface surface) {
        D1();
        m1();
        v1(surface);
        int i = surface == null ? 0 : -1;
        f1(i, i);
    }

    @Override // e6.z
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        D1();
        if (surfaceView instanceof h7.s) {
            m1();
            v1(surfaceView);
            t1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                w1(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m1();
            this.e0 = (SphericalGLSurfaceView) surfaceView;
            P0(this.y).m(10000).l(this.e0).k();
            this.e0.d(this.x);
            v1(this.e0.getVideoSurface());
            t1(surfaceView.getHolder());
        }
    }

    @Override // e6.z
    public void setVideoTextureView(TextureView textureView) {
        D1();
        if (textureView == null) {
            clearVideoSurface();
            return;
        }
        m1();
        this.g0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            h6.t.h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            v1(null);
            f1(0, 0);
        } else {
            u1(surfaceTexture);
            f1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // e6.z
    public void setVolume(float f2) {
        D1();
        final float fN = h6.q0.n(f2, 0.0f, 1.0f);
        float f3 = this.n0;
        if (f3 == fN) {
            return;
        }
        if (fN != 0.0f) {
            f3 = fN;
        }
        this.o0 = f3;
        this.n0 = fN;
        this.m.G1(fN);
        this.n.j(22, new h6.s.a() { // from class: androidx.media3.exoplayer.s
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((e6.z.d) obj).onVolumeChanged(fN);
            }
        });
    }

    @Override // e6.z
    public void stop() {
        D1();
        x1(null);
        this.q0 = new g6.c(com.google.common.collect.v0.y(), this.D0.s);
    }

    public void w1(SurfaceHolder surfaceHolder) {
        D1();
        if (surfaceHolder == null) {
            clearVideoSurface();
            return;
        }
        m1();
        this.f0 = true;
        this.d0 = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            v1(null);
            f1(0, 0);
        } else {
            v1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            f1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // e6.z
    public m getPlayerError() {
        D1();
        return this.D0.f;
    }
}
