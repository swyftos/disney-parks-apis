package androidx.media3.exoplayer.source;

import K0.InterfaceC0402i;
import N0.C0574a;
import N0.C0579f;
import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.ParserException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.T;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import p023e1.C1158m;
import p023e1.O;

/* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class B implements q, p023e1.r, Loader.b<b>, Loader.f, F.d {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static final Map<String, String> f11001Z = M();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final K0.r f11002i0 = new K0.r.b().a0("icy").o0("application/x-icy").K();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p023e1.J f11003A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f11004B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f11005C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f11007E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f11008F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f11009G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f11010H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f11011I;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f11013V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f11014W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f11015X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f11016Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f11017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P0.d f11018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f11019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f11020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.a f11021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.h.a f11022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f11023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p008b1.b f11024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f11025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f11026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f11027k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final w f11029m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private q.a f11034r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private p086r1.b f11035s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11038v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11039w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11040x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f11041y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f11042z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Loader f11028l = new Loader("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C0579f f11030n = new C0579f();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Runnable f11031o = new Runnable() { // from class: androidx.media3.exoplayer.source.y
        @Override // java.lang.Runnable
        public final void run() {
            this.f11335a.S();
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f11032p = new Runnable() { // from class: androidx.media3.exoplayer.source.z
        @Override // java.lang.Runnable
        public final void run() {
            B.x(this.f11336a);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Handler f11033q = N0.G.z();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private e[] f11037u = new e[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private F[] f11036t = new F[0];

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f11012J = -9223372036854775807L;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f11006D = 1;

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    class a extends p023e1.A {
        a(p023e1.J j5) {
            super(j5);
        }

        @Override // p023e1.A, p023e1.J
        public long m() {
            return B.this.f11004B;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    final class b implements Loader.e, n.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f11045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final P0.n f11046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final w f11047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p023e1.r f11048e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C0579f f11049f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f11051h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f11053j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private O f11055l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f11056m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p023e1.I f11050g = new p023e1.I();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f11052i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f11044a = Y0.i.a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private P0.g f11054k = i(0);

        public b(Uri uri, P0.d dVar, w wVar, p023e1.r rVar, C0579f c0579f) {
            this.f11045b = uri;
            this.f11046c = new P0.n(dVar);
            this.f11047d = wVar;
            this.f11048e = rVar;
            this.f11049f = c0579f;
        }

        private P0.g i(long j5) {
            return new P0.g.b().h(this.f11045b).g(j5).f(B.this.f11025i).b(6).e(B.f11001Z).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(long j5, long j6) {
            this.f11050g.f16994a = j5;
            this.f11053j = j6;
            this.f11052i = true;
            this.f11056m = false;
        }

        @Override // androidx.media3.exoplayer.source.n.a
        public void a(N0.v vVar) {
            long jMax = !this.f11056m ? this.f11053j : Math.max(B.this.O(true), this.f11053j);
            int iA = vVar.a();
            O o5 = (O) C0574a.e(this.f11055l);
            o5.e(vVar, iA);
            o5.b(jMax, 1, iA, 0, null);
            this.f11056m = true;
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x0048 */
        @Override // androidx.media3.exoplayer.upstream.Loader.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void b() throws IOException {
            int iE = 0;
            while (iE == 0 && !this.f11051h) {
                long j5 = this.f11050g.f16994a;
                P0.g gVarI = i(j5);
                this.f11054k = gVarI;
                long jH = this.f11046c.h(gVarI);
                if (this.f11051h) {
                    if (iE != 1 && this.f11047d.f() != -1) {
                        this.f11050g.f16994a = this.f11047d.f();
                    }
                    P0.f.a(this.f11046c);
                    return;
                }
                if (jH != -1) {
                    jH += j5;
                    B.this.X();
                }
                long j6 = jH;
                B.this.f11035s = p086r1.b.a(this.f11046c.f());
                InterfaceC0402i nVar = this.f11046c;
                if (B.this.f11035s != null && B.this.f11035s.f19685f != -1) {
                    nVar = new n(this.f11046c, B.this.f11035s.f19685f, this);
                    O oP = B.this.P();
                    this.f11055l = oP;
                    oP.a(B.f11002i0);
                }
                this.f11047d.d(nVar, this.f11045b, this.f11046c.f(), j5, j6, this.f11048e);
                if (B.this.f11035s != null) {
                    this.f11047d.c();
                }
                if (this.f11052i) {
                    this.f11047d.b(j5, this.f11053j);
                    this.f11052i = false;
                }
                while (iE == 0 && !this.f11051h) {
                    try {
                        this.f11049f.a();
                        iE = this.f11047d.e(this.f11050g);
                        long jF = this.f11047d.f();
                        if (jF > B.this.f11026j + j5) {
                            this.f11049f.c();
                            B.this.f11033q.post(B.this.f11032p);
                            j5 = jF;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (iE == 1) {
                    iE = 0;
                } else if (this.f11047d.f() != -1) {
                    this.f11050g.f16994a = this.f11047d.f();
                }
                P0.f.a(this.f11046c);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void c() {
            this.f11051h = true;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    interface c {
        void m(long j5, boolean z4, boolean z5);
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private final class d implements Y0.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11058a;

        public d(int i5) {
            this.f11058a = i5;
        }

        @Override // Y0.q
        public boolean e() {
            return B.this.R(this.f11058a);
        }

        @Override // Y0.q
        public int f(R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i5) {
            return B.this.c0(this.f11058a, mVar, decoderInputBuffer, i5);
        }

        @Override // Y0.q
        public void g() throws IOException {
            B.this.W(this.f11058a);
        }

        @Override // Y0.q
        public int h(long j5) {
            return B.this.g0(this.f11058a, j5);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11061b;

        public e(int i5, boolean z4) {
            this.f11060a = i5;
            this.f11061b = z4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f11060a == eVar.f11060a && this.f11061b == eVar.f11061b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f11060a * 31) + (this.f11061b ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y0.v f11062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f11063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f11064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f11065d;

        public f(Y0.v vVar, boolean[] zArr) {
            this.f11062a = vVar;
            this.f11063b = zArr;
            int i5 = vVar.f5326a;
            this.f11064c = new boolean[i5];
            this.f11065d = new boolean[i5];
        }
    }

    public B(Uri uri, P0.d dVar, w wVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.drm.h.a aVar, androidx.media3.exoplayer.upstream.b bVar, s.a aVar2, c cVar, p008b1.b bVar2, String str, int i5, long j5) {
        this.f11017a = uri;
        this.f11018b = dVar;
        this.f11019c = iVar;
        this.f11022f = aVar;
        this.f11020d = bVar;
        this.f11021e = aVar2;
        this.f11023g = cVar;
        this.f11024h = bVar2;
        this.f11025i = str;
        this.f11026j = i5;
        this.f11029m = wVar;
        this.f11027k = j5;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private void K() {
        C0574a.g(this.f11039w);
        C0574a.e(this.f11042z);
        C0574a.e(this.f11003A);
    }

    private boolean L(b bVar, int i5) {
        p023e1.J j5;
        if (this.f11010H || !((j5 = this.f11003A) == null || j5.m() == -9223372036854775807L)) {
            this.f11014W = i5;
            return true;
        }
        if (this.f11039w && !i0()) {
            this.f11013V = true;
            return false;
        }
        this.f11008F = this.f11039w;
        this.f11011I = 0L;
        this.f11014W = 0;
        for (F f5 : this.f11036t) {
            f5.O();
        }
        bVar.j(0L, 0L);
        return true;
    }

    private static Map<String, String> M() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int N() {
        int iC = 0;
        for (F f5 : this.f11036t) {
            iC += f5.C();
        }
        return iC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long O(boolean z4) {
        long jMax = Long.MIN_VALUE;
        for (int i5 = 0; i5 < this.f11036t.length; i5++) {
            if (z4 || ((f) C0574a.e(this.f11042z)).f11064c[i5]) {
                jMax = Math.max(jMax, this.f11036t[i5].v());
            }
        }
        return jMax;
    }

    private boolean Q() {
        return this.f11012J != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.f11016Y || this.f11039w || !this.f11038v || this.f11003A == null) {
            return;
        }
        for (F f5 : this.f11036t) {
            if (f5.B() == null) {
                return;
            }
        }
        this.f11030n.c();
        int length = this.f11036t.length;
        K0.F[] fArr = new K0.F[length];
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            K0.r rVarK = (K0.r) C0574a.e(this.f11036t[i5].B());
            String str = rVarK.f1908n;
            boolean zL = K0.y.l(str);
            boolean z4 = zL || K0.y.o(str);
            zArr[i5] = z4;
            this.f11040x = z4 | this.f11040x;
            this.f11041y = this.f11027k != -9223372036854775807L && length == 1 && K0.y.m(str);
            p086r1.b bVar = this.f11035s;
            if (bVar != null) {
                if (zL || this.f11037u[i5].f11061b) {
                    K0.x xVar = rVarK.f1905k;
                    rVarK = rVarK.a().h0(xVar == null ? new K0.x(bVar) : xVar.a(bVar)).K();
                }
                if (zL && rVarK.f1901g == -1 && rVarK.f1902h == -1 && bVar.f19680a != -1) {
                    rVarK = rVarK.a().M(bVar.f19680a).K();
                }
            }
            fArr[i5] = new K0.F(Integer.toString(i5), rVarK.b(this.f11019c.c(rVarK)));
        }
        this.f11042z = new f(new Y0.v(fArr), zArr);
        if (this.f11041y && this.f11004B == -9223372036854775807L) {
            this.f11004B = this.f11027k;
            this.f11003A = new a(this.f11003A);
        }
        this.f11023g.m(this.f11004B, this.f11003A.i(), this.f11005C);
        this.f11039w = true;
        ((q.a) C0574a.e(this.f11034r)).f(this);
    }

    private void T(int i5) {
        K();
        f fVar = this.f11042z;
        boolean[] zArr = fVar.f11065d;
        if (zArr[i5]) {
            return;
        }
        K0.r rVarA = fVar.f11062a.b(i5).a(0);
        this.f11021e.g(K0.y.i(rVarA.f1908n), rVarA, 0, null, this.f11011I);
        zArr[i5] = true;
    }

    private void U(int i5) {
        K();
        boolean[] zArr = this.f11042z.f11063b;
        if (this.f11013V && zArr[i5]) {
            if (this.f11036t[i5].F(false)) {
                return;
            }
            this.f11012J = 0L;
            this.f11013V = false;
            this.f11008F = true;
            this.f11011I = 0L;
            this.f11014W = 0;
            for (F f5 : this.f11036t) {
                f5.O();
            }
            ((q.a) C0574a.e(this.f11034r)).i(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        this.f11033q.post(new Runnable() { // from class: androidx.media3.exoplayer.source.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f11334a.f11010H = true;
            }
        });
    }

    private O b0(e eVar) {
        int length = this.f11036t.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (eVar.equals(this.f11037u[i5])) {
                return this.f11036t[i5];
            }
        }
        if (this.f11038v) {
            N0.m.h("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.f11060a + ") after finishing tracks.");
            return new C1158m();
        }
        F fK = F.k(this.f11024h, this.f11019c, this.f11022f);
        fK.V(this);
        int i6 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f11037u, i6);
        eVarArr[length] = eVar;
        this.f11037u = (e[]) N0.G.i(eVarArr);
        F[] fArr = (F[]) Arrays.copyOf(this.f11036t, i6);
        fArr[length] = fK;
        this.f11036t = (F[]) N0.G.i(fArr);
        return fK;
    }

    private boolean e0(boolean[] zArr, long j5) {
        int length = this.f11036t.length;
        for (int i5 = 0; i5 < length; i5++) {
            F f5 = this.f11036t[i5];
            if (!(this.f11041y ? f5.R(f5.u()) : f5.S(j5, false)) && (zArr[i5] || !this.f11040x)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(p023e1.J j5) {
        this.f11003A = this.f11035s == null ? j5 : new e1.J.b(-9223372036854775807L);
        this.f11004B = j5.m();
        boolean z4 = !this.f11010H && j5.m() == -9223372036854775807L;
        this.f11005C = z4;
        this.f11006D = z4 ? 7 : 1;
        if (this.f11039w) {
            this.f11023g.m(this.f11004B, j5.i(), this.f11005C);
        } else {
            S();
        }
    }

    private void h0() {
        b bVar = new b(this.f11017a, this.f11018b, this.f11029m, this, this.f11030n);
        if (this.f11039w) {
            C0574a.g(Q());
            long j5 = this.f11004B;
            if (j5 != -9223372036854775807L && this.f11012J > j5) {
                this.f11015X = true;
                this.f11012J = -9223372036854775807L;
                return;
            }
            bVar.j(((p023e1.J) C0574a.e(this.f11003A)).d(this.f11012J).f16995a.f17001b, this.f11012J);
            for (F f5 : this.f11036t) {
                f5.T(this.f11012J);
            }
            this.f11012J = -9223372036854775807L;
        }
        this.f11014W = N();
        this.f11021e.o(new Y0.i(bVar.f11044a, bVar.f11054k, this.f11028l.n(bVar, this, this.f11020d.b(this.f11006D))), 1, -1, null, 0, null, bVar.f11053j, this.f11004B);
    }

    private boolean i0() {
        return this.f11008F || Q();
    }

    public static /* synthetic */ void x(B b5) {
        if (b5.f11016Y) {
            return;
        }
        ((q.a) C0574a.e(b5.f11034r)).i(b5);
    }

    O P() {
        return b0(new e(0, true));
    }

    boolean R(int i5) {
        return !i0() && this.f11036t[i5].F(this.f11015X);
    }

    void V() throws IOException {
        this.f11028l.k(this.f11020d.b(this.f11006D));
    }

    void W(int i5) throws IOException {
        this.f11036t[i5].H();
        V();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void u(b bVar, long j5, long j6, boolean z4) {
        P0.n nVar = bVar.f11046c;
        Y0.i iVar = new Y0.i(bVar.f11044a, bVar.f11054k, nVar.q(), nVar.r(), j5, j6, nVar.p());
        this.f11020d.c(bVar.f11044a);
        this.f11021e.i(iVar, 1, -1, null, 0, null, bVar.f11053j, this.f11004B);
        if (z4) {
            return;
        }
        for (F f5 : this.f11036t) {
            f5.O();
        }
        if (this.f11009G > 0) {
            ((q.a) C0574a.e(this.f11034r)).i(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void r(b bVar, long j5, long j6) {
        p023e1.J j7;
        if (this.f11004B == -9223372036854775807L && (j7 = this.f11003A) != null) {
            boolean zI = j7.i();
            long jO = O(true);
            long j8 = jO == Long.MIN_VALUE ? 0L : jO + 10000;
            this.f11004B = j8;
            this.f11023g.m(j8, zI, this.f11005C);
        }
        P0.n nVar = bVar.f11046c;
        Y0.i iVar = new Y0.i(bVar.f11044a, bVar.f11054k, nVar.q(), nVar.r(), j5, j6, nVar.p());
        this.f11020d.c(bVar.f11044a);
        this.f11021e.k(iVar, 1, -1, null, 0, null, bVar.f11053j, this.f11004B);
        this.f11015X = true;
        ((q.a) C0574a.e(this.f11034r)).i(this);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean a(T t5) {
        if (this.f11015X || this.f11028l.h() || this.f11013V) {
            return false;
        }
        if (this.f11039w && this.f11009G == 0) {
            return false;
        }
        boolean zE = this.f11030n.e();
        if (this.f11028l.i()) {
            return zE;
        }
        h0();
        return true;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Loader.c f(b bVar, long j5, long j6, IOException iOException, int i5) {
        b bVar2;
        Loader.c cVarG;
        P0.n nVar = bVar.f11046c;
        Y0.i iVar = new Y0.i(bVar.f11044a, bVar.f11054k, nVar.q(), nVar.r(), j5, j6, nVar.p());
        long jA = this.f11020d.a(new androidx.media3.exoplayer.upstream.b.a(iVar, new Y0.j(1, -1, null, 0, null, N0.G.h1(bVar.f11053j), N0.G.h1(this.f11004B)), iOException, i5));
        if (jA == -9223372036854775807L) {
            cVarG = Loader.f11350g;
            bVar2 = bVar;
        } else {
            int iN = N();
            bVar2 = bVar;
            cVarG = L(bVar2, iN) ? Loader.g(iN > this.f11014W, jA) : Loader.f11349f;
        }
        boolean zC = cVarG.c();
        this.f11021e.m(iVar, 1, -1, null, 0, null, bVar2.f11053j, this.f11004B, iOException, !zC);
        if (!zC) {
            this.f11020d.c(bVar2.f11044a);
        }
        return cVarG;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long b() {
        return d();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public boolean c() {
        return this.f11028l.i() && this.f11030n.d();
    }

    int c0(int i5, R0.m mVar, DecoderInputBuffer decoderInputBuffer, int i6) {
        if (i0()) {
            return -3;
        }
        T(i5);
        int iL = this.f11036t[i5].L(mVar, decoderInputBuffer, i6, this.f11015X);
        if (iL == -3) {
            U(i5);
        }
        return iL;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public long d() {
        long jO;
        K();
        if (this.f11015X || this.f11009G == 0) {
            return Long.MIN_VALUE;
        }
        if (Q()) {
            return this.f11012J;
        }
        if (this.f11040x) {
            int length = this.f11036t.length;
            jO = Long.MAX_VALUE;
            for (int i5 = 0; i5 < length; i5++) {
                f fVar = this.f11042z;
                if (fVar.f11063b[i5] && fVar.f11064c[i5] && !this.f11036t[i5].E()) {
                    jO = Math.min(jO, this.f11036t[i5].v());
                }
            }
        } else {
            jO = Long.MAX_VALUE;
        }
        if (jO == Long.MAX_VALUE) {
            jO = O(false);
        }
        return jO == Long.MIN_VALUE ? this.f11011I : jO;
    }

    public void d0() {
        if (this.f11039w) {
            for (F f5 : this.f11036t) {
                f5.K();
            }
        }
        this.f11028l.m(this);
        this.f11033q.removeCallbacksAndMessages(null);
        this.f11034r = null;
        this.f11016Y = true;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(long j5) {
        K();
        boolean[] zArr = this.f11042z.f11063b;
        if (!this.f11003A.i()) {
            j5 = 0;
        }
        int i5 = 0;
        this.f11008F = false;
        this.f11011I = j5;
        if (Q()) {
            this.f11012J = j5;
            return j5;
        }
        if (this.f11006D == 7 || ((!this.f11015X && !this.f11028l.i()) || !e0(zArr, j5))) {
            this.f11013V = false;
            this.f11012J = j5;
            this.f11015X = false;
            if (this.f11028l.i()) {
                F[] fArr = this.f11036t;
                int length = fArr.length;
                while (i5 < length) {
                    fArr[i5].p();
                    i5++;
                }
                this.f11028l.e();
                return j5;
            }
            this.f11028l.f();
            F[] fArr2 = this.f11036t;
            int length2 = fArr2.length;
            while (i5 < length2) {
                fArr2[i5].O();
                i5++;
            }
        }
        return j5;
    }

    int g0(int i5, long j5) throws Throwable {
        if (i0()) {
            return 0;
        }
        T(i5);
        F f5 = this.f11036t[i5];
        int iA = f5.A(j5, this.f11015X);
        f5.W(iA);
        if (iA == 0) {
            U(i5);
        }
        return iA;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long h() {
        if (!this.f11008F) {
            return -9223372036854775807L;
        }
        if (!this.f11015X && N() <= this.f11014W) {
            return -9223372036854775807L;
        }
        this.f11008F = false;
        return this.f11011I;
    }

    @Override // androidx.media3.exoplayer.source.F.d
    public void i(K0.r rVar) {
        this.f11033q.post(this.f11031o);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.f
    public void j() {
        for (F f5 : this.f11036t) {
            f5.M();
        }
        this.f11029m.a();
    }

    @Override // androidx.media3.exoplayer.source.q
    public long k(long j5, R0.r rVar) {
        K();
        if (!this.f11003A.i()) {
            return 0L;
        }
        e1.J.a aVarD = this.f11003A.d(j5);
        return rVar.a(j5, aVarD.f16995a.f17000a, aVarD.f16996b.f17000a);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long l(p002a1.x[] xVarArr, boolean[] zArr, Y0.q[] qVarArr, boolean[] zArr2, long j5) {
        p002a1.x xVar;
        K();
        f fVar = this.f11042z;
        Y0.v vVar = fVar.f11062a;
        boolean[] zArr3 = fVar.f11064c;
        int i5 = this.f11009G;
        int i6 = 0;
        for (int i7 = 0; i7 < xVarArr.length; i7++) {
            Y0.q qVar = qVarArr[i7];
            if (qVar != null && (xVarArr[i7] == null || !zArr[i7])) {
                int i8 = ((d) qVar).f11058a;
                C0574a.g(zArr3[i8]);
                this.f11009G--;
                zArr3[i8] = false;
                qVarArr[i7] = null;
            }
        }
        boolean z4 = !this.f11007E ? j5 == 0 || this.f11041y : i5 != 0;
        for (int i9 = 0; i9 < xVarArr.length; i9++) {
            if (qVarArr[i9] == null && (xVar = xVarArr[i9]) != null) {
                C0574a.g(xVar.length() == 1);
                C0574a.g(xVar.b(0) == 0);
                int iD = vVar.d(xVar.d());
                C0574a.g(!zArr3[iD]);
                this.f11009G++;
                zArr3[iD] = true;
                qVarArr[i9] = new d(iD);
                zArr2[i9] = true;
                if (!z4) {
                    F f5 = this.f11036t[iD];
                    z4 = (f5.y() == 0 || f5.S(j5, true)) ? false : true;
                }
            }
        }
        if (this.f11009G == 0) {
            this.f11013V = false;
            this.f11008F = false;
            if (this.f11028l.i()) {
                F[] fArr = this.f11036t;
                int length = fArr.length;
                while (i6 < length) {
                    fArr[i6].p();
                    i6++;
                }
                this.f11028l.e();
            } else {
                this.f11015X = false;
                F[] fArr2 = this.f11036t;
                int length2 = fArr2.length;
                while (i6 < length2) {
                    fArr2[i6].O();
                    i6++;
                }
            }
        } else if (z4) {
            j5 = g(j5);
            while (i6 < qVarArr.length) {
                if (qVarArr[i6] != null) {
                    zArr2[i6] = true;
                }
                i6++;
            }
        }
        this.f11007E = true;
        return j5;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void m() throws IOException {
        V();
        if (this.f11015X && !this.f11039w) {
            throw ParserException.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // p023e1.r
    public void n() {
        this.f11038v = true;
        this.f11033q.post(this.f11031o);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void o(q.a aVar, long j5) {
        this.f11034r = aVar;
        this.f11030n.e();
        h0();
    }

    @Override // androidx.media3.exoplayer.source.q
    public Y0.v p() {
        K();
        return this.f11042z.f11062a;
    }

    @Override // p023e1.r
    public void q(final p023e1.J j5) {
        this.f11033q.post(new Runnable() { // from class: androidx.media3.exoplayer.source.A
            @Override // java.lang.Runnable
            public final void run() {
                this.f10999a.f0(j5);
            }
        });
    }

    @Override // p023e1.r
    public O s(int i5, int i6) {
        return b0(new e(i5, false));
    }

    @Override // androidx.media3.exoplayer.source.q
    public void t(long j5, boolean z4) {
        if (this.f11041y) {
            return;
        }
        K();
        if (Q()) {
            return;
        }
        boolean[] zArr = this.f11042z.f11064c;
        int length = this.f11036t.length;
        for (int i5 = 0; i5 < length; i5++) {
            this.f11036t[i5].o(j5, z4, zArr[i5]);
        }
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.G
    public void e(long j5) {
    }
}
