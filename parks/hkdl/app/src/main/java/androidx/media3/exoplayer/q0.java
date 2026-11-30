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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class q0 extends x5.e implements ExoPlayer {
    private final q2 A;
    private long A0;
    private final z5.y0 B;
    private long B0;
    private final z5.d1 C;
    private long C0;
    private final long D;
    private x5.t D0;
    private final s2 E;
    private e2 E0;
    private final z5.g<Integer> F;
    private int F0;
    private final z5.j0 G;
    private long G0;
    private final g H;
    private final c I;
    private final c J;
    private int K;
    private boolean L;
    private int M;
    private int N;
    private boolean O;
    private boolean P;
    private com.google.common.collect.p0<Integer> Q;
    private f6.k0 R;
    private f6.l0 S;
    private z6.d1 T;
    private ExoPlayer.c U;
    private boolean V;
    private x5.z.b W;
    private x5.t X;
    private x5.t Y;
    private androidx.media3.common.a Z;
    private androidx.media3.common.a a0;
    private Object b0;
    final androidx.media3.exoplayer.trackselection.y c;
    private Surface c0;
    final x5.z.b d;
    private SurfaceHolder d0;
    private final z5.l e = new z5.l();
    private SphericalGLSurfaceView e0;
    private final Context f;
    private boolean f0;
    private final x5.z g;
    private TextureView g0;
    private final h2[] h;
    private int h0;
    private final h2[] i;
    private int i0;
    private final androidx.media3.exoplayer.trackselection.x j;
    private z5.h0 j0;
    private final z5.r k;
    private f6.c k0;
    private final i1.f l;
    private f6.c l0;
    private final i1 m;
    private x5.c m0;
    private final z5.u<x5.z.d> n;
    private float n0;
    private final CopyOnWriteArraySet<ExoPlayer.a> o;
    private float o0;
    private final x5.d0.b p;
    private boolean p0;
    private final List<f> q;
    private y5.c q0;
    private final boolean r;
    private c7.t r0;
    private final z6.d0.a s;
    private boolean s0;
    private final g6.a t;
    private boolean t0;
    private final Looper u;
    private int u0;
    private final androidx.media3.exoplayer.upstream.d v;
    private x5.a0 v0;
    private final z5.i w;
    private boolean w0;
    private final d x;
    private boolean x0;
    private final e y;
    private x5.k y0;
    private final androidx.media3.common.audio.c z;
    private x5.m0 z0;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {
        public static /* synthetic */ void a(Context context, boolean z, q0 q0Var, g6.k2 k2Var) {
            g6.h2 h2VarK = g6.h2.k(context);
            if (h2VarK == null) {
                z5.v.h("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return;
            }
            if (z) {
                q0Var.O1(h2VarK);
            }
            k2Var.b(h2VarK.r());
        }

        public static void b(final Context context, final q0 q0Var, final boolean z, final g6.k2 k2Var) {
            q0Var.Z1().c(q0Var.d2(), (Handler.Callback) null).j(new Runnable() { // from class: androidx.media3.exoplayer.r0
                @Override // java.lang.Runnable
                public final void run() {
                    q0.b.a(context, z, q0Var, k2Var);
                }
            });
        }
    }

    private final class c {
        private final int a;
        private final Map<f6.b, List<String>> b;
        private androidx.media3.exoplayer.b c;

        private androidx.media3.exoplayer.b b(androidx.media3.exoplayer.b bVar, List<String> list) {
            androidx.media3.exoplayer.b.C0015b c0015bC = bVar.c();
            HashSet hashSet = new HashSet(list);
            for (String str : bVar.e()) {
                if (!hashSet.contains(str)) {
                    c0015bC.b(str);
                }
            }
            return c0015bC.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(androidx.media3.exoplayer.b bVar) {
            for (Map.Entry entry : new HashMap(this.b).entrySet()) {
                f6.b bVar2 = (f6.b) entry.getKey();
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
    final class d implements c7.k0, h6.u, b7.h, r6.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, androidx.media3.common.audio.c.c, q2.b, ExoPlayer.a, z5.j0.b {
        private d() {
        }

        public void a(z5.k0 k0Var) {
            q0.this.B2(m.f(k0Var, 1003));
        }

        @Override // h6.u
        public void b(h6.v.a aVar) {
            q0.this.t.b(aVar);
        }

        @Override // h6.u
        public void c(Exception exc) {
            q0.this.t.c(exc);
        }

        @Override // h6.u
        public void d(h6.v.a aVar) {
            q0.this.t.d(aVar);
        }

        @Override // h6.u
        public void e(String str) {
            q0.this.t.e(str);
        }

        @Override // h6.u
        public void f(String str, long j, long j2) {
            q0.this.t.f(str, j, j2);
        }

        @Override // h6.u
        public void g(f6.c cVar) {
            q0.this.t.g(cVar);
            q0.this.a0 = null;
            q0.this.l0 = null;
        }

        @Override // h6.u
        public void h(Exception exc) {
            q0.this.t.h(exc);
        }

        @Override // h6.u
        public void i(f6.c cVar) {
            q0.this.l0 = cVar;
            q0.this.t.i(cVar);
        }

        @Override // h6.u
        public void j(androidx.media3.common.a aVar, f6.d dVar) {
            q0.this.a0 = aVar;
            q0.this.t.j(aVar, dVar);
        }

        @Override // h6.u
        public void k(long j) {
            q0.this.t.k(j);
        }

        @Override // h6.u
        public void l(int i, long j, long j2) {
            q0.this.t.l(i, j, j2);
        }

        public void m() {
            q0.this.D2(false, 3);
        }

        @Override // h6.u
        public void n(androidx.media3.exoplayer.b bVar) {
            q0.this.I.c(bVar);
        }

        @Override // h6.u
        public void onAudioSessionIdChanged(final int i) {
            q0.this.F.h(new com.google.common.base.h() { // from class: androidx.media3.exoplayer.a1
                public final Object apply(Object obj) {
                    return Integer.valueOf(i);
                }
            }, new com.google.common.base.h() { // from class: androidx.media3.exoplayer.b1
                public final Object apply(Object obj) {
                    return Integer.valueOf(i);
                }
            });
        }

        @Override // b7.h
        public void onCues(final List<y5.a> list) {
            q0.this.n.j(27, new z5.u.a() { // from class: androidx.media3.exoplayer.w0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onCues(list);
                }
            });
        }

        @Override // c7.k0
        public void onDroppedFrames(int i, long j) {
            q0.this.t.onDroppedFrames(i, j);
        }

        @Override // r6.b
        public void onMetadata(final x5.u uVar) {
            q0 q0Var = q0.this;
            q0Var.D0 = q0Var.D0.a().O(uVar).K();
            x5.t tVarR1 = q0.this.R1();
            if (!tVarR1.equals(q0.this.X)) {
                q0.this.X = tVarR1;
                q0.this.n.g(14, new z5.u.a() { // from class: androidx.media3.exoplayer.u0
                    public final void invoke(Object obj) {
                        ((x5.z.d) obj).onMediaMetadataChanged(q0.this.X);
                    }
                });
            }
            q0.this.n.g(28, new z5.u.a() { // from class: androidx.media3.exoplayer.v0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onMetadata(uVar);
                }
            });
            q0.this.n.e();
        }

        @Override // c7.k0
        public void onRenderedFirstFrame(Object obj, long j) {
            q0.this.t.onRenderedFirstFrame(obj, j);
            if (q0.this.b0 == obj) {
                q0.this.n.j(26, new z5.u.a() { // from class: f6.a0
                    public final void invoke(Object obj2) {
                        ((x5.z.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // h6.u
        public void onSkipSilenceEnabledChanged(final boolean z) {
            if (q0.this.p0 == z) {
                return;
            }
            q0.this.p0 = z;
            q0.this.n.j(23, new z5.u.a() { // from class: androidx.media3.exoplayer.t0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onSkipSilenceEnabledChanged(z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            q0.this.y2(surfaceTexture);
            q0.this.m2(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            q0.this.z2(null);
            q0.this.m2(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            q0.this.m2(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // c7.k0
        public void onVideoCodecError(Exception exc) {
            q0.this.t.onVideoCodecError(exc);
        }

        @Override // c7.k0
        public void onVideoCodecParametersChanged(androidx.media3.exoplayer.b bVar) {
            q0.this.J.c(bVar);
        }

        @Override // c7.k0
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            q0.this.t.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // c7.k0
        public void onVideoDecoderReleased(String str) {
            q0.this.t.onVideoDecoderReleased(str);
        }

        @Override // c7.k0
        public void onVideoDisabled(f6.c cVar) {
            q0.this.t.onVideoDisabled(cVar);
            q0.this.Z = null;
            q0.this.k0 = null;
        }

        @Override // c7.k0
        public void onVideoEnabled(f6.c cVar) {
            q0.this.k0 = cVar;
            q0.this.t.onVideoEnabled(cVar);
        }

        @Override // c7.k0
        public void onVideoFrameProcessingOffset(long j, int i) {
            q0.this.t.onVideoFrameProcessingOffset(j, i);
        }

        @Override // c7.k0
        public void onVideoInputFormatChanged(androidx.media3.common.a aVar, f6.d dVar) {
            q0.this.Z = aVar;
            q0.this.t.onVideoInputFormatChanged(aVar, dVar);
        }

        @Override // c7.k0
        public void onVideoSizeChanged(final x5.m0 m0Var) {
            q0.this.z0 = m0Var;
            q0.this.n.j(25, new z5.u.a() { // from class: androidx.media3.exoplayer.x0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onVideoSizeChanged(m0Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void p(boolean z) {
            q0.this.G2();
        }

        @Override // androidx.media3.exoplayer.q2.b
        public void q(int i) {
            final x5.k kVarU1 = q0.U1(q0.this.A);
            if (kVarU1.equals(q0.this.y0)) {
                return;
            }
            q0.this.y0 = kVarU1;
            q0.this.n.j(29, new z5.u.a() { // from class: androidx.media3.exoplayer.y0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onDeviceInfoChanged(kVarU1);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void r(Surface surface) {
            q0.this.z2(null);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.b
        public void s(Surface surface) {
            q0.this.z2(surface);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            q0.this.m2(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (q0.this.f0) {
                q0.this.z2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (q0.this.f0) {
                q0.this.z2(null);
            }
            q0.this.m2(0, 0);
        }

        @Override // androidx.media3.exoplayer.q2.b
        public void t(final int i, final boolean z) {
            q0.this.n.j(30, new z5.u.a() { // from class: androidx.media3.exoplayer.z0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // b7.h
        public void onCues(final y5.c cVar) {
            q0.this.q0 = cVar;
            q0.this.n.j(27, new z5.u.a() { // from class: androidx.media3.exoplayer.s0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onCues(cVar);
                }
            });
        }
    }

    private static final class e implements c7.t, d7.a, f2.b {
        private c7.t a;
        private d7.a b;
        private c7.t c;
        private d7.a d;

        private e() {
        }

        @Override // d7.a
        public void a(long j, float[] fArr) {
            d7.a aVar = this.d;
            if (aVar != null) {
                aVar.a(j, fArr);
            }
            d7.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.a(j, fArr);
            }
        }

        @Override // d7.a
        public void b() {
            d7.a aVar = this.d;
            if (aVar != null) {
                aVar.b();
            }
            d7.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.b();
            }
        }

        @Override // androidx.media3.exoplayer.f2.b
        public void l(int i, Object obj) {
            if (i == 7) {
                this.a = (c7.t) obj;
                return;
            }
            if (i == 8) {
                this.b = (d7.a) obj;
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

        @Override // c7.t
        public void onVideoFrameAboutToBeRendered(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
            c7.t tVar = this.c;
            if (tVar != null) {
                tVar.onVideoFrameAboutToBeRendered(j, j2, aVar, mediaFormat);
            }
            c7.t tVar2 = this.a;
            if (tVar2 != null) {
                tVar2.onVideoFrameAboutToBeRendered(j, j2, aVar, mediaFormat);
            }
        }
    }

    private static final class f implements p1 {
        private final Object a;
        private final z6.d0 b;
        private x5.d0 c;

        public f(Object obj, z6.a0 a0Var) {
            this.a = obj;
            this.b = a0Var;
            this.c = a0Var.Z();
        }

        @Override // androidx.media3.exoplayer.p1
        public Object a() {
            return this.a;
        }

        @Override // androidx.media3.exoplayer.p1
        public x5.d0 b() {
            return this.c;
        }

        public void c(x5.d0 d0Var) {
            this.c = d0Var;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g {
        private final WeakReference<Context> a;
        private final IntConsumer b;

        /* JADX INFO: Access modifiers changed from: private */
        public void c(int i) {
            if (q0.this.x0) {
                return;
            }
            q0.this.s2(1, 19, Integer.valueOf(i));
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
            z5.r rVarC = q0.this.w.c(q0.this.u, (Handler.Callback) null);
            Objects.requireNonNull(rVarC);
            context.registerDeviceIdChangeListener(new f6.b0(rVarC), intConsumer);
        }
    }

    static {
        x5.s.a("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public q0(ExoPlayer.b bVar, x5.z zVar) {
        z5.i iVar;
        try {
            z5.v.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.2] [" + z5.t0.e + "]");
            this.f = bVar.a.getApplicationContext();
            this.t = (g6.a) bVar.i.apply(bVar.b);
            this.u0 = bVar.l;
            this.v0 = bVar.m;
            this.m0 = bVar.n;
            this.h0 = bVar.u;
            this.i0 = bVar.v;
            this.p0 = bVar.s;
            this.D = bVar.E;
            d dVar = new d();
            this.x = dVar;
            this.y = new e();
            Handler handler = new Handler(bVar.k);
            f6.j0 j0Var = (f6.j0) bVar.d.get();
            h2[] h2VarArrCreateRenderers = j0Var.createRenderers(handler, dVar, dVar, dVar, dVar);
            this.h = h2VarArrCreateRenderers;
            com.google.common.base.p.y(h2VarArrCreateRenderers.length > 0);
            this.i = new h2[h2VarArrCreateRenderers.length];
            int i = 0;
            while (true) {
                h2[] h2VarArr = this.i;
                if (i >= h2VarArr.length) {
                    break;
                }
                h2 h2Var = this.h[i];
                d dVar2 = this.x;
                h2VarArr[i] = j0Var.createSecondaryRenderer(h2Var, handler, dVar2, dVar2, dVar2, dVar2);
                i++;
            }
            androidx.media3.exoplayer.trackselection.x xVar = (androidx.media3.exoplayer.trackselection.x) bVar.f.get();
            this.j = xVar;
            this.s = (z6.d0.a) bVar.e.get();
            androidx.media3.exoplayer.upstream.d dVar3 = (androidx.media3.exoplayer.upstream.d) bVar.h.get();
            this.v = dVar3;
            this.r = bVar.w;
            this.S = bVar.x;
            this.A0 = bVar.z;
            this.B0 = bVar.A;
            this.C0 = bVar.B;
            this.R = bVar.y;
            this.V = bVar.J;
            Looper looper = bVar.k;
            this.u = looper;
            z5.i iVar2 = bVar.b;
            this.w = iVar2;
            x5.z zVar2 = zVar == null ? this : zVar;
            this.g = zVar2;
            this.n = new z5.u<>(looper, iVar2, new z5.u.b() { // from class: androidx.media3.exoplayer.w
                public final void a(Object obj, x5.n nVar) {
                    ((x5.z.d) obj).onEvents(this.a.g, new x5.z.c(nVar));
                }
            });
            this.o = new CopyOnWriteArraySet<>();
            this.q = new ArrayList();
            this.T = new z6.d1.a(0);
            this.U = ExoPlayer.c.b;
            h2[] h2VarArr2 = this.h;
            androidx.media3.exoplayer.trackselection.y yVar = new androidx.media3.exoplayer.trackselection.y(new f6.i0[h2VarArr2.length], new androidx.media3.exoplayer.trackselection.r[h2VarArr2.length], x5.h0.b, null);
            this.c = yVar;
            this.p = new x5.d0.b();
            x5.z.b bVarE = new x5.z.b.a().c(new int[]{1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32}).d(29, xVar.h()).d(23, bVar.t).d(25, bVar.t).d(33, bVar.t).d(26, bVar.t).d(34, bVar.t).e();
            this.d = bVarE;
            this.W = new x5.z.b.a().b(bVarE).a(4).a(10).e();
            this.k = iVar2.c(looper, (Handler.Callback) null);
            i1.f fVar = new i1.f() { // from class: androidx.media3.exoplayer.x
                @Override // androidx.media3.exoplayer.i1.f
                public final void a(i1.e eVar) {
                    q0 q0Var = this.a;
                    q0Var.k.j(new Runnable() { // from class: androidx.media3.exoplayer.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.h2(eVar);
                        }
                    });
                }
            };
            this.l = fVar;
            this.E0 = e2.k(yVar);
            this.t.w(zVar2, looper);
            g6.k2 k2Var = new g6.k2(bVar.O);
            i1 i1Var = new i1(this.f, this.h, this.i, xVar, yVar, (j1) bVar.g.get(), dVar3, this.K, this.L, this.t, this.S, bVar.C, bVar.D, this.V, bVar.P, looper, iVar2, fVar, k2Var, bVar.L, this.U, this.y, bVar.R);
            this.m = i1Var;
            Looper looperP = i1Var.P();
            this.n0 = 1.0f;
            this.K = 0;
            x5.t tVar = x5.t.J;
            this.X = tVar;
            this.Y = tVar;
            this.D0 = tVar;
            this.F0 = -1;
            this.q0 = y5.c.d;
            this.s0 = true;
            e0(this.t);
            dVar3.g(new Handler(looper), this.t);
            P1(this.x);
            long j = bVar.c;
            if (j > 0) {
                i1Var.H(j);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 31) {
                b.b(this.f, this, bVar.K, k2Var);
            }
            z5.g<Integer> gVar = new z5.g<>(0, looperP, looper, iVar2, new z5.g.a() { // from class: androidx.media3.exoplayer.z
                public final void a(Object obj, Object obj2) {
                    this.a.o2(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
            this.F = gVar;
            gVar.e(new Runnable() { // from class: androidx.media3.exoplayer.a0
                @Override // java.lang.Runnable
                public final void run() {
                    q0 q0Var = this.a;
                    q0Var.F.g(Integer.valueOf(z5.t0.J(q0Var.f)));
                }
            });
            androidx.media3.common.audio.c cVar = new androidx.media3.common.audio.c(bVar.a, looperP, bVar.k, this.x, iVar2);
            z5.i iVar3 = iVar2;
            this.z = cVar;
            cVar.d(bVar.r);
            if (bVar.N) {
                s2 s2Var = bVar.Q;
                this.E = s2Var;
                s2Var.a(new s2.a() { // from class: androidx.media3.exoplayer.b0
                    @Override // androidx.media3.exoplayer.s2.a
                    public final void a(boolean z) {
                        this.a.p2(z);
                    }
                }, this.f, looper, looperP, iVar3);
                iVar3 = iVar3;
            } else {
                this.E = null;
            }
            if (bVar.t) {
                z5.i iVar4 = iVar3;
                iVar = iVar4;
                this.A = new q2(bVar.a, this.x, this.m0.b(), looperP, looper, iVar4);
            } else {
                iVar = iVar3;
                this.A = null;
            }
            int i3 = bVar.q ? bVar.p : (bVar.F == Integer.MAX_VALUE || bVar.G == Integer.MAX_VALUE || bVar.H == Integer.MAX_VALUE || bVar.I == Integer.MAX_VALUE) ? 0 : 1;
            z5.y0 y0Var = new z5.y0(bVar.a, (Looper) r16, iVar);
            this.B = y0Var;
            y0Var.f(i3 != 0);
            z5.d1 d1Var = new z5.d1(bVar.a, looperP, iVar);
            this.C = d1Var;
            int i4 = 2;
            d1Var.f(i3 == 2);
            this.y0 = x5.k.e;
            this.z0 = x5.m0.e;
            this.j0 = z5.h0.c;
            this.H = i2 >= 34 ? new g(bVar.a) : null;
            this.I = new c(1);
            this.J = new c(i4);
            this.G = new z5.j0(this, this.x, iVar, bVar.F, bVar.G, bVar.H, bVar.I);
            i1Var.z1(this.R);
            i1Var.i1(this.m0, bVar.o);
            s2(1, 3, this.m0);
            s2(2, 4, Integer.valueOf(this.h0));
            s2(2, 5, Integer.valueOf(this.i0));
            s2(1, 9, Boolean.valueOf(this.p0));
            s2(6, 8, this.y);
            t2(16, Integer.valueOf(this.u0));
            h6.f fVar2 = bVar.j;
            if (fVar2 != null) {
                s2(1, 20, fVar2);
            }
        } finally {
            this.e.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B2(m mVar) {
        e2 e2Var = this.E0;
        e2 e2VarC = e2Var.c(e2Var.b);
        e2VarC.q = e2VarC.s;
        e2VarC.r = 0L;
        e2 e2VarJ2 = j2(e2VarC, 1);
        if (mVar != null) {
            e2VarJ2 = e2VarJ2.f(mVar);
        }
        this.M++;
        this.m.T1();
        E2(e2VarJ2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void C2() {
        x5.z.b bVar = this.W;
        x5.z.b bVarO = z5.t0.O(this.g, this.d);
        this.W = bVarO;
        if (bVarO.equals(bVar)) {
            return;
        }
        this.n.g(13, new z5.u.a() { // from class: androidx.media3.exoplayer.f0
            public final void invoke(Object obj) {
                ((x5.z.d) obj).onAvailableCommandsChanged(this.a.W);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D2(boolean z, int i) {
        int iT1 = T1(z);
        e2 e2VarA = this.E0;
        if (e2VarA.l == z && e2VarA.n == iT1 && e2VarA.m == i) {
            return;
        }
        this.M++;
        if (e2VarA.p) {
            e2VarA = e2VarA.a();
        }
        e2 e2VarE = e2VarA.e(z, i, iT1);
        this.m.q1(z, i, iT1);
        E2(e2VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void E2(final e2 e2Var, final int i, boolean z, final int i2, long j, int i3, boolean z2) {
        e2 e2Var2 = this.E0;
        this.E0 = e2Var;
        boolean zEquals = e2Var2.a.equals(e2Var.a);
        Pair<Boolean, Integer> pairY1 = Y1(e2Var, e2Var2, z, i2, !zEquals, z2);
        boolean zBooleanValue = ((Boolean) pairY1.first).booleanValue();
        final int iIntValue = ((Integer) pairY1.second).intValue();
        final x5.r rVar = null;
        if (zBooleanValue) {
            if (!e2Var.a.q()) {
                rVar = e2Var.a.n(e2Var.a.h(e2Var.b.a, this.p).c, ((x5.e) this).b).c;
            }
            this.D0 = x5.t.J;
        }
        if (zBooleanValue || !e2Var2.j.equals(e2Var.j)) {
            this.D0 = this.D0.a().N(e2Var.j).K();
        }
        x5.t tVarR1 = R1();
        boolean zEquals2 = tVarR1.equals(this.X);
        this.X = tVarR1;
        boolean z3 = e2Var2.l != e2Var.l;
        boolean z4 = e2Var2.e != e2Var.e;
        if (z4 || z3) {
            G2();
        }
        boolean z5 = e2Var2.g;
        boolean z10 = e2Var.g;
        boolean z11 = z5 != z10;
        if (z11) {
            F2(z10);
        }
        if (!zEquals) {
            this.n.g(0, new z5.u.a() { // from class: androidx.media3.exoplayer.n
                public final void invoke(Object obj) {
                    x5.z.d dVar = (x5.z.d) obj;
                    dVar.onTimelineChanged(e2Var.a, i);
                }
            });
        }
        if (z) {
            final x5.z.e eVarF2 = f2(i2, e2Var2, i3);
            final x5.z.e eVarE2 = e2(j);
            this.n.g(11, new z5.u.a() { // from class: androidx.media3.exoplayer.l0
                public final void invoke(Object obj) {
                    q0.G0(i2, eVarF2, eVarE2, (x5.z.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.n.g(1, new z5.u.a() { // from class: androidx.media3.exoplayer.m0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onMediaItemTransition(rVar, iIntValue);
                }
            });
        }
        if (e2Var2.f != e2Var.f) {
            this.n.g(10, new z5.u.a() { // from class: androidx.media3.exoplayer.n0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onPlayerErrorChanged(e2Var.f);
                }
            });
            if (e2Var.f != null) {
                this.n.g(10, new z5.u.a() { // from class: androidx.media3.exoplayer.o0
                    public final void invoke(Object obj) {
                        ((x5.z.d) obj).onPlayerError(e2Var.f);
                    }
                });
            }
        }
        androidx.media3.exoplayer.trackselection.y yVar = e2Var2.i;
        androidx.media3.exoplayer.trackselection.y yVar2 = e2Var.i;
        if (yVar != yVar2) {
            this.j.i(yVar2.e);
            this.n.g(2, new z5.u.a() { // from class: androidx.media3.exoplayer.p0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onTracksChanged(e2Var.i.d);
                }
            });
        }
        if (!zEquals2) {
            final x5.t tVar = this.X;
            this.n.g(14, new z5.u.a() { // from class: androidx.media3.exoplayer.o
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onMediaMetadataChanged(tVar);
                }
            });
        }
        if (z11) {
            this.n.g(3, new z5.u.a() { // from class: androidx.media3.exoplayer.p
                public final void invoke(Object obj) {
                    q0.X0(e2Var, (x5.z.d) obj);
                }
            });
        }
        if (z4 || z3) {
            this.n.g(-1, new z5.u.a() { // from class: androidx.media3.exoplayer.q
                public final void invoke(Object obj) {
                    e2 e2Var3 = e2Var;
                    ((x5.z.d) obj).onPlayerStateChanged(e2Var3.l, e2Var3.e);
                }
            });
        }
        if (z4) {
            this.n.g(4, new z5.u.a() { // from class: androidx.media3.exoplayer.r
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onPlaybackStateChanged(e2Var.e);
                }
            });
        }
        if (z3 || e2Var2.m != e2Var.m) {
            this.n.g(5, new z5.u.a() { // from class: androidx.media3.exoplayer.y
                public final void invoke(Object obj) {
                    e2 e2Var3 = e2Var;
                    ((x5.z.d) obj).onPlayWhenReadyChanged(e2Var3.l, e2Var3.m);
                }
            });
        }
        if (e2Var2.n != e2Var.n) {
            this.n.g(6, new z5.u.a() { // from class: androidx.media3.exoplayer.i0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onPlaybackSuppressionReasonChanged(e2Var.n);
                }
            });
        }
        if (e2Var2.n() != e2Var.n()) {
            this.n.g(7, new z5.u.a() { // from class: androidx.media3.exoplayer.j0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onIsPlayingChanged(e2Var.n());
                }
            });
        }
        if (!e2Var2.o.equals(e2Var.o)) {
            this.n.g(12, new z5.u.a() { // from class: androidx.media3.exoplayer.k0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onPlaybackParametersChanged(e2Var.o);
                }
            });
        }
        C2();
        this.n.e();
        if (e2Var2.p != e2Var.p) {
            Iterator<ExoPlayer.a> it = this.o.iterator();
            while (it.hasNext()) {
                it.next().p(e2Var.p);
            }
        }
    }

    private void F2(boolean z) {
        x5.a0 a0Var = this.v0;
        if (a0Var != null) {
            if (z && !this.w0) {
                a0Var.a(this.u0);
                this.w0 = true;
            } else {
                if (z || !this.w0) {
                    return;
                }
                a0Var.d(this.u0);
                this.w0 = false;
            }
        }
    }

    public static /* synthetic */ void G0(int i, x5.z.e eVar, x5.z.e eVar2, x5.z.d dVar) {
        dVar.onPositionDiscontinuity(i);
        dVar.onPositionDiscontinuity(eVar, eVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G2() {
        int iI0 = i0();
        boolean z = false;
        if (iI0 != 1) {
            if (iI0 == 2 || iI0 == 3) {
                boolean zI2 = i2();
                z5.y0 y0Var = this.B;
                if (r() && !zI2) {
                    z = true;
                }
                y0Var.g(z);
                this.C.g(r());
                return;
            }
            if (iI0 != 4) {
                throw new IllegalStateException();
            }
        }
        this.B.g(false);
        this.C.g(false);
    }

    private void H2() {
        this.e.c();
        if (Thread.currentThread() != U().getThread()) {
            String strG = z5.t0.G("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", new Object[]{Thread.currentThread().getName(), U().getThread().getName()});
            if (this.s0) {
                throw new IllegalStateException(strG);
            }
            z5.v.i("ExoPlayerImpl", strG, this.t0 ? null : new IllegalStateException());
            this.t0 = true;
        }
    }

    private static x5.g0 Q1(x5.g0 g0Var, com.google.common.collect.p0<Integer> p0Var) {
        x5.g0.c cVarA = g0Var.a();
        com.google.common.collect.b2 b2VarH = p0Var.h();
        while (b2VarH.hasNext()) {
            cVarA.W(((Integer) b2VarH.next()).intValue(), true);
        }
        return cVarA.J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public x5.t R1() {
        x5.d0 d0VarT = T();
        if (d0VarT.q()) {
            return this.D0;
        }
        return this.D0.a().M(d0VarT.n(j0(), ((x5.e) this).b).c.e).K();
    }

    private int T1(boolean z) {
        if (this.P) {
            return 4;
        }
        s2 s2Var = this.E;
        if (s2Var == null || s2Var.b()) {
            return (this.E0.n != 1 || z) ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x5.k U1(q2 q2Var) {
        return new x5.k.b(0).g(q2Var != null ? q2Var.l() : 0).f(q2Var != null ? q2Var.k() : 0).e();
    }

    private x5.d0 V1() {
        return new g2(this.q, this.T);
    }

    private List<z6.d0> W1(List<x5.r> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.s.g(list.get(i)));
        }
        return arrayList;
    }

    public static /* synthetic */ void X0(e2 e2Var, x5.z.d dVar) {
        dVar.onLoadingChanged(e2Var.g);
        dVar.onIsLoadingChanged(e2Var.g);
    }

    private f2 X1(f2.b bVar) {
        int iC2 = c2(this.E0);
        i1 i1Var = this.m;
        x5.d0 d0Var = this.E0.a;
        if (iC2 == -1) {
            iC2 = 0;
        }
        return new f2(i1Var, bVar, d0Var, iC2, this.w, i1Var.P());
    }

    private Pair<Boolean, Integer> Y1(e2 e2Var, e2 e2Var2, boolean z, int i, boolean z2, boolean z3) {
        x5.d0 d0Var = e2Var2.a;
        x5.d0 d0Var2 = e2Var.a;
        if (d0Var2.q() && d0Var.q()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (d0Var2.q() != d0Var.q()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (d0Var.n(d0Var.h(e2Var2.b.a, this.p).c, ((x5.e) this).b).a.equals(d0Var2.n(d0Var2.h(e2Var.b.a, this.p).c, ((x5.e) this).b).a)) {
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

    private long a2(e2 e2Var) {
        if (!e2Var.b.b()) {
            return z5.t0.F1(b2(e2Var));
        }
        e2Var.a.h(e2Var.b.a, this.p);
        return e2Var.c == -9223372036854775807L ? e2Var.a.n(c2(e2Var), ((x5.e) this).b).b() : this.p.n() + z5.t0.F1(e2Var.c);
    }

    private long b2(e2 e2Var) {
        if (e2Var.a.q()) {
            return z5.t0.U0(this.G0);
        }
        long jM = e2Var.p ? e2Var.m() : e2Var.s;
        return e2Var.b.b() ? jM : q2(e2Var.a, e2Var.b, jM);
    }

    private int c2(e2 e2Var) {
        return e2Var.a.q() ? this.F0 : e2Var.a.h(e2Var.b.a, this.p).c;
    }

    private x5.z.e e2(long j) {
        Object obj;
        x5.r rVar;
        Object obj2;
        int iJ0 = j0();
        int iW = w();
        if (this.E0.a.q()) {
            obj = null;
            rVar = null;
            obj2 = null;
        } else {
            e2 e2Var = this.E0;
            Object obj3 = e2Var.b.a;
            e2Var.a.h(obj3, this.p);
            iW = this.E0.a.b(obj3);
            obj2 = obj3;
            obj = this.E0.a.n(iJ0, ((x5.e) this).b).a;
            rVar = ((x5.e) this).b.c;
        }
        int i = iW;
        long jF1 = z5.t0.F1(j);
        long jF2 = this.E0.b.b() ? z5.t0.F1(g2(this.E0)) : jF1;
        z6.d0.b bVar = this.E0.b;
        return new x5.z.e(obj, iJ0, rVar, obj2, i, jF1, jF2, bVar.b, bVar.c);
    }

    private x5.z.e f2(int i, e2 e2Var, int i2) {
        int i3;
        int i4;
        Object obj;
        x5.r rVar;
        Object obj2;
        long jG2;
        long jG3;
        x5.d0.b bVar = new x5.d0.b();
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
            Object obj4 = e2Var.a.n(i5, ((x5.e) this).b).a;
            rVar = ((x5.e) this).b.c;
            obj2 = obj3;
            i4 = iB;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (e2Var.b.b()) {
                z6.d0.b bVar2 = e2Var.b;
                jG2 = bVar.b(bVar2.b, bVar2.c);
                jG3 = g2(e2Var);
            } else {
                jG2 = e2Var.b.e != -1 ? g2(this.E0) : bVar.e + bVar.d;
                jG3 = jG2;
            }
        } else if (e2Var.b.b()) {
            jG2 = e2Var.s;
            jG3 = g2(e2Var);
        } else {
            jG2 = bVar.e + e2Var.s;
            jG3 = jG2;
        }
        long jF1 = z5.t0.F1(jG2);
        long jF2 = z5.t0.F1(jG3);
        z6.d0.b bVar3 = e2Var.b;
        return new x5.z.e(obj, i3, rVar, obj2, i4, jF1, jF2, bVar3.b, bVar3.c);
    }

    private static long g2(e2 e2Var) {
        x5.d0.c cVar = new x5.d0.c();
        x5.d0.b bVar = new x5.d0.b();
        e2Var.a.h(e2Var.b.a, bVar);
        return e2Var.c == -9223372036854775807L ? e2Var.a.n(bVar.c, cVar).c() : bVar.o() + e2Var.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h2(i1.e eVar) {
        int i;
        long j;
        boolean z;
        long jQ2;
        int i2 = this.M - eVar.c;
        this.M = i2;
        boolean z2 = true;
        if (eVar.d) {
            this.N = eVar.e;
            this.O = true;
        }
        if (i2 == 0) {
            x5.d0 d0Var = eVar.b.a;
            int iJ0 = -1;
            if (!this.E0.a.q() && d0Var.q()) {
                this.F0 = -1;
                this.G0 = 0L;
            }
            if (!d0Var.q()) {
                List<x5.d0> listF = ((g2) d0Var).F();
                com.google.common.base.p.y(listF.size() == this.q.size());
                for (int i3 = 0; i3 < listF.size(); i3++) {
                    this.q.get(i3).c(listF.get(i3));
                }
            }
            long j2 = -9223372036854775807L;
            if (this.O) {
                boolean z3 = eVar.b.a.q() && this.E0.a.q();
                boolean zEquals = eVar.b.b.equals(this.E0.b);
                boolean z4 = eVar.b.d == this.E0.s;
                if (z3 || (zEquals && z4)) {
                    z2 = false;
                }
                if (z2) {
                    iJ0 = j0();
                    if (d0Var.q() || eVar.b.b.b()) {
                        jQ2 = eVar.b.d;
                    } else {
                        e2 e2Var = eVar.b;
                        jQ2 = q2(d0Var, e2Var.b, e2Var.d);
                    }
                    j2 = jQ2;
                }
                z = z2;
                long j3 = j2;
                i = iJ0;
                j = j3;
            } else {
                i = -1;
                j = -9223372036854775807L;
                z = false;
            }
            this.O = false;
            E2(eVar.b, 1, z, this.N, j, i, false);
        }
    }

    private static e2 j2(e2 e2Var, int i) {
        e2 e2VarH = e2Var.h(i);
        return (i == 1 || i == 4) ? e2VarH.b(false) : e2VarH;
    }

    private e2 k2(e2 e2Var, x5.d0 d0Var, Pair<Object, Long> pair) {
        com.google.common.base.p.d(d0Var.q() || pair != null);
        x5.d0 d0Var2 = e2Var.a;
        long jA2 = a2(e2Var);
        e2 e2VarJ = e2Var.j(d0Var);
        if (d0Var.q()) {
            z6.d0.b bVarL = e2.l();
            long jU0 = z5.t0.U0(this.G0);
            e2 e2VarC = e2VarJ.d(bVarL, jU0, jU0, jU0, 0L, z6.l1.d, this.c, com.google.common.collect.j0.w()).c(bVarL);
            e2VarC.q = e2VarC.s;
            return e2VarC;
        }
        Object obj = e2VarJ.b.a;
        boolean zEquals = obj.equals(((Pair) z5.t0.i(pair)).first);
        z6.d0.b bVar = !zEquals ? new z6.d0.b(pair.first) : e2VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jU1 = z5.t0.U0(jA2);
        if (!d0Var2.q()) {
            jU1 -= d0Var2.h(obj, this.p).o();
            if (zEquals && jU1 - jLongValue == 1 && jU1 == d0Var2.h(obj, this.p).d) {
                jU1--;
            }
        }
        if (!zEquals || jLongValue < jU1) {
            z6.d0.b bVar2 = bVar;
            com.google.common.base.p.y(!bVar2.b());
            e2 e2VarC2 = e2VarJ.d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? z6.l1.d : e2VarJ.h, !zEquals ? this.c : e2VarJ.i, !zEquals ? com.google.common.collect.j0.w() : e2VarJ.j).c(bVar2);
            e2VarC2.q = jLongValue;
            return e2VarC2;
        }
        if (jLongValue != jU1) {
            z6.d0.b bVar3 = bVar;
            com.google.common.base.p.y(!bVar3.b());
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
        z6.d0.b bVar4 = bVar;
        e2 e2VarC3 = e2VarJ.d(bVar4, e2VarJ.s, e2VarJ.s, e2VarJ.d, jB - e2VarJ.s, e2VarJ.h, e2VarJ.i, e2VarJ.j).c(bVar4);
        e2VarC3.q = jB;
        return e2VarC3;
    }

    private Pair<Object, Long> l2(x5.d0 d0Var, int i, long j) {
        if (d0Var.q()) {
            this.F0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.G0 = j;
            return null;
        }
        if (i == -1 || i >= d0Var.p()) {
            i = d0Var.a(this.L);
            j = d0Var.n(i, ((x5.e) this).b).b();
        }
        return d0Var.j(((x5.e) this).b, this.p, i, z5.t0.U0(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m2(final int i, final int i2) {
        if (i == this.j0.b() && i2 == this.j0.a()) {
            return;
        }
        this.j0 = new z5.h0(i, i2);
        this.n.j(24, new z5.u.a() { // from class: androidx.media3.exoplayer.t
            public final void invoke(Object obj) {
                ((x5.z.d) obj).onSurfaceSizeChanged(i, i2);
            }
        });
        s2(2, 14, new z5.h0(i, i2));
    }

    private void n2() {
        e2 e2Var = this.E0;
        D2(e2Var.l, e2Var.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o2(int i, final int i2) {
        H2();
        s2(1, 10, Integer.valueOf(i2));
        s2(2, 10, Integer.valueOf(i2));
        this.n.j(21, new z5.u.a() { // from class: androidx.media3.exoplayer.h0
            public final void invoke(Object obj) {
                ((x5.z.d) obj).onAudioSessionIdChanged(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p2(boolean z) {
        if (this.x0) {
            return;
        }
        if (!z) {
            n2();
        } else if (this.E0.n == 3) {
            n2();
        }
    }

    private long q2(x5.d0 d0Var, z6.d0.b bVar, long j) {
        d0Var.h(bVar.a, this.p);
        return j + this.p.o();
    }

    private void r2() {
        if (this.e0 != null) {
            X1(this.y).m(androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS).l(null).k();
            this.e0.g(this.x);
            this.e0 = null;
        }
        TextureView textureView = this.g0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.x) {
                z5.v.h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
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
    public void s2(int i, int i2, Object obj) {
        for (h2 h2Var : this.h) {
            if (i == -1 || h2Var.e() == i) {
                X1(h2Var).m(i2).l(obj).k();
            }
        }
        for (h2 h2Var2 : this.i) {
            if (h2Var2 != null && (i == -1 || h2Var2.e() == i)) {
                X1(h2Var2).m(i2).l(obj).k();
            }
        }
    }

    private void t2(int i, Object obj) {
        s2(-1, i, obj);
    }

    private List<d2.c> u2(List<z6.d0> list, int i) {
        this.q.clear();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            d2.c cVar = new d2.c(list.get(i2), this.r);
            arrayList.add(cVar);
            this.q.add(i2, new f(cVar.b, cVar.a));
        }
        this.T = this.T.f(arrayList.size(), i);
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.p */
    private void w2(List<z6.d0> list, int i, long j, boolean z) throws x5.p {
        long j2;
        int iA;
        int i2;
        int iC2 = c2(this.E0);
        long currentPosition = getCurrentPosition();
        this.M++;
        List<d2.c> listU2 = u2(list, i);
        x5.d0 d0VarV1 = V1();
        if (!d0VarV1.q() && i >= d0VarV1.p()) {
            throw new x5.p(d0VarV1, i, j);
        }
        if (z) {
            j2 = -9223372036854775807L;
            iA = d0VarV1.a(this.L);
        } else if (i == -1) {
            iA = iC2;
            j2 = currentPosition;
        } else {
            j2 = j;
            iA = i;
        }
        e2 e2VarK2 = k2(this.E0, d0VarV1, l2(d0VarV1, iA, j2));
        if (e2VarK2.e == 1) {
            i2 = 1;
        } else {
            i2 = 4;
            if (!d0VarV1.q()) {
                if (iA == -1) {
                    i2 = e2VarK2.e;
                } else if (iA < d0VarV1.p()) {
                    i2 = 2;
                }
            }
        }
        e2 e2VarJ2 = j2(e2VarK2, i2);
        this.m.n1(listU2, iA, z5.t0.U0(j2), this.T);
        E2(e2VarJ2, 0, (this.E0.b.a.equals(e2VarJ2.b.a) || this.E0.a.q()) ? false : true, 4, b2(e2VarJ2), -1, false);
    }

    private void x2(SurfaceHolder surfaceHolder) {
        this.f0 = false;
        this.d0 = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.d0.getSurface();
        if (surface == null || !surface.isValid()) {
            m2(0, 0);
        } else {
            Rect surfaceFrame = this.d0.getSurfaceFrame();
            m2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        z2(surface);
        this.c0 = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z2(Object obj) {
        Object obj2 = this.b0;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        boolean zI1 = this.m.I1(obj, z ? this.D : -9223372036854775807L);
        if (z) {
            Object obj3 = this.b0;
            Surface surface = this.c0;
            if (obj3 == surface) {
                surface.release();
                this.c0 = null;
            }
        }
        this.b0 = obj;
        if (zI1) {
            return;
        }
        B2(m.f(new f6.c0(3), 1003));
    }

    public long A() {
        H2();
        return this.B0;
    }

    public void A2(SurfaceHolder surfaceHolder) {
        H2();
        if (surfaceHolder == null) {
            f0();
            return;
        }
        r2();
        this.f0 = true;
        this.d0 = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            z2(null);
            m2(0, 0);
        } else {
            z2(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.p */
    @Override // androidx.media3.exoplayer.ExoPlayer
    public void C(z6.d0 d0Var, boolean z) throws x5.p {
        H2();
        v2(Collections.singletonList(d0Var), z);
    }

    public int D() {
        H2();
        return this.K;
    }

    public long E() {
        H2();
        if (this.E0.a.q()) {
            return this.G0;
        }
        e2 e2Var = this.E0;
        if (e2Var.k.d != e2Var.b.d) {
            return e2Var.a.n(j0(), ((x5.e) this).b).d();
        }
        long j = e2Var.q;
        if (this.E0.k.b()) {
            e2 e2Var2 = this.E0;
            x5.d0.b bVarH = e2Var2.a.h(e2Var2.k.a, this.p);
            long jF = bVarH.f(this.E0.k.b);
            j = jF == Long.MIN_VALUE ? bVarH.d : jF;
        }
        e2 e2Var3 = this.E0;
        return z5.t0.F1(q2(e2Var3.a, e2Var3.k, j));
    }

    public void J(x5.z.d dVar) {
        H2();
        this.n.i((x5.z.d) com.google.common.base.p.s(dVar));
    }

    public void M(boolean z) {
        H2();
        D2(z, 1);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.common.a N() {
        H2();
        return this.Z;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void O(g6.b bVar) {
        H2();
        this.t.p((g6.b) com.google.common.base.p.s(bVar));
    }

    public void O1(g6.b bVar) {
        this.t.s((g6.b) com.google.common.base.p.s(bVar));
    }

    public y5.c P() {
        H2();
        return this.q0;
    }

    public void P1(ExoPlayer.a aVar) {
        this.o.add(aVar);
    }

    public int S() {
        H2();
        return this.E0.n;
    }

    public void S1(SurfaceHolder surfaceHolder) {
        H2();
        if (surfaceHolder == null || surfaceHolder != this.d0) {
            return;
        }
        f0();
    }

    public x5.d0 T() {
        H2();
        return this.E0.a;
    }

    public Looper U() {
        return this.u;
    }

    public void W(TextureView textureView) {
        H2();
        if (textureView == null) {
            f0();
            return;
        }
        r2();
        this.g0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            z5.v.h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            z2(null);
            m2(0, 0);
        } else {
            y2(surfaceTexture);
            m2(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int X(int i) {
        H2();
        return this.h[i].e();
    }

    public x5.z.b Z() {
        H2();
        return this.W;
    }

    public z5.i Z1() {
        return this.w;
    }

    public x5.m0 a0() {
        H2();
        return this.z0;
    }

    public void b(x5.y yVar) {
        H2();
        if (yVar == null) {
            yVar = x5.y.d;
        }
        if (this.E0.o.equals(yVar)) {
            return;
        }
        e2 e2VarG = this.E0.g(yVar);
        this.M++;
        this.m.s1(yVar);
        E2(e2VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public float b0() {
        H2();
        return this.n0;
    }

    public x5.y c() {
        H2();
        return this.E0.o;
    }

    public void d(float f2) {
        H2();
        final float fN = z5.t0.n(f2, 0.0f, 1.0f);
        float f3 = this.n0;
        if (f3 == fN) {
            return;
        }
        if (fN != 0.0f) {
            f3 = fN;
        }
        this.o0 = f3;
        this.n0 = fN;
        this.m.K1(fN);
        this.n.j(22, new z5.u.a() { // from class: androidx.media3.exoplayer.s
            public final void invoke(Object obj) {
                ((x5.z.d) obj).onVolumeChanged(fN);
            }
        });
    }

    public void d0(final x5.g0 g0Var) {
        x5.g0 g0VarQ1;
        H2();
        if (this.j.h()) {
            x5.g0 g0VarQ = q();
            if (this.P) {
                this.Q = g0Var.I;
                g0VarQ1 = Q1(g0Var, this.R.a);
            } else {
                g0VarQ1 = g0Var;
            }
            if (!g0VarQ1.equals(this.j.c())) {
                this.j.m(g0VarQ1);
            }
            if (g0VarQ.equals(g0Var)) {
                return;
            }
            this.n.j(19, new z5.u.a() { // from class: androidx.media3.exoplayer.d0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onTrackSelectionParametersChanged(g0Var);
                }
            });
        }
    }

    public Looper d2() {
        return this.m.P();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void e(c7.t tVar) {
        H2();
        this.r0 = tVar;
        X1(this.y).m(7).l(tVar).k();
    }

    public void e0(x5.z.d dVar) {
        this.n.c((x5.z.d) com.google.common.base.p.s(dVar));
    }

    public void f() {
        H2();
        e2 e2Var = this.E0;
        if (e2Var.e != 1) {
            return;
        }
        e2 e2VarF = e2Var.f(null);
        e2 e2VarJ2 = j2(e2VarF, e2VarF.a.q() ? 4 : 2);
        this.M++;
        this.m.H0();
        E2(e2VarJ2, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public void f0() {
        H2();
        r2();
        z2(null);
        m2(0, 0);
    }

    public void g(Surface surface) {
        H2();
        r2();
        z2(surface);
        int i = surface == null ? 0 : -1;
        m2(i, i);
    }

    public long g0() {
        H2();
        return a2(this.E0);
    }

    public long getBufferedPosition() {
        H2();
        if (!h()) {
            return E();
        }
        e2 e2Var = this.E0;
        return e2Var.k.equals(e2Var.b) ? z5.t0.F1(this.E0.q) : getDuration();
    }

    public long getCurrentPosition() {
        H2();
        return z5.t0.F1(b2(this.E0));
    }

    public long getDuration() {
        H2();
        if (!h()) {
            return v();
        }
        e2 e2Var = this.E0;
        z6.d0.b bVar = e2Var.b;
        e2Var.a.h(bVar.a, this.p);
        return z5.t0.F1(this.p.b(bVar.b, bVar.c));
    }

    public boolean h() {
        H2();
        return this.E0.b.b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.common.a h0() {
        H2();
        return this.a0;
    }

    public long i() {
        H2();
        return z5.t0.F1(this.E0.r);
    }

    public int i0() {
        H2();
        return this.E0.e;
    }

    public boolean i2() {
        H2();
        return this.E0.p;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isScrubbingModeEnabled() {
        H2();
        return this.P;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public androidx.media3.exoplayer.trackselection.x j() {
        H2();
        return this.j;
    }

    public int j0() {
        H2();
        int iC2 = c2(this.E0);
        if (iC2 == -1) {
            return 0;
        }
        return iC2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.p */
    public void k(List<x5.r> list, boolean z) throws x5.p {
        H2();
        v2(W1(list), z);
    }

    public void k0(final int i) {
        H2();
        if (this.K != i) {
            this.K = i;
            this.m.v1(i);
            this.n.g(8, new z5.u.a() { // from class: androidx.media3.exoplayer.v
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onRepeatModeChanged(i);
                }
            });
            C2();
            this.n.e();
        }
    }

    public void l(SurfaceView surfaceView) {
        H2();
        if (surfaceView instanceof c7.s) {
            r2();
            z2(surfaceView);
            x2(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                A2(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            r2();
            this.e0 = (SphericalGLSurfaceView) surfaceView;
            X1(this.y).m(androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS).l(this.e0).k();
            this.e0.d(this.x);
            z2(this.e0.getVideoSurface());
            x2(surfaceView.getHolder());
        }
    }

    public void l0(SurfaceView surfaceView) {
        H2();
        S1(surfaceView == null ? null : surfaceView.getHolder());
    }

    public x5.h0 m() {
        H2();
        return this.E0.i.d;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void m0(f6.l0 l0Var) {
        H2();
        if (l0Var == null) {
            l0Var = f6.l0.g;
        }
        if (this.S.equals(l0Var)) {
            return;
        }
        this.S = l0Var;
        this.m.B1(l0Var);
    }

    public boolean n0() {
        H2();
        return this.L;
    }

    public int o() {
        H2();
        if (h()) {
            return this.E0.b.b;
        }
        return -1;
    }

    public x5.t p0() {
        H2();
        return this.X;
    }

    public x5.g0 q() {
        H2();
        x5.g0 g0VarC = this.j.c();
        return this.P ? g0VarC.a().P(this.Q).J() : g0VarC;
    }

    public long q0() {
        H2();
        return this.A0;
    }

    public boolean r() {
        H2();
        return this.E0.l;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void release() {
        z5.v.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.9.2] [" + z5.t0.e + "] [" + x5.s.b() + "]");
        H2();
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
        if (!this.m.J0()) {
            this.n.j(10, new z5.u.a() { // from class: androidx.media3.exoplayer.u
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onPlayerError(m.f(new f6.c0(1), 1003));
                }
            });
        }
        this.n.h();
        this.k.e((Object) null);
        this.v.a(this.t);
        e2 e2Var = this.E0;
        if (e2Var.p) {
            this.E0 = e2Var.a();
        }
        e2 e2VarJ2 = j2(this.E0, 1);
        this.E0 = e2VarJ2;
        e2 e2VarC = e2VarJ2.c(e2VarJ2.b);
        this.E0 = e2VarC;
        e2VarC.q = e2VarC.s;
        this.E0.r = 0L;
        this.t.release();
        r2();
        Surface surface = this.c0;
        if (surface != null) {
            surface.release();
            this.c0 = null;
        }
        if (this.w0) {
            ((x5.a0) com.google.common.base.p.s(this.v0)).d(this.u0);
            this.w0 = false;
        }
        this.q0 = y5.c.d;
        this.x0 = true;
    }

    public void s(final boolean z) {
        H2();
        if (this.L != z) {
            this.L = z;
            this.m.D1(z);
            this.n.g(9, new z5.u.a() { // from class: androidx.media3.exoplayer.g0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onShuffleModeEnabledChanged(z);
                }
            });
            C2();
            this.n.e();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        H2();
        s2(4, 15, imageOutput);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setScrubbingModeEnabled(boolean z) {
        x5.g0 g0VarJ;
        H2();
        if (z == this.P) {
            return;
        }
        this.P = z;
        if (!this.R.a.isEmpty() && this.j.h()) {
            x5.g0 g0VarC = this.j.c();
            if (z) {
                this.Q = g0VarC.I;
                g0VarJ = Q1(g0VarC, this.R.a);
            } else {
                g0VarJ = g0VarC.a().P(this.Q).J();
                this.Q = null;
            }
            if (!g0VarJ.equals(g0VarC)) {
                this.j.m(g0VarJ);
            }
        }
        this.m.x1(z);
        n2();
    }

    public void stop() {
        H2();
        B2(null);
        this.q0 = new y5.c(com.google.common.collect.j0.w(), this.E0.s);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void t(c7.t tVar) {
        H2();
        if (this.r0 != tVar) {
            return;
        }
        X1(this.y).m(7).l(null).k();
    }

    public long u() {
        H2();
        return this.C0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.p */
    public void v2(List<z6.d0> list, boolean z) throws x5.p {
        H2();
        w2(list, -1, -9223372036854775807L, z);
    }

    public int w() {
        H2();
        if (!this.E0.a.q()) {
            e2 e2Var = this.E0;
            return e2Var.a.b(e2Var.b.a);
        }
        int i = this.F0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    protected void w0(int i, long j, int i2, boolean z) {
        H2();
        if (i == -1) {
            return;
        }
        com.google.common.base.p.d(i >= 0);
        x5.d0 d0Var = this.E0.a;
        if (d0Var.q() || i < d0Var.p()) {
            this.t.t();
            this.M++;
            if (h()) {
                z5.v.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                i1.e eVar = new i1.e(this.E0);
                eVar.b(1);
                this.l.a(eVar);
                return;
            }
            e2 e2VarJ2 = this.E0;
            int i3 = e2VarJ2.e;
            if (i3 == 3 || (i3 == 4 && !d0Var.q())) {
                e2VarJ2 = j2(this.E0, 2);
            }
            int iJ0 = j0();
            e2 e2VarK2 = k2(e2VarJ2, d0Var, l2(d0Var, i, j));
            this.m.Z0(d0Var, i, z5.t0.U0(j));
            E2(e2VarK2, 0, true, 1, b2(e2VarK2), iJ0, z);
        }
    }

    public void x(TextureView textureView) {
        H2();
        if (textureView == null || textureView != this.g0) {
            return;
        }
        f0();
    }

    public void y(final x5.c cVar, boolean z) {
        H2();
        if (this.x0) {
            return;
        }
        if (!Objects.equals(this.m0, cVar)) {
            this.m0 = cVar;
            s2(1, 3, cVar);
            q2 q2Var = this.A;
            if (q2Var != null) {
                q2Var.o(cVar.b());
            }
            this.n.g(20, new z5.u.a() { // from class: androidx.media3.exoplayer.c0
                public final void invoke(Object obj) {
                    ((x5.z.d) obj).onAudioAttributesChanged(cVar);
                }
            });
        }
        this.m.i1(this.m0, z);
        this.n.e();
    }

    public int z() {
        H2();
        if (h()) {
            return this.E0.b.c;
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: a */
    public m mo5a() {
        H2();
        return this.E0.f;
    }
}
