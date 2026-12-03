package androidx.media3.exoplayer;

import K0.A;
import K0.AbstractC0399f;
import K0.C0396c;
import K0.C0405l;
import N0.C0574a;
import N0.C0579f;
import N0.InterfaceC0576c;
import S0.InterfaceC0590a;
import S0.InterfaceC0592b;
import S0.s1;
import S0.u1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ExoPlayerImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class E extends AbstractC0399f implements ExoPlayer {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C0869a f9979A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C0871c f9980B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final r0 f9981C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final t0 f9982D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final u0 f9983E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f9984F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private AudioManager f9985G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f9986H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f9987I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f9988J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f9989K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f9990L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f9991M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private R0.r f9992N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private Y0.r f9993O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private ExoPlayer.c f9994P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f9995Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private K0.A.b f9996R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private K0.w f9997S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private K0.w f9998T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private K0.r f9999U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private K0.r f10000V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private AudioTrack f10001W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Object f10002X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private Surface f10003Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private SurfaceHolder f10004Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private p018d1.l f10005a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p002a1.D f10006b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f10007b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final K0.A.b f10008c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private TextureView f10009c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0579f f10010d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f10011d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f10012e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f10013e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K0.A f10014f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private N0.x f10015f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p0[] f10016g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private R0.b f10017g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p002a1.C f10018h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private R0.b f10019h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final N0.i f10020i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f10021i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Q.f f10022j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private C0396c f10023j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Q f10024k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f10025k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final N0.l<K0.A.d> f10026l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f10027l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CopyOnWriteArraySet<ExoPlayer.a> f10028m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private M0.b f10029m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final K0.E.b f10030n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f10031n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<f> f10032o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f10033o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f10034p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f10035p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.r.a f10036q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private PriorityTaskManager f10037q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC0590a f10038r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f10039r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Looper f10040s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f10041s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p008b1.d f10042t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private C0405l f10043t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f10044u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private K0.L f10045u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f10046v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private K0.w f10047v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f10048w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private m0 f10049w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final InterfaceC0576c f10050x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f10051x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final d f10052y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f10053y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f10054z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private long f10055z0;

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class b {
        public static boolean a(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!N0.G.H0(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i5 = N0.G.f3052a;
                if (i5 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i5 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i5 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i5 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        public static void b(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class c {
        public static u1 a(Context context, E e5, boolean z4, String str) {
            s1 s1VarU0 = s1.u0(context);
            if (s1VarU0 == null) {
                N0.m.h("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new u1(LogSessionId.LOG_SESSION_ID_NONE, str);
            }
            if (z4) {
                e5.w1(s1VarU0);
            }
            return new u1(s1VarU0.B0(), str);
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class e implements p013c1.h, p018d1.a, n0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p013c1.h f10057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p018d1.a f10058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p013c1.h f10059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p018d1.a f10060d;

        private e() {
        }

        @Override // p013c1.h
        public void b(long j5, long j6, K0.r rVar, MediaFormat mediaFormat) {
            p013c1.h hVar = this.f10059c;
            if (hVar != null) {
                hVar.b(j5, j6, rVar, mediaFormat);
            }
            p013c1.h hVar2 = this.f10057a;
            if (hVar2 != null) {
                hVar2.b(j5, j6, rVar, mediaFormat);
            }
        }

        @Override // p018d1.a
        public void k(long j5, float[] fArr) {
            p018d1.a aVar = this.f10060d;
            if (aVar != null) {
                aVar.k(j5, fArr);
            }
            p018d1.a aVar2 = this.f10058b;
            if (aVar2 != null) {
                aVar2.k(j5, fArr);
            }
        }

        @Override // p018d1.a
        public void n() {
            p018d1.a aVar = this.f10060d;
            if (aVar != null) {
                aVar.n();
            }
            p018d1.a aVar2 = this.f10058b;
            if (aVar2 != null) {
                aVar2.n();
            }
        }

        @Override // androidx.media3.exoplayer.n0.b
        public void y(int i5, Object obj) {
            if (i5 == 7) {
                this.f10057a = (p013c1.h) obj;
                return;
            }
            if (i5 == 8) {
                this.f10058b = (p018d1.a) obj;
                return;
            }
            if (i5 != 10000) {
                return;
            }
            p018d1.l lVar = (p018d1.l) obj;
            if (lVar == null) {
                this.f10059c = null;
                this.f10060d = null;
            } else {
                this.f10059c = lVar.getVideoFrameMetadataListener();
                this.f10060d = lVar.getCameraMotionListener();
            }
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private static final class f implements Y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.source.r f10062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private K0.E f10063c;

        public f(Object obj, androidx.media3.exoplayer.source.p pVar) {
            this.f10061a = obj;
            this.f10062b = pVar;
            this.f10063c = pVar.U();
        }

        @Override // androidx.media3.exoplayer.Y
        public Object a() {
            return this.f10061a;
        }

        @Override // androidx.media3.exoplayer.Y
        public K0.E b() {
            return this.f10063c;
        }

        public void c(K0.E e5) {
            this.f10063c = e5;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    private final class g extends AudioDeviceCallback {
        private g() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (E.this.Q1() && E.this.f10049w0.f10791n == 3) {
                E e5 = E.this;
                e5.m2(e5.f10049w0.f10789l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (E.this.Q1()) {
                return;
            }
            E e5 = E.this;
            e5.m2(e5.f10049w0.f10789l, 1, 3);
        }
    }

    static {
        K0.v.a("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public E(ExoPlayer.b bVar, K0.A a5) {
        boolean z4;
        C0579f c0579f = new C0579f();
        this.f10010d = c0579f;
        try {
            N0.m.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0] [" + N0.G.f3056e + "]");
            Context applicationContext = bVar.f10087a.getApplicationContext();
            this.f10012e = applicationContext;
            InterfaceC0590a interfaceC0590a = (InterfaceC0590a) bVar.f10095i.apply(bVar.f10088b);
            this.f10038r = interfaceC0590a;
            this.f10035p0 = bVar.f10097k;
            this.f10037q0 = bVar.f10098l;
            this.f10023j0 = bVar.f10099m;
            this.f10011d0 = bVar.f10105s;
            this.f10013e0 = bVar.f10106t;
            this.f10027l0 = bVar.f10103q;
            this.f9984F = bVar.f10079B;
            d dVar = new d();
            this.f10052y = dVar;
            e eVar = new e();
            this.f10054z = eVar;
            Handler handler = new Handler(bVar.f10096j);
            p0[] p0VarArrA = ((R0.q) bVar.f10090d.get()).a(handler, dVar, dVar, dVar, dVar);
            this.f10016g = p0VarArrA;
            C0574a.g(p0VarArrA.length > 0);
            p002a1.C c5 = (p002a1.C) bVar.f10092f.get();
            this.f10018h = c5;
            this.f10036q = (androidx.media3.exoplayer.source.r.a) bVar.f10091e.get();
            p008b1.d dVar2 = (p008b1.d) bVar.f10094h.get();
            this.f10042t = dVar2;
            this.f10034p = bVar.f10107u;
            this.f9992N = bVar.f10108v;
            this.f10044u = bVar.f10109w;
            this.f10046v = bVar.f10110x;
            this.f10048w = bVar.f10111y;
            this.f9995Q = bVar.f10080C;
            Looper looper = bVar.f10096j;
            this.f10040s = looper;
            InterfaceC0576c interfaceC0576c = bVar.f10088b;
            this.f10050x = interfaceC0576c;
            K0.A a6 = a5 == null ? this : a5;
            this.f10014f = a6;
            boolean z5 = bVar.f10084G;
            this.f9986H = z5;
            this.f10026l = new N0.l<>(looper, interfaceC0576c, new N0.l.b() { // from class: androidx.media3.exoplayer.p
                @Override // N0.l.b
                public final void a(Object obj, K0.q qVar) {
                    ((K0.A.d) obj).l0(this.f10984a.f10014f, new K0.A.c(qVar));
                }
            });
            this.f10028m = new CopyOnWriteArraySet<>();
            this.f10032o = new ArrayList();
            this.f9993O = new Y0.r.a(0);
            this.f9994P = ExoPlayer.c.f10113b;
            p002a1.D d5 = new p002a1.D(new R0.p[p0VarArrA.length], new p002a1.x[p0VarArrA.length], K0.I.f1719b, null);
            this.f10006b = d5;
            this.f10030n = new K0.E.b();
            K0.A.b bVarE = new K0.A.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).d(29, c5.h()).d(23, bVar.f10104r).d(25, bVar.f10104r).d(33, bVar.f10104r).d(26, bVar.f10104r).d(34, bVar.f10104r).e();
            this.f10008c = bVarE;
            this.f9996R = new K0.A.b.a().b(bVarE).a(4).a(10).e();
            this.f10020i = interfaceC0576c.e(looper, null);
            Q.f fVar = new Q.f() { // from class: androidx.media3.exoplayer.q
                @Override // androidx.media3.exoplayer.Q.f
                public final void a(Q.e eVar2) {
                    E e5 = this.f10985a;
                    e5.f10020i.h(new Runnable() { // from class: androidx.media3.exoplayer.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            e5.P1(eVar2);
                        }
                    });
                }
            };
            this.f10022j = fVar;
            this.f10049w0 = m0.k(d5);
            interfaceC0590a.O(a6, looper);
            int i5 = N0.G.f3052a;
            Q q5 = new Q(p0VarArrA, c5, d5, (S) bVar.f10093g.get(), dVar2, this.f9987I, this.f9988J, interfaceC0590a, this.f9992N, bVar.f10112z, bVar.f10078A, this.f9995Q, bVar.f10086I, looper, interfaceC0576c, fVar, i5 < 31 ? new u1(bVar.f10085H) : c.a(applicationContext, this, bVar.f10081D, bVar.f10085H), bVar.f10082E, this.f9994P);
            this.f10024k = q5;
            this.f10025k0 = 1.0f;
            this.f9987I = 0;
            K0.w wVar = K0.w.f2113H;
            this.f9997S = wVar;
            this.f9998T = wVar;
            this.f10047v0 = wVar;
            this.f10051x0 = -1;
            if (i5 < 21) {
                z4 = false;
                this.f10021i0 = R1(0);
            } else {
                z4 = false;
                this.f10021i0 = N0.G.I(applicationContext);
            }
            this.f10029m0 = M0.b.f2823c;
            this.f10031n0 = true;
            a0(interfaceC0590a);
            dVar2.a(new Handler(looper), interfaceC0590a);
            x1(dVar);
            long j5 = bVar.f10089c;
            if (j5 > 0) {
                q5.z(j5);
            }
            C0869a c0869a = new C0869a(bVar.f10087a, handler, dVar);
            this.f9979A = c0869a;
            c0869a.b(bVar.f10102p);
            C0871c c0871c = new C0871c(bVar.f10087a, handler, dVar);
            this.f9980B = c0871c;
            c0871c.m(bVar.f10100n ? this.f10023j0 : null);
            if (z5 && i5 >= 23) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f9985G = audioManager;
                b.b(audioManager, new g(), new Handler(looper));
            }
            if (bVar.f10104r) {
                r0 r0Var = new r0(bVar.f10087a, handler, dVar);
                this.f9981C = r0Var;
                r0Var.h(N0.G.j0(this.f10023j0.f1784c));
            } else {
                this.f9981C = null;
            }
            t0 t0Var = new t0(bVar.f10087a);
            this.f9982D = t0Var;
            t0Var.a(bVar.f10101o != 0 ? true : z4);
            u0 u0Var = new u0(bVar.f10087a);
            this.f9983E = u0Var;
            u0Var.a(bVar.f10101o == 2 ? true : z4);
            this.f10043t0 = D1(this.f9981C);
            this.f10045u0 = K0.L.f1731e;
            this.f10015f0 = N0.x.f3130c;
            c5.l(this.f10023j0);
            Z1(1, 10, Integer.valueOf(this.f10021i0));
            Z1(2, 10, Integer.valueOf(this.f10021i0));
            Z1(1, 3, this.f10023j0);
            Z1(2, 4, Integer.valueOf(this.f10011d0));
            Z1(2, 5, Integer.valueOf(this.f10013e0));
            Z1(1, 9, Boolean.valueOf(this.f10027l0));
            Z1(2, 7, eVar);
            Z1(6, 8, eVar);
            a2(16, Integer.valueOf(this.f10035p0));
            c0579f.e();
        } catch (Throwable th) {
            this.f10010d.e();
            throw th;
        }
    }

    private int C1(boolean z4, int i5) {
        if (i5 == 0) {
            return 1;
        }
        if (!this.f9986H) {
            return 0;
        }
        if (!z4 || Q1()) {
            return (z4 || this.f10049w0.f10791n != 3) ? 0 : 3;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static C0405l D1(r0 r0Var) {
        return new C0405l.b(0).g(r0Var != null ? r0Var.d() : 0).f(r0Var != null ? r0Var.c() : 0).e();
    }

    private K0.E E1() {
        return new o0(this.f10032o, this.f9993O);
    }

    public static /* synthetic */ void F(m0 m0Var, K0.A.d dVar) {
        dVar.R(m0Var.f10784g);
        dVar.d0(m0Var.f10784g);
    }

    private List<androidx.media3.exoplayer.source.r> F1(List<K0.u> list) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            arrayList.add(this.f10036q.d(list.get(i5)));
        }
        return arrayList;
    }

    private n0 G1(n0.b bVar) {
        int iK1 = K1(this.f10049w0);
        Q q5 = this.f10024k;
        K0.E e5 = this.f10049w0.f10778a;
        if (iK1 == -1) {
            iK1 = 0;
        }
        return new n0(q5, bVar, e5, iK1, this.f10050x, q5.G());
    }

    private Pair<Boolean, Integer> H1(m0 m0Var, m0 m0Var2, boolean z4, int i5, boolean z5, boolean z6) {
        K0.E e5 = m0Var2.f10778a;
        K0.E e6 = m0Var.f10778a;
        if (e6.q() && e5.q()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i6 = 3;
        if (e6.q() != e5.q()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (e5.n(e5.h(m0Var2.f10779b.f11312a, this.f10030n).f1572c, this.f1796a).f1593a.equals(e6.n(e6.h(m0Var.f10779b.f11312a, this.f10030n).f1572c, this.f1796a).f1593a)) {
            if (z4 && i5 == 0 && m0Var2.f10779b.f11315d < m0Var.f10779b.f11315d) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            return (z4 && i5 == 1 && z6) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z4 && i5 == 0) {
            i6 = 1;
        } else if (z4 && i5 == 1) {
            i6 = 2;
        } else if (!z5) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i6));
    }

    private long I1(m0 m0Var) {
        if (!m0Var.f10779b.b()) {
            return N0.G.h1(J1(m0Var));
        }
        m0Var.f10778a.h(m0Var.f10779b.f11312a, this.f10030n);
        return m0Var.f10780c == -9223372036854775807L ? m0Var.f10778a.n(K1(m0Var), this.f1796a).b() : this.f10030n.m() + N0.G.h1(m0Var.f10780c);
    }

    private long J1(m0 m0Var) {
        if (m0Var.f10778a.q()) {
            return N0.G.L0(this.f10055z0);
        }
        long jM = m0Var.f10793p ? m0Var.m() : m0Var.f10796s;
        return m0Var.f10779b.b() ? jM : W1(m0Var.f10778a, m0Var.f10779b, jM);
    }

    private int K1(m0 m0Var) {
        return m0Var.f10778a.q() ? this.f10051x0 : m0Var.f10778a.h(m0Var.f10779b.f11312a, this.f10030n).f1572c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int L1(int i5) {
        return i5 == -1 ? 2 : 1;
    }

    private K0.A.e M1(long j5) {
        Object obj;
        int iB;
        K0.u uVar;
        Object obj2;
        int iK0 = K0();
        if (this.f10049w0.f10778a.q()) {
            obj = null;
            iB = -1;
            uVar = null;
            obj2 = null;
        } else {
            m0 m0Var = this.f10049w0;
            Object obj3 = m0Var.f10779b.f11312a;
            m0Var.f10778a.h(obj3, this.f10030n);
            iB = this.f10049w0.f10778a.b(obj3);
            obj2 = obj3;
            obj = this.f10049w0.f10778a.n(iK0, this.f1796a).f1593a;
            uVar = this.f1796a.f1595c;
        }
        int i5 = iB;
        long jH1 = N0.G.h1(j5);
        long jH2 = this.f10049w0.f10779b.b() ? N0.G.h1(O1(this.f10049w0)) : jH1;
        androidx.media3.exoplayer.source.r.b bVar = this.f10049w0.f10779b;
        return new K0.A.e(obj, iK0, uVar, obj2, i5, jH1, jH2, bVar.f11313b, bVar.f11314c);
    }

    private K0.A.e N1(int i5, m0 m0Var, int i6) {
        int i7;
        Object obj;
        K0.u uVar;
        Object obj2;
        int i8;
        long jO1;
        long jO2;
        K0.E.b bVar = new K0.E.b();
        if (m0Var.f10778a.q()) {
            i7 = i6;
            obj = null;
            uVar = null;
            obj2 = null;
            i8 = -1;
        } else {
            Object obj3 = m0Var.f10779b.f11312a;
            m0Var.f10778a.h(obj3, bVar);
            int i9 = bVar.f1572c;
            int iB = m0Var.f10778a.b(obj3);
            Object obj4 = m0Var.f10778a.n(i9, this.f1796a).f1593a;
            uVar = this.f1796a.f1595c;
            obj2 = obj3;
            i8 = iB;
            obj = obj4;
            i7 = i9;
        }
        if (i5 == 0) {
            if (m0Var.f10779b.b()) {
                androidx.media3.exoplayer.source.r.b bVar2 = m0Var.f10779b;
                jO1 = bVar.b(bVar2.f11313b, bVar2.f11314c);
                jO2 = O1(m0Var);
            } else {
                jO1 = m0Var.f10779b.f11316e != -1 ? O1(this.f10049w0) : bVar.f1574e + bVar.f1573d;
                jO2 = jO1;
            }
        } else if (m0Var.f10779b.b()) {
            jO1 = m0Var.f10796s;
            jO2 = O1(m0Var);
        } else {
            jO1 = bVar.f1574e + m0Var.f10796s;
            jO2 = jO1;
        }
        long jH1 = N0.G.h1(jO1);
        long jH2 = N0.G.h1(jO2);
        androidx.media3.exoplayer.source.r.b bVar3 = m0Var.f10779b;
        return new K0.A.e(obj, i7, uVar, obj2, i8, jH1, jH2, bVar3.f11313b, bVar3.f11314c);
    }

    private static long O1(m0 m0Var) {
        K0.E.c cVar = new K0.E.c();
        K0.E.b bVar = new K0.E.b();
        m0Var.f10778a.h(m0Var.f10779b.f11312a, bVar);
        return m0Var.f10780c == -9223372036854775807L ? m0Var.f10778a.n(bVar.f1572c, cVar).c() : bVar.n() + m0Var.f10780c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1(Q.e eVar) {
        boolean z4;
        long jW1;
        int i5 = this.f9989K - eVar.f10194c;
        this.f9989K = i5;
        boolean z5 = true;
        if (eVar.f10195d) {
            this.f9990L = eVar.f10196e;
            this.f9991M = true;
        }
        if (i5 == 0) {
            K0.E e5 = eVar.f10193b.f10778a;
            if (!this.f10049w0.f10778a.q() && e5.q()) {
                this.f10051x0 = -1;
                this.f10055z0 = 0L;
                this.f10053y0 = 0;
            }
            if (!e5.q()) {
                List<K0.E> listF = ((o0) e5).F();
                C0574a.g(listF.size() == this.f10032o.size());
                for (int i6 = 0; i6 < listF.size(); i6++) {
                    this.f10032o.get(i6).c(listF.get(i6));
                }
            }
            long j5 = -9223372036854775807L;
            if (this.f9991M) {
                if (eVar.f10193b.f10779b.equals(this.f10049w0.f10779b) && eVar.f10193b.f10781d == this.f10049w0.f10796s) {
                    z5 = false;
                }
                if (z5) {
                    if (e5.q() || eVar.f10193b.f10779b.b()) {
                        jW1 = eVar.f10193b.f10781d;
                    } else {
                        m0 m0Var = eVar.f10193b;
                        jW1 = W1(e5, m0Var.f10779b, m0Var.f10781d);
                    }
                    j5 = jW1;
                }
                z4 = z5;
            } else {
                z4 = false;
            }
            this.f9991M = false;
            l2(eVar.f10193b, 1, z4, this.f9990L, j5, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q1() {
        AudioManager audioManager = this.f9985G;
        if (audioManager == null || N0.G.f3052a < 23) {
            return true;
        }
        return b.a(this.f10012e, audioManager.getDevices(2));
    }

    private int R1(int i5) {
        AudioTrack audioTrack = this.f10001W;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i5) {
            this.f10001W.release();
            this.f10001W = null;
        }
        if (this.f10001W == null) {
            this.f10001W = new AudioTrack(3, 4000, 4, 2, 2, 0, i5);
        }
        return this.f10001W.getAudioSessionId();
    }

    private m0 T1(m0 m0Var, K0.E e5, Pair<Object, Long> pair) {
        C0574a.a(e5.q() || pair != null);
        K0.E e6 = m0Var.f10778a;
        long jI1 = I1(m0Var);
        m0 m0VarJ = m0Var.j(e5);
        if (e5.q()) {
            androidx.media3.exoplayer.source.r.b bVarL = m0.l();
            long jL0 = N0.G.L0(this.f10055z0);
            m0 m0VarC = m0VarJ.d(bVarL, jL0, jL0, jL0, 0L, Y0.v.f5324d, this.f10006b, v5.t.z()).c(bVarL);
            m0VarC.f10794q = m0VarC.f10796s;
            return m0VarC;
        }
        Object obj = m0VarJ.f10779b.f11312a;
        boolean zEquals = obj.equals(((Pair) N0.G.h(pair)).first);
        androidx.media3.exoplayer.source.r.b bVar = !zEquals ? new androidx.media3.exoplayer.source.r.b(pair.first) : m0VarJ.f10779b;
        long jLongValue = ((Long) pair.second).longValue();
        long jL1 = N0.G.L0(jI1);
        if (!e6.q()) {
            jL1 -= e6.h(obj, this.f10030n).n();
        }
        if (!zEquals || jLongValue < jL1) {
            androidx.media3.exoplayer.source.r.b bVar2 = bVar;
            C0574a.g(!bVar2.b());
            m0 m0VarC2 = m0VarJ.d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? Y0.v.f5324d : m0VarJ.f10785h, !zEquals ? this.f10006b : m0VarJ.f10786i, !zEquals ? v5.t.z() : m0VarJ.f10787j).c(bVar2);
            m0VarC2.f10794q = jLongValue;
            return m0VarC2;
        }
        if (jLongValue != jL1) {
            androidx.media3.exoplayer.source.r.b bVar3 = bVar;
            C0574a.g(!bVar3.b());
            long jMax = Math.max(0L, m0VarJ.f10795r - (jLongValue - jL1));
            long j5 = m0VarJ.f10794q;
            if (m0VarJ.f10788k.equals(m0VarJ.f10779b)) {
                j5 = jLongValue + jMax;
            }
            m0 m0VarD = m0VarJ.d(bVar3, jLongValue, jLongValue, jLongValue, jMax, m0VarJ.f10785h, m0VarJ.f10786i, m0VarJ.f10787j);
            m0VarD.f10794q = j5;
            return m0VarD;
        }
        int iB = e5.b(m0VarJ.f10788k.f11312a);
        if (iB != -1 && e5.f(iB, this.f10030n).f1572c == e5.h(bVar.f11312a, this.f10030n).f1572c) {
            return m0VarJ;
        }
        e5.h(bVar.f11312a, this.f10030n);
        long jB = bVar.b() ? this.f10030n.b(bVar.f11313b, bVar.f11314c) : this.f10030n.f1573d;
        androidx.media3.exoplayer.source.r.b bVar4 = bVar;
        m0 m0VarC3 = m0VarJ.d(bVar4, m0VarJ.f10796s, m0VarJ.f10796s, m0VarJ.f10781d, jB - m0VarJ.f10796s, m0VarJ.f10785h, m0VarJ.f10786i, m0VarJ.f10787j).c(bVar4);
        m0VarC3.f10794q = jB;
        return m0VarC3;
    }

    private Pair<Object, Long> U1(K0.E e5, int i5, long j5) {
        if (e5.q()) {
            this.f10051x0 = i5;
            if (j5 == -9223372036854775807L) {
                j5 = 0;
            }
            this.f10055z0 = j5;
            this.f10053y0 = 0;
            return null;
        }
        if (i5 == -1 || i5 >= e5.p()) {
            i5 = e5.a(this.f9988J);
            j5 = e5.n(i5, this.f1796a).b();
        }
        return e5.j(this.f1796a, this.f10030n, i5, N0.G.L0(j5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V1(final int i5, final int i6) {
        if (i5 == this.f10015f0.b() && i6 == this.f10015f0.a()) {
            return;
        }
        this.f10015f0 = new N0.x(i5, i6);
        this.f10026l.k(24, new N0.l.a() { // from class: androidx.media3.exoplayer.m
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((K0.A.d) obj).b0(i5, i6);
            }
        });
        Z1(2, 14, new N0.x(i5, i6));
    }

    private long W1(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, long j5) {
        e5.h(bVar.f11312a, this.f10030n);
        return j5 + this.f10030n.n();
    }

    private void X1(int i5, int i6) {
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            this.f10032o.remove(i7);
        }
        this.f9993O = this.f9993O.c(i5, i6);
    }

    private void Y1() {
        if (this.f10005a0 != null) {
            G1(this.f10054z).n(10000).m(null).l();
            this.f10005a0.g(this.f10052y);
            this.f10005a0 = null;
        }
        TextureView textureView = this.f10009c0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f10052y) {
                N0.m.h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f10009c0.setSurfaceTextureListener(null);
            }
            this.f10009c0 = null;
        }
        SurfaceHolder surfaceHolder = this.f10004Z;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f10052y);
            this.f10004Z = null;
        }
    }

    private void Z1(int i5, int i6, Object obj) {
        for (p0 p0Var : this.f10016g) {
            if (i5 == -1 || p0Var.h() == i5) {
                G1(p0Var).n(i6).m(obj).l();
            }
        }
    }

    private void a2(int i5, Object obj) {
        Z1(-1, i5, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b2() {
        Z1(1, 2, Float.valueOf(this.f10025k0 * this.f9980B.g()));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    private void d2(List<androidx.media3.exoplayer.source.r> list, int i5, long j5, boolean z4) {
        long j6;
        int i6;
        int i7;
        m0 m0VarH;
        boolean z5;
        int iA = i5;
        int iK1 = K1(this.f10049w0);
        long jR0 = R0();
        this.f9989K++;
        if (!this.f10032o.isEmpty()) {
            X1(0, this.f10032o.size());
        }
        List<l0.c> listY1 = y1(0, list);
        K0.E eE1 = E1();
        if (!eE1.q() && iA >= eE1.p()) {
            throw new IllegalSeekPositionException(eE1, iA, j5);
        }
        if (!z4) {
            if (iA == -1) {
                i6 = iK1;
                j6 = jR0;
            } else {
                j6 = j5;
            }
            m0 m0VarT1 = T1(this.f10049w0, eE1, U1(eE1, i6, j6));
            i7 = m0VarT1.f10782e;
            if (i6 != -1 && i7 != 1) {
                if (!eE1.q() || i6 >= eE1.p()) {
                    i7 = 4;
                } else {
                    i7 = 2;
                }
            }
            m0VarH = m0VarT1.h(i7);
            this.f10024k.T0(listY1, i6, N0.G.L0(j6), this.f9993O);
            if (!this.f10049w0.f10779b.f11312a.equals(m0VarH.f10779b.f11312a) || this.f10049w0.f10778a.q()) {
                z5 = false;
            } else {
                z5 = true;
            }
            l2(m0VarH, 0, z5, 4, J1(m0VarH), -1, false);
        }
        iA = eE1.a(this.f9988J);
        j6 = -9223372036854775807L;
        i6 = iA;
        m0 m0VarT2 = T1(this.f10049w0, eE1, U1(eE1, i6, j6));
        i7 = m0VarT2.f10782e;
        if (i6 != -1) {
            if (eE1.q()) {
                i7 = 4;
            } else {
                i7 = 4;
            }
        }
        m0VarH = m0VarT2.h(i7);
        this.f10024k.T0(listY1, i6, N0.G.L0(j6), this.f9993O);
        if (this.f10049w0.f10779b.f11312a.equals(m0VarH.f10779b.f11312a)) {
            z5 = false;
        } else {
            z5 = false;
        }
        l2(m0VarH, 0, z5, 4, J1(m0VarH), -1, false);
    }

    private void e2(SurfaceHolder surfaceHolder) {
        this.f10007b0 = false;
        this.f10004Z = surfaceHolder;
        surfaceHolder.addCallback(this.f10052y);
        Surface surface = this.f10004Z.getSurface();
        if (surface == null || !surface.isValid()) {
            V1(0, 0);
        } else {
            Rect surfaceFrame = this.f10004Z.getSurfaceFrame();
            V1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        g2(surface);
        this.f10003Y = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g2(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z4 = false;
        for (p0 p0Var : this.f10016g) {
            if (p0Var.h() == 2) {
                arrayList.add(G1(p0Var).n(1).m(obj).l());
            }
        }
        Object obj2 = this.f10002X;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((n0) it.next()).a(this.f9984F);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z4 = true;
            }
            Object obj3 = this.f10002X;
            Surface surface = this.f10003Y;
            if (obj3 == surface) {
                surface.release();
                this.f10003Y = null;
            }
        }
        this.f10002X = obj;
        if (z4) {
            i2(ExoPlaybackException.d(new ExoTimeoutException(3), 1003));
        }
    }

    private void i2(ExoPlaybackException exoPlaybackException) {
        m0 m0Var = this.f10049w0;
        m0 m0VarC = m0Var.c(m0Var.f10779b);
        m0VarC.f10794q = m0VarC.f10796s;
        m0VarC.f10795r = 0L;
        m0 m0VarH = m0VarC.h(1);
        if (exoPlaybackException != null) {
            m0VarH = m0VarH.f(exoPlaybackException);
        }
        this.f9989K++;
        this.f10024k.o1();
        l2(m0VarH, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void j2() {
        K0.A.b bVar = this.f9996R;
        K0.A.b bVarM = N0.G.M(this.f10014f, this.f10008c);
        this.f9996R = bVarM;
        if (bVarM.equals(bVar)) {
            return;
        }
        this.f10026l.h(13, new N0.l.a() { // from class: androidx.media3.exoplayer.t
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((K0.A.d) obj).Z(this.f11337a.f9996R);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k2(boolean z4, int i5, int i6) {
        boolean z5 = z4 && i5 != -1;
        int iC1 = C1(z5, i5);
        m0 m0Var = this.f10049w0;
        if (m0Var.f10789l == z5 && m0Var.f10791n == iC1 && m0Var.f10790m == i6) {
            return;
        }
        m2(z5, i6, iC1);
    }

    private void l2(final m0 m0Var, final int i5, boolean z4, final int i6, long j5, int i7, boolean z5) {
        m0 m0Var2 = this.f10049w0;
        this.f10049w0 = m0Var;
        boolean zEquals = m0Var2.f10778a.equals(m0Var.f10778a);
        Pair<Boolean, Integer> pairH1 = H1(m0Var, m0Var2, z4, i6, !zEquals, z5);
        boolean zBooleanValue = ((Boolean) pairH1.first).booleanValue();
        final int iIntValue = ((Integer) pairH1.second).intValue();
        final K0.u uVar = null;
        if (zBooleanValue) {
            if (!m0Var.f10778a.q()) {
                uVar = m0Var.f10778a.n(m0Var.f10778a.h(m0Var.f10779b.f11312a, this.f10030n).f1572c, this.f1796a).f1595c;
            }
            this.f10047v0 = K0.w.f2113H;
        }
        if (zBooleanValue || !m0Var2.f10787j.equals(m0Var.f10787j)) {
            this.f10047v0 = this.f10047v0.a().M(m0Var.f10787j).I();
        }
        K0.w wVarZ1 = z1();
        boolean zEquals2 = wVarZ1.equals(this.f9997S);
        this.f9997S = wVarZ1;
        boolean z6 = m0Var2.f10789l != m0Var.f10789l;
        boolean z7 = m0Var2.f10782e != m0Var.f10782e;
        if (z7 || z6) {
            o2();
        }
        boolean z8 = m0Var2.f10784g;
        boolean z9 = m0Var.f10784g;
        boolean z10 = z8 != z9;
        if (z10) {
            n2(z9);
        }
        if (!zEquals) {
            this.f10026l.h(0, new N0.l.a() { // from class: androidx.media3.exoplayer.h
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    K0.A.d dVar = (K0.A.d) obj;
                    dVar.U(m0Var.f10778a, i5);
                }
            });
        }
        if (z4) {
            final K0.A.e eVarN1 = N1(i6, m0Var2, i7);
            final K0.A.e eVarM1 = M1(j5);
            this.f10026l.h(11, new N0.l.a() { // from class: androidx.media3.exoplayer.z
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    E.w(i6, eVarN1, eVarM1, (K0.A.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f10026l.h(1, new N0.l.a() { // from class: androidx.media3.exoplayer.A
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).V(uVar, iIntValue);
                }
            });
        }
        if (m0Var2.f10783f != m0Var.f10783f) {
            this.f10026l.h(10, new N0.l.a() { // from class: androidx.media3.exoplayer.B
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).h0(m0Var.f10783f);
                }
            });
            if (m0Var.f10783f != null) {
                this.f10026l.h(10, new N0.l.a() { // from class: androidx.media3.exoplayer.C
                    @Override // N0.l.a
                    public final void invoke(Object obj) {
                        ((K0.A.d) obj).a0(m0Var.f10783f);
                    }
                });
            }
        }
        p002a1.D d5 = m0Var2.f10786i;
        p002a1.D d6 = m0Var.f10786i;
        if (d5 != d6) {
            this.f10018h.i(d6.f5444e);
            this.f10026l.h(2, new N0.l.a() { // from class: androidx.media3.exoplayer.D
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).n0(m0Var.f10786i.f5443d);
                }
            });
        }
        if (!zEquals2) {
            final K0.w wVar = this.f9997S;
            this.f10026l.h(14, new N0.l.a() { // from class: androidx.media3.exoplayer.i
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).o0(wVar);
                }
            });
        }
        if (z10) {
            this.f10026l.h(3, new N0.l.a() { // from class: androidx.media3.exoplayer.j
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    E.F(m0Var, (K0.A.d) obj);
                }
            });
        }
        if (z7 || z6) {
            this.f10026l.h(-1, new N0.l.a() { // from class: androidx.media3.exoplayer.k
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    m0 m0Var3 = m0Var;
                    ((K0.A.d) obj).g0(m0Var3.f10789l, m0Var3.f10782e);
                }
            });
        }
        if (z7) {
            this.f10026l.h(4, new N0.l.a() { // from class: androidx.media3.exoplayer.l
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).S(m0Var.f10782e);
                }
            });
        }
        if (z6 || m0Var2.f10790m != m0Var.f10790m) {
            this.f10026l.h(5, new N0.l.a() { // from class: androidx.media3.exoplayer.s
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    m0 m0Var3 = m0Var;
                    ((K0.A.d) obj).i0(m0Var3.f10789l, m0Var3.f10790m);
                }
            });
        }
        if (m0Var2.f10791n != m0Var.f10791n) {
            this.f10026l.h(6, new N0.l.a() { // from class: androidx.media3.exoplayer.w
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).Q(m0Var.f10791n);
                }
            });
        }
        if (m0Var2.n() != m0Var.n()) {
            this.f10026l.h(7, new N0.l.a() { // from class: androidx.media3.exoplayer.x
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).p0(m0Var.n());
                }
            });
        }
        if (!m0Var2.f10792o.equals(m0Var.f10792o)) {
            this.f10026l.h(12, new N0.l.a() { // from class: androidx.media3.exoplayer.y
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).s(m0Var.f10792o);
                }
            });
        }
        j2();
        this.f10026l.f();
        if (m0Var2.f10793p != m0Var.f10793p) {
            Iterator<ExoPlayer.a> it = this.f10028m.iterator();
            while (it.hasNext()) {
                it.next().F(m0Var.f10793p);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m2(boolean z4, int i5, int i6) {
        this.f9989K++;
        m0 m0VarA = this.f10049w0;
        if (m0VarA.f10793p) {
            m0VarA = m0VarA.a();
        }
        m0 m0VarE = m0VarA.e(z4, i5, i6);
        this.f10024k.W0(z4, i5, i6);
        l2(m0VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private void n2(boolean z4) {
        PriorityTaskManager priorityTaskManager = this.f10037q0;
        if (priorityTaskManager != null) {
            if (z4 && !this.f10039r0) {
                priorityTaskManager.a(this.f10035p0);
                this.f10039r0 = true;
            } else {
                if (z4 || !this.f10039r0) {
                    return;
                }
                priorityTaskManager.b(this.f10035p0);
                this.f10039r0 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o2() {
        int iQ = Q();
        if (iQ != 1) {
            if (iQ == 2 || iQ == 3) {
                this.f9982D.b(w0() && !S1());
                this.f9983E.b(w0());
                return;
            } else if (iQ != 4) {
                throw new IllegalStateException();
            }
        }
        this.f9982D.b(false);
        this.f9983E.b(false);
    }

    private void p2() {
        this.f10010d.b();
        if (Thread.currentThread() != q0().getThread()) {
            String strF = N0.G.F("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), q0().getThread().getName());
            if (this.f10031n0) {
                throw new IllegalStateException(strF);
            }
            N0.m.i("ExoPlayerImpl", strF, this.f10033o0 ? null : new IllegalStateException());
            this.f10033o0 = true;
        }
    }

    public static /* synthetic */ void w(int i5, K0.A.e eVar, K0.A.e eVar2, K0.A.d dVar) {
        dVar.c0(i5);
        dVar.e0(eVar, eVar2, i5);
    }

    private List<l0.c> y1(int i5, List<androidx.media3.exoplayer.source.r> list) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            l0.c cVar = new l0.c(list.get(i6), this.f10034p);
            arrayList.add(cVar);
            this.f10032o.add(i6 + i5, new f(cVar.f10771b, cVar.f10770a));
        }
        this.f9993O = this.f9993O.i(i5, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public K0.w z1() {
        K0.E eP0 = p0();
        if (eP0.q()) {
            return this.f10047v0;
        }
        return this.f10047v0.a().K(eP0.n(K0(), this.f1796a).f1595c.f1982e).I();
    }

    @Override // K0.A
    public int A0() {
        p2();
        if (this.f10049w0.f10778a.q()) {
            return this.f10053y0;
        }
        m0 m0Var = this.f10049w0;
        return m0Var.f10778a.b(m0Var.f10779b.f11312a);
    }

    public void A1() {
        p2();
        Y1();
        g2(null);
        V1(0, 0);
    }

    @Override // K0.A
    public void B0(TextureView textureView) {
        p2();
        if (textureView == null || textureView != this.f10009c0) {
            return;
        }
        A1();
    }

    public void B1(SurfaceHolder surfaceHolder) {
        p2();
        if (surfaceHolder == null || surfaceHolder != this.f10004Z) {
            return;
        }
        A1();
    }

    @Override // K0.A
    public K0.L C0() {
        p2();
        return this.f10045u0;
    }

    @Override // K0.A
    public int E0() {
        p2();
        if (X()) {
            return this.f10049w0.f10779b.f11314c;
        }
        return -1;
    }

    @Override // K0.A
    public long F0() {
        p2();
        return this.f10046v;
    }

    @Override // K0.A
    public long G0() {
        p2();
        return I1(this.f10049w0);
    }

    @Override // K0.A
    public int K0() {
        p2();
        int iK1 = K1(this.f10049w0);
        if (iK1 == -1) {
            return 0;
        }
        return iK1;
    }

    @Override // K0.A
    public void L0(SurfaceView surfaceView) {
        p2();
        B1(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // K0.A
    public boolean M0() {
        p2();
        return this.f9988J;
    }

    @Override // K0.A
    public long N0() {
        p2();
        if (this.f10049w0.f10778a.q()) {
            return this.f10055z0;
        }
        m0 m0Var = this.f10049w0;
        if (m0Var.f10788k.f11315d != m0Var.f10779b.f11315d) {
            return m0Var.f10778a.n(K0(), this.f1796a).d();
        }
        long j5 = m0Var.f10794q;
        if (this.f10049w0.f10788k.b()) {
            m0 m0Var2 = this.f10049w0;
            K0.E.b bVarH = m0Var2.f10778a.h(m0Var2.f10788k.f11312a, this.f10030n);
            long jF = bVarH.f(this.f10049w0.f10788k.f11313b);
            j5 = jF == Long.MIN_VALUE ? bVarH.f1573d : jF;
        }
        m0 m0Var3 = this.f10049w0;
        return N0.G.h1(W1(m0Var3.f10778a, m0Var3.f10788k, j5));
    }

    @Override // K0.A
    public int Q() {
        p2();
        return this.f10049w0.f10782e;
    }

    @Override // K0.A
    public K0.w Q0() {
        p2();
        return this.f9997S;
    }

    @Override // K0.A
    public long R0() {
        p2();
        return N0.G.h1(J1(this.f10049w0));
    }

    @Override // K0.A
    public long S0() {
        p2();
        return this.f10044u;
    }

    public boolean S1() {
        p2();
        return this.f10049w0.f10793p;
    }

    @Override // K0.A
    public void T(final int i5) {
        p2();
        if (this.f9987I != i5) {
            this.f9987I = i5;
            this.f10024k.b1(i5);
            this.f10026l.h(8, new N0.l.a() { // from class: androidx.media3.exoplayer.o
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).P(i5);
                }
            });
            j2();
            this.f10026l.f();
        }
    }

    @Override // K0.A
    public int W() {
        p2();
        return this.f9987I;
    }

    @Override // K0.A
    public boolean X() {
        p2();
        return this.f10049w0.f10779b.b();
    }

    @Override // K0.A
    public void Y(final K0.H h5) {
        p2();
        if (!this.f10018h.h() || h5.equals(this.f10018h.c())) {
            return;
        }
        this.f10018h.m(h5);
        this.f10026l.k(19, new N0.l.a() { // from class: androidx.media3.exoplayer.v
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((K0.A.d) obj).f0(h5);
            }
        });
    }

    @Override // K0.A
    public long Z() {
        p2();
        return N0.G.h1(this.f10049w0.f10795r);
    }

    @Override // K0.A, androidx.media3.exoplayer.ExoPlayer
    public void a() {
        AudioTrack audioTrack;
        N0.m.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0] [" + N0.G.f3056e + "] [" + K0.v.b() + "]");
        p2();
        if (N0.G.f3052a < 21 && (audioTrack = this.f10001W) != null) {
            audioTrack.release();
            this.f10001W = null;
        }
        this.f9979A.b(false);
        r0 r0Var = this.f9981C;
        if (r0Var != null) {
            r0Var.g();
        }
        this.f9982D.b(false);
        this.f9983E.b(false);
        this.f9980B.i();
        if (!this.f10024k.p0()) {
            this.f10026l.k(10, new N0.l.a() { // from class: androidx.media3.exoplayer.n
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).a0(ExoPlaybackException.d(new ExoTimeoutException(1), 1003));
                }
            });
        }
        this.f10026l.i();
        this.f10020i.d(null);
        this.f10042t.b(this.f10038r);
        m0 m0Var = this.f10049w0;
        if (m0Var.f10793p) {
            this.f10049w0 = m0Var.a();
        }
        m0 m0VarH = this.f10049w0.h(1);
        this.f10049w0 = m0VarH;
        m0 m0VarC = m0VarH.c(m0VarH.f10779b);
        this.f10049w0 = m0VarC;
        m0VarC.f10794q = m0VarC.f10796s;
        this.f10049w0.f10795r = 0L;
        this.f10038r.a();
        this.f10018h.j();
        Y1();
        Surface surface = this.f10003Y;
        if (surface != null) {
            surface.release();
            this.f10003Y = null;
        }
        if (this.f10039r0) {
            ((PriorityTaskManager) C0574a.e(this.f10037q0)).b(this.f10035p0);
            this.f10039r0 = false;
        }
        this.f10029m0 = M0.b.f2823c;
        this.f10041s0 = true;
    }

    @Override // K0.A
    public void a0(K0.A.d dVar) {
        this.f10026l.c((K0.A.d) C0574a.e(dVar));
    }

    @Override // K0.A
    public void c0(List<K0.u> list, boolean z4) {
        p2();
        c2(F1(list), z4);
    }

    public void c2(List<androidx.media3.exoplayer.source.r> list, boolean z4) {
        p2();
        d2(list, -1, -9223372036854775807L, z4);
    }

    @Override // K0.A
    public void d0(SurfaceView surfaceView) {
        p2();
        if (surfaceView instanceof p013c1.g) {
            Y1();
            g2(surfaceView);
            e2(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof p018d1.l)) {
                h2(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            Y1();
            this.f10005a0 = (p018d1.l) surfaceView;
            G1(this.f10054z).n(10000).m(this.f10005a0).l();
            this.f10005a0.d(this.f10052y);
            g2(this.f10005a0.getVideoSurface());
            e2(surfaceView.getHolder());
        }
    }

    @Override // K0.A
    public void f0(boolean z4) {
        p2();
        int iP = this.f9980B.p(z4, Q());
        k2(z4, iP, L1(iP));
    }

    @Override // K0.AbstractC0399f
    public void g(int i5, long j5, int i6, boolean z4) {
        p2();
        if (i5 == -1) {
            return;
        }
        C0574a.a(i5 >= 0);
        K0.E e5 = this.f10049w0.f10778a;
        if (e5.q() || i5 < e5.p()) {
            this.f10038r.F();
            this.f9989K++;
            if (X()) {
                N0.m.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                Q.e eVar = new Q.e(this.f10049w0);
                eVar.b(1);
                this.f10022j.a(eVar);
                return;
            }
            m0 m0VarH = this.f10049w0;
            int i7 = m0VarH.f10782e;
            if (i7 == 3 || (i7 == 4 && !e5.q())) {
                m0VarH = this.f10049w0.h(2);
            }
            int iK0 = K0();
            m0 m0VarT1 = T1(m0VarH, e5, U1(e5, i5, j5));
            this.f10024k.G0(e5, i5, N0.G.L0(j5));
            l2(m0VarT1, 0, true, 1, J1(m0VarT1), iK0, z4);
        }
    }

    @Override // K0.A
    public K0.I g0() {
        p2();
        return this.f10049w0.f10786i.f5443d;
    }

    public void h2(SurfaceHolder surfaceHolder) {
        p2();
        if (surfaceHolder == null) {
            A1();
            return;
        }
        Y1();
        this.f10007b0 = true;
        this.f10004Z = surfaceHolder;
        surfaceHolder.addCallback(this.f10052y);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            g2(null);
            V1(0, 0);
        } else {
            g2(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            V1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // K0.A
    public M0.b i0() {
        p2();
        return this.f10029m0;
    }

    @Override // K0.A
    public int j0() {
        p2();
        if (X()) {
            return this.f10049w0.f10779b.f11313b;
        }
        return -1;
    }

    @Override // K0.A
    public void l0(K0.A.d dVar) {
        p2();
        this.f10026l.j((K0.A.d) C0574a.e(dVar));
    }

    @Override // K0.A
    public int n0() {
        p2();
        return this.f10049w0.f10791n;
    }

    @Override // K0.A
    public K0.z o() {
        p2();
        return this.f10049w0.f10792o;
    }

    @Override // K0.A
    public long o0() {
        p2();
        if (!X()) {
            return z0();
        }
        m0 m0Var = this.f10049w0;
        androidx.media3.exoplayer.source.r.b bVar = m0Var.f10779b;
        m0Var.f10778a.h(bVar.f11312a, this.f10030n);
        return N0.G.h1(this.f10030n.b(bVar.f11313b, bVar.f11314c));
    }

    @Override // K0.A
    public K0.E p0() {
        p2();
        return this.f10049w0.f10778a;
    }

    @Override // K0.A
    public Looper q0() {
        return this.f10040s;
    }

    @Override // K0.A
    public K0.H r0() {
        p2();
        return this.f10018h.c();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        p2();
        Z1(4, 15, imageOutput);
    }

    @Override // K0.A
    public void stop() {
        p2();
        this.f9980B.p(w0(), 1);
        i2(null);
        this.f10029m0 = new M0.b(v5.t.z(), this.f10049w0.f10796s);
    }

    @Override // K0.A
    public void t() {
        p2();
        boolean zW0 = w0();
        int iP = this.f9980B.p(zW0, 2);
        k2(zW0, iP, L1(iP));
        m0 m0Var = this.f10049w0;
        if (m0Var.f10782e != 1) {
            return;
        }
        m0 m0VarF = m0Var.f(null);
        m0 m0VarH = m0VarF.h(m0VarF.f10778a.q() ? 4 : 2);
        this.f9989K++;
        this.f10024k.n0();
        l2(m0VarH, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // K0.A
    public void t0(TextureView textureView) {
        p2();
        if (textureView == null) {
            A1();
            return;
        }
        Y1();
        this.f10009c0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            N0.m.h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f10052y);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            g2(null);
            V1(0, 0);
        } else {
            f2(surfaceTexture);
            V1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // K0.A
    public K0.A.b v0() {
        p2();
        return this.f9996R;
    }

    @Override // K0.A
    public boolean w0() {
        p2();
        return this.f10049w0.f10789l;
    }

    public void w1(InterfaceC0592b interfaceC0592b) {
        this.f10038r.D((InterfaceC0592b) C0574a.e(interfaceC0592b));
    }

    @Override // K0.A
    public void x0(final boolean z4) {
        p2();
        if (this.f9988J != z4) {
            this.f9988J = z4;
            this.f10024k.e1(z4);
            this.f10026l.h(9, new N0.l.a() { // from class: androidx.media3.exoplayer.u
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).T(z4);
                }
            });
            j2();
            this.f10026l.f();
        }
    }

    public void x1(ExoPlayer.a aVar) {
        this.f10028m.add(aVar);
    }

    @Override // K0.A
    public long y0() {
        p2();
        return this.f10048w;
    }

    @Override // K0.A
    public void z(K0.z zVar) {
        p2();
        if (zVar == null) {
            zVar = K0.z.f2222d;
        }
        if (this.f10049w0.f10792o.equals(zVar)) {
            return;
        }
        m0 m0VarG = this.f10049w0.g(zVar);
        this.f9989K++;
        this.f10024k.Y0(zVar);
        l2(m0VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // K0.A, androidx.media3.exoplayer.ExoPlayer
    public ExoPlaybackException n() {
        p2();
        return this.f10049w0.f10783f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExoPlayerImpl.java */
    final class d implements androidx.media3.exoplayer.video.i, androidx.media3.exoplayer.audio.e, Z0.h, X0.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, d1.l.b, C0871c.b, C0869a.b, r0.b, ExoPlayer.a {
        private d() {
        }

        @Override // androidx.media3.exoplayer.video.i
        public void A(long j5, int i5) {
            E.this.f10038r.A(j5, i5);
        }

        @Override // d1.l.b
        public void B(Surface surface) {
            E.this.g2(null);
        }

        @Override // d1.l.b
        public void D(Surface surface) {
            E.this.g2(surface);
        }

        @Override // androidx.media3.exoplayer.r0.b
        public void E(final int i5, final boolean z4) {
            E.this.f10026l.k(30, new N0.l.a() { // from class: androidx.media3.exoplayer.K
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).X(i5, z4);
                }
            });
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.a
        public void F(boolean z4) {
            E.this.o2();
        }

        @Override // androidx.media3.exoplayer.C0871c.b
        public void G(float f5) {
            E.this.b2();
        }

        @Override // androidx.media3.exoplayer.C0871c.b
        public void H(int i5) {
            E.this.k2(E.this.w0(), i5, E.L1(i5));
        }

        @Override // androidx.media3.exoplayer.r0.b
        public void a(int i5) {
            final C0405l c0405lD1 = E.D1(E.this.f9981C);
            if (c0405lD1.equals(E.this.f10043t0)) {
                return;
            }
            E.this.f10043t0 = c0405lD1;
            E.this.f10026l.k(29, new N0.l.a() { // from class: androidx.media3.exoplayer.J
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).W(c0405lD1);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void b(AudioSink.a aVar) {
            E.this.f10038r.b(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void c(AudioSink.a aVar) {
            E.this.f10038r.c(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void d(final boolean z4) {
            if (E.this.f10027l0 == z4) {
                return;
            }
            E.this.f10027l0 = z4;
            E.this.f10026l.k(23, new N0.l.a() { // from class: androidx.media3.exoplayer.L
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).d(z4);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void e(Exception exc) {
            E.this.f10038r.e(exc);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void f(final K0.L l5) {
            E.this.f10045u0 = l5;
            E.this.f10026l.k(25, new N0.l.a() { // from class: androidx.media3.exoplayer.M
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).f(l5);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void g(R0.b bVar) {
            E.this.f10038r.g(bVar);
            E.this.f10000V = null;
            E.this.f10019h0 = null;
        }

        @Override // androidx.media3.exoplayer.video.i
        public void h(String str) {
            E.this.f10038r.h(str);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void i(K0.r rVar, R0.c cVar) {
            E.this.f10000V = rVar;
            E.this.f10038r.i(rVar, cVar);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void j(String str, long j5, long j6) {
            E.this.f10038r.j(str, j5, j6);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void k(R0.b bVar) {
            E.this.f10038r.k(bVar);
            E.this.f9999U = null;
            E.this.f10017g0 = null;
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void l(String str) {
            E.this.f10038r.l(str);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void m(String str, long j5, long j6) {
            E.this.f10038r.m(str, j5, j6);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void n(K0.r rVar, R0.c cVar) {
            E.this.f9999U = rVar;
            E.this.f10038r.n(rVar, cVar);
        }

        @Override // Z0.h
        public void o(final M0.b bVar) {
            E.this.f10029m0 = bVar;
            E.this.f10026l.k(27, new N0.l.a() { // from class: androidx.media3.exoplayer.F
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).o(bVar);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i5, int i6) {
            E.this.f2(surfaceTexture);
            E.this.V1(i5, i6);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            E.this.g2(null);
            E.this.V1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i5, int i6) {
            E.this.V1(i5, i6);
        }

        @Override // Z0.h
        public void p(final List<M0.a> list) {
            E.this.f10026l.k(27, new N0.l.a() { // from class: androidx.media3.exoplayer.I
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).p(list);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void q(long j5) {
            E.this.f10038r.q(j5);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void r(Exception exc) {
            E.this.f10038r.r(exc);
        }

        @Override // androidx.media3.exoplayer.C0869a.b
        public void s() {
            E.this.k2(false, -1, 3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i5, int i6, int i7) {
            E.this.V1(i6, i7);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (E.this.f10007b0) {
                E.this.g2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (E.this.f10007b0) {
                E.this.g2(null);
            }
            E.this.V1(0, 0);
        }

        @Override // androidx.media3.exoplayer.video.i
        public void t(int i5, long j5) {
            E.this.f10038r.t(i5, j5);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void u(R0.b bVar) {
            E.this.f10019h0 = bVar;
            E.this.f10038r.u(bVar);
        }

        @Override // X0.b
        public void v(final K0.x xVar) {
            E e5 = E.this;
            e5.f10047v0 = e5.f10047v0.a().L(xVar).I();
            K0.w wVarZ1 = E.this.z1();
            if (!wVarZ1.equals(E.this.f9997S)) {
                E.this.f9997S = wVarZ1;
                E.this.f10026l.h(14, new N0.l.a() { // from class: androidx.media3.exoplayer.G
                    @Override // N0.l.a
                    public final void invoke(Object obj) {
                        ((K0.A.d) obj).o0(E.this.f9997S);
                    }
                });
            }
            E.this.f10026l.h(28, new N0.l.a() { // from class: androidx.media3.exoplayer.H
                @Override // N0.l.a
                public final void invoke(Object obj) {
                    ((K0.A.d) obj).v(xVar);
                }
            });
            E.this.f10026l.f();
        }

        @Override // androidx.media3.exoplayer.video.i
        public void w(Object obj, long j5) {
            E.this.f10038r.w(obj, j5);
            if (E.this.f10002X == obj) {
                E.this.f10026l.k(26, new N0.l.a() { // from class: R0.l
                    @Override // N0.l.a
                    public final void invoke(Object obj2) {
                        ((A.d) obj2).Y();
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.video.i
        public void x(R0.b bVar) {
            E.this.f10017g0 = bVar;
            E.this.f10038r.x(bVar);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void y(Exception exc) {
            E.this.f10038r.y(exc);
        }

        @Override // androidx.media3.exoplayer.audio.e
        public void z(int i5, long j5, long j6) {
            E.this.f10038r.z(i5, j5, j6);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
