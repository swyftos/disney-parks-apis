package z6;

import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class v0 implements c0, e7.s, androidx.media3.exoplayer.upstream.m.b<c>, androidx.media3.exoplayer.upstream.m.f, a1.d {
    private static final Map<String, String> T = O();
    private static final androidx.media3.common.a U = new androidx.media3.common.a.b().j0("icy").y0("application/x-icy").P();
    private boolean A;
    private boolean B;
    private boolean C;
    private g D;
    private e7.n0 E;
    private long F;
    private boolean G;
    private int H;
    private boolean I;
    private boolean J;
    private boolean K;
    private int L;
    private boolean M;
    private long N;
    private long O;
    private boolean P;
    private int Q;
    private boolean R;
    private boolean S;
    private final Uri a;
    private final c6.g b;
    private final l6.u c;
    private final androidx.media3.exoplayer.upstream.k d;
    private final l0.a e;
    private final l6.t.a f;
    private final d g;
    private final androidx.media3.exoplayer.upstream.b h;
    private final String i;
    private final long j;
    private final boolean k;
    private final int l;
    private final androidx.media3.common.a m;
    private final long n;
    private final androidx.media3.exoplayer.upstream.m o;
    private final q0 p;
    private final z5.l q;
    private final Runnable r;
    private final Runnable s;
    private final Handler t;
    private c0.a u;
    private r7.b v;
    private b[] w;
    private a1[] x;
    private f[] y;
    private boolean z;

    class a extends e7.b0 {
        a(e7.n0 n0Var) {
            super(n0Var);
        }

        @Override // e7.b0, e7.n0
        public long i() {
            return v0.this.F;
        }
    }

    private static class b extends e7.c0 {
        private final a1 b;
        private final e7.o c;
        private final AtomicReference<a> d;

        enum a {
            PASS_THROUGH,
            DISCARD_AFTER_NEXT_SAMPLE_METADATA,
            DISCARDING
        }

        b(a1 a1Var) {
            super(a1Var);
            this.b = a1Var;
            this.c = new e7.o();
            this.d = new AtomicReference<>(a.PASS_THROUGH);
        }

        private e7.u0 h() {
            return this.d.get() == a.DISCARDING ? this.c : this.b;
        }

        @Override // e7.u0
        public void a(z5.e0 e0Var, int i) {
            h().a(e0Var, i);
        }

        @Override // e7.u0
        public void b(long j, int i, int i2, int i3, e7.u0.a aVar) {
            h().b(j, i, i2, i3, aVar);
            if (this.d.get() == a.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
                this.b.X();
                this.d.set(a.DISCARDING);
            }
        }

        @Override // e7.u0
        public void c(z5.e0 e0Var, int i, int i2) {
            h().c(e0Var, i, i2);
        }

        @Override // e7.u0
        public int d(x5.h hVar, int i, boolean z) throws IOException {
            return h().d(hVar, i, z);
        }

        @Override // e7.u0
        public int f(x5.h hVar, int i, boolean z, int i2) throws IOException {
            return h().f(hVar, i, z, i2);
        }

        boolean i() {
            return this.d.get() == a.PASS_THROUGH;
        }

        void j(boolean z) {
            this.d.set(z ? a.PASS_THROUGH : a.DISCARD_AFTER_NEXT_SAMPLE_METADATA);
            if (z) {
                return;
            }
            this.b.s();
        }
    }

    final class c implements androidx.media3.exoplayer.upstream.m.e, x.a {
        private final Uri b;
        private final c6.b0 c;
        private final q0 d;
        private final e7.s e;
        private final z5.l f;
        private volatile boolean h;
        private long j;
        private e7.u0 l;
        private boolean m;
        private final e7.m0 g = new e7.m0();
        private boolean i = true;
        private final long a = y.b();
        private c6.k k = i(0, null);

        public c(Uri uri, c6.g gVar, q0 q0Var, e7.s sVar, z5.l lVar) {
            this.b = uri;
            this.c = new c6.b0(gVar);
            this.d = q0Var;
            this.e = sVar;
            this.f = lVar;
        }

        private c6.k i(long j, String str) {
            com.google.common.collect.l0 l0VarC = v0.T;
            if (str != null && !str.startsWith("W/")) {
                l0VarC = com.google.common.collect.l0.b().j(l0VarC).g("If-Range", str).c();
            }
            return new c6.k.b().i(this.b).h(j).f(v0.this.i).b(6).e(l0VarC).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(long j, long j2) {
            this.g.a = j;
            this.j = j2;
            this.i = true;
            this.m = false;
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void a() throws IOException {
            int iE = 0;
            String str = null;
            while (iE == 0 && !this.h) {
                try {
                    long j = this.g.a;
                    c6.k kVarI = i(j, str);
                    this.k = kVarI;
                    long jOpen = this.c.open(kVarI);
                    if (this.h) {
                        if (iE != 1 && this.d.b() != -1) {
                            this.g.a = this.d.b();
                        }
                        c6.j.a(this.c);
                        return;
                    }
                    List list = (List) this.c.getResponseHeaders().get("ETag");
                    str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                    if (jOpen != -1) {
                        jOpen += j;
                        v0.this.Z();
                    }
                    long j2 = jOpen;
                    v0.this.v = r7.b.d(this.c.getResponseHeaders());
                    x xVar = this.c;
                    if (v0.this.v != null && v0.this.v.f != -1) {
                        xVar = new x(this.c, v0.this.v.f, this);
                        e7.u0 u0VarR = v0.this.R();
                        this.l = u0VarR;
                        u0VarR.g(v0.U);
                    }
                    this.d.c(xVar, this.b, this.c.getResponseHeaders(), j, j2, this.e);
                    if (v0.this.v != null) {
                        this.d.d();
                    }
                    if (this.i) {
                        this.d.a(j, this.j);
                        this.i = false;
                    }
                    while (iE == 0 && !this.h) {
                        try {
                            this.f.a();
                            iE = this.d.e(this.g);
                            long jB = this.d.b();
                            if (jB > v0.this.j + j) {
                                this.f.e();
                                v0.this.t.post(v0.this.s);
                                j = jB;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iE == 1) {
                        iE = 0;
                    } else if (this.d.b() != -1) {
                        this.g.a = this.d.b();
                    }
                    c6.j.a(this.c);
                } catch (Throwable th2) {
                    if (iE != 1 && this.d.b() != -1) {
                        this.g.a = this.d.b();
                    }
                    c6.j.a(this.c);
                    throw th2;
                }
            }
        }

        @Override // z6.x.a
        public void b(z5.e0 e0Var) {
            long jMax = !this.m ? this.j : Math.max(v0.this.Q(true), this.j);
            int iA = e0Var.a();
            e7.u0 u0Var = (e7.u0) com.google.common.base.p.s(this.l);
            u0Var.a(e0Var, iA);
            u0Var.b(jMax, 1, iA, 0, null);
            this.m = true;
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void c() {
            this.h = true;
        }
    }

    interface d {
        void t(long j, e7.n0 n0Var, boolean z);
    }

    private final class e implements b1 {
        private final int a;

        public e(int i) {
            this.a = i;
        }

        @Override // z6.b1
        public void a() throws IOException {
            v0.this.Y(this.a);
        }

        @Override // z6.b1
        public int d(f6.d0 d0Var, e6.f fVar, int i) {
            return v0.this.f0(this.a, d0Var, fVar, i);
        }

        @Override // z6.b1
        public boolean isReady() {
            return v0.this.T(this.a);
        }

        @Override // z6.b1
        public int k(long j) {
            return v0.this.j0(this.a, j);
        }
    }

    private static final class f {
        public final int a;
        public final boolean b;

        public f(int i, boolean z) {
            this.a = i;
            this.b = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.a == fVar.a && this.b == fVar.b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.a * 31) + (this.b ? 1 : 0);
        }
    }

    private static final class g {
        public final l1 a;
        public final boolean[] b;
        public final boolean[] c;
        public final boolean[] d;

        public g(l1 l1Var, boolean[] zArr) {
            this.a = l1Var;
            this.b = zArr;
            int i = l1Var.a;
            this.c = new boolean[i];
            this.d = new boolean[i];
        }
    }

    public v0(Uri uri, c6.g gVar, q0 q0Var, l6.u uVar, l6.t.a aVar, androidx.media3.exoplayer.upstream.k kVar, l0.a aVar2, d dVar, androidx.media3.exoplayer.upstream.b bVar, String str, int i, boolean z, int i2, androidx.media3.common.a aVar3, long j, androidx.media3.exoplayer.util.b bVar2) {
        this.a = uri;
        this.b = gVar;
        this.c = uVar;
        this.f = aVar;
        this.d = kVar;
        this.e = aVar2;
        this.g = dVar;
        this.h = bVar;
        this.i = str;
        this.j = i;
        this.k = z;
        this.l = i2;
        this.m = aVar3;
        this.o = bVar2 != null ? new androidx.media3.exoplayer.upstream.m(bVar2) : new androidx.media3.exoplayer.upstream.m("ProgressiveMediaPeriod");
        this.p = q0Var;
        this.n = j;
        this.q = new z5.l();
        this.r = new Runnable() { // from class: z6.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.U();
            }
        };
        this.s = new Runnable() { // from class: z6.t0
            @Override // java.lang.Runnable
            public final void run() {
                v0.z(this.a);
            }
        };
        this.t = z5.t0.z();
        this.y = new f[0];
        this.x = new a1[0];
        this.w = new b[0];
        this.O = -9223372036854775807L;
        this.H = 1;
    }

    private void M() {
        com.google.common.base.p.y(this.A);
        com.google.common.base.p.s(this.D);
        com.google.common.base.p.s(this.E);
    }

    private boolean N(c cVar, int i) {
        e7.n0 n0Var;
        if (this.M || !((n0Var = this.E) == null || n0Var.i() == -9223372036854775807L)) {
            this.Q = i;
            return true;
        }
        if (this.A && !l0()) {
            this.P = true;
            return false;
        }
        this.J = this.A;
        this.N = 0L;
        this.Q = 0;
        for (a1 a1Var : this.x) {
            a1Var.X();
        }
        cVar.j(0L, 0L);
        return true;
    }

    private static Map<String, String> O() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int P() {
        int iJ = 0;
        for (a1 a1Var : this.x) {
            iJ += a1Var.J();
        }
        return iJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long Q(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.x.length; i++) {
            if (z || ((g) com.google.common.base.p.s(this.D)).c[i]) {
                jMax = Math.max(jMax, this.x[i].C());
            }
        }
        return jMax;
    }

    private boolean S() {
        return this.O != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.S || this.A || !this.z || this.E == null) {
            return;
        }
        for (a1 a1Var : this.x) {
            if (a1Var.I() == null) {
                return;
            }
        }
        this.q.e();
        int length = this.x.length;
        x5.e0[] e0VarArr = new x5.e0[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            androidx.media3.common.a aVarP = (androidx.media3.common.a) com.google.common.base.p.s(this.x[i].I());
            String str = aVarP.o;
            boolean zO = x5.v.o(str);
            boolean z = zO || x5.v.t(str);
            zArr[i] = z;
            this.B = z | this.B;
            this.C = this.n != -9223372036854775807L && length == 1 && x5.v.q(str);
            r7.b bVar = this.v;
            if (bVar != null) {
                if (zO || this.y[i].b) {
                    x5.u uVar = aVarP.l;
                    aVarP = aVarP.b().r0(uVar == null ? new x5.u(new x5.u.a[]{bVar}) : uVar.a(new x5.u.a[]{bVar})).P();
                }
                if (zO && aVarP.h == -1 && aVarP.i == -1 && bVar.a != -1) {
                    aVarP = aVarP.b().S(bVar.a).P();
                }
            }
            androidx.media3.common.a aVarC = aVarP.c(this.c.i(aVarP));
            e0VarArr[i] = new x5.e0(Integer.toString(i), new androidx.media3.common.a[]{aVarC});
            this.K = aVarC.u | this.K;
        }
        this.D = new g(new l1(e0VarArr), zArr);
        if (this.C && this.F == -9223372036854775807L) {
            this.F = this.n;
            this.E = new a(this.E);
        }
        this.g.t(this.F, this.E, this.G);
        this.A = true;
        ((c0.a) com.google.common.base.p.s(this.u)).i(this);
    }

    private void V(int i) {
        M();
        g gVar = this.D;
        boolean[] zArr = gVar.d;
        if (zArr[i]) {
            return;
        }
        androidx.media3.common.a aVarA = gVar.a.b(i).a(0);
        this.e.j(x5.v.k(aVarA.o), aVarA, 0, null, this.N);
        zArr[i] = true;
    }

    private void W(int i) {
        M();
        if (this.P) {
            if (!this.B || this.D.b[i]) {
                if (this.x[i].N(false)) {
                    return;
                }
                this.O = 0L;
                this.P = false;
                this.J = true;
                this.N = 0L;
                this.Q = 0;
                for (a1 a1Var : this.x) {
                    a1Var.X();
                }
                ((c0.a) com.google.common.base.p.s(this.u)).k(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        this.t.post(new Runnable() { // from class: z6.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M = true;
            }
        });
    }

    private e7.u0 e0(f fVar) {
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            if (fVar.equals(this.y[i])) {
                return this.x[i];
            }
        }
        if (this.z) {
            z5.v.h("ProgressiveMediaPeriod", "Extractor added new track (id=" + fVar.a + ") after finishing tracks.");
            return new e7.o();
        }
        a1 a1VarL = a1.l(this.h, this.c, this.f);
        b bVar = new b(a1VarL);
        a1VarL.f0(this);
        int i2 = length + 1;
        f[] fVarArr = (f[]) Arrays.copyOf(this.y, i2);
        fVarArr[length] = fVar;
        this.y = (f[]) z5.t0.j(fVarArr);
        a1[] a1VarArr = (a1[]) Arrays.copyOf(this.x, i2);
        a1VarArr[length] = a1VarL;
        this.x = (a1[]) z5.t0.j(a1VarArr);
        b[] bVarArr = (b[]) Arrays.copyOf(this.w, i2);
        bVarArr[length] = bVar;
        this.w = (b[]) z5.t0.j(bVarArr);
        return bVar;
    }

    private boolean h0(boolean[] zArr, long j, boolean z) {
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            a1 a1Var = this.x[i];
            if (this.w[i].i() && (a1Var.F() != 0 || !z)) {
                if (!(this.C ? a1Var.a0(a1Var.A()) : a1Var.b0(j, this.R)) && (zArr[i] || !this.B)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(e7.n0 n0Var) {
        this.E = this.v == null ? n0Var : new e7.n0.b(-9223372036854775807L);
        this.F = n0Var.i();
        boolean z = !this.M && n0Var.i() == -9223372036854775807L;
        this.G = z;
        this.H = z ? 7 : 1;
        if (this.A) {
            this.g.t(this.F, n0Var, z);
        } else {
            U();
        }
    }

    private void k0() {
        c cVar = new c(this.a, this.b, this.p, this, this.q);
        if (this.A) {
            com.google.common.base.p.y(S());
            long j = this.F;
            if (j != -9223372036854775807L && this.O > j) {
                this.R = true;
                this.O = -9223372036854775807L;
                return;
            }
            cVar.j(((e7.n0) com.google.common.base.p.s(this.E)).c(this.O).a.b, this.O);
            for (a1 a1Var : this.x) {
                a1Var.d0(this.O);
            }
            this.O = -9223372036854775807L;
        }
        this.Q = P();
        this.o.n(cVar, this, this.d.getMinimumLoadableRetryCount(this.H));
    }

    private boolean l0() {
        return this.J || S();
    }

    public static /* synthetic */ void z(v0 v0Var) {
        if (v0Var.S) {
            return;
        }
        ((c0.a) com.google.common.base.p.s(v0Var.u)).k(v0Var);
    }

    e7.u0 R() {
        return e0(new f(0, true));
    }

    boolean T(int i) {
        return !l0() && this.x[i].N(this.R);
    }

    void X() throws IOException {
        this.o.k(this.d.getMinimumLoadableRetryCount(this.H));
    }

    void Y(int i) throws IOException {
        this.x[i].P();
        X();
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void r(c cVar, long j, long j2, boolean z) {
        c6.b0 b0Var = cVar.c;
        y yVar = new y(cVar.a, cVar.k, b0Var.q(), b0Var.r(), j, j2, b0Var.k());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.m(yVar, 1, -1, null, 0, null, cVar.j, this.F);
        if (z) {
            return;
        }
        for (a1 a1Var : this.x) {
            a1Var.X();
        }
        if (this.L > 0) {
            ((c0.a) com.google.common.base.p.s(this.u)).k(this);
        }
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.o.j() && this.q.f();
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void v(c cVar, long j, long j2) {
        if (this.F == -9223372036854775807L && this.E != null) {
            long jQ = Q(true);
            long j3 = jQ == Long.MIN_VALUE ? 0L : jQ + 10000;
            this.F = j3;
            this.g.t(j3, this.E, this.G);
        }
        c6.b0 b0Var = cVar.c;
        y yVar = new y(cVar.a, cVar.k, b0Var.q(), b0Var.r(), j, j2, b0Var.k());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.p(yVar, 1, -1, null, 0, null, cVar.j, this.F);
        this.R = true;
        ((c0.a) com.google.common.base.p.s(this.u)).k(this);
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        M();
        if (!this.E.d()) {
            return 0L;
        }
        e7.n0.a aVarC = this.E.c(j);
        return l0Var.a(j, aVarC.a.a, aVarC.b.a);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public androidx.media3.exoplayer.upstream.m.c i(c cVar, long j, long j2, IOException iOException, int i) {
        c cVar2;
        androidx.media3.exoplayer.upstream.m.c cVarH;
        c6.b0 b0Var = cVar.c;
        y yVar = new y(cVar.a, cVar.k, b0Var.q(), b0Var.r(), j, j2, b0Var.k());
        long retryDelayMsFor = this.d.getRetryDelayMsFor(new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(1, -1, null, 0, null, z5.t0.F1(cVar.j), z5.t0.F1(this.F)), iOException, i));
        if (retryDelayMsFor == -9223372036854775807L) {
            cVarH = androidx.media3.exoplayer.upstream.m.g;
            cVar2 = cVar;
        } else {
            int iP = P();
            cVar2 = cVar;
            cVarH = N(cVar2, iP) ? androidx.media3.exoplayer.upstream.m.h(iP > this.Q, retryDelayMsFor) : androidx.media3.exoplayer.upstream.m.f;
        }
        boolean zC = cVarH.c();
        this.e.r(yVar, 1, -1, null, 0, null, cVar2.j, this.F, iOException, !zC);
        if (!zC) {
            this.d.onLoadTaskConcluded(cVar2.a);
        }
        return cVarH;
    }

    @Override // e7.s
    public e7.u0 d(int i, int i2) {
        return e0(new f(i, false));
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void o(c cVar, long j, long j2, int i) {
        c6.b0 b0Var = cVar.c;
        this.e.v(i == 0 ? new y(cVar.a, cVar.k, j) : new y(cVar.a, cVar.k, b0Var.q(), b0Var.r(), j, j2, b0Var.k()), 1, -1, null, 0, null, cVar.j, this.F, i);
    }

    @Override // z6.c0, z6.c1
    public long e() {
        long jQ;
        M();
        if (this.R || this.L == 0) {
            return Long.MIN_VALUE;
        }
        if (S()) {
            return this.O;
        }
        if (this.B) {
            int length = this.x.length;
            jQ = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                g gVar = this.D;
                if (gVar.b[i] && gVar.c[i] && !this.x[i].M()) {
                    jQ = Math.min(jQ, this.x[i].C());
                }
            }
        } else {
            jQ = Long.MAX_VALUE;
        }
        if (jQ == Long.MAX_VALUE) {
            jQ = Q(false);
        }
        return jQ == Long.MIN_VALUE ? this.N : jQ;
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
    }

    int f0(int i, f6.d0 d0Var, e6.f fVar, int i2) {
        if (l0()) {
            return -3;
        }
        V(i);
        int iU = this.x[i].U(d0Var, fVar, i2, this.R);
        if (iU == -3) {
            W(i);
        }
        return iU;
    }

    @Override // z6.c0, z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        if (this.R || this.o.i() || this.P) {
            return false;
        }
        if ((this.A || this.m != null) && this.L == 0) {
            return false;
        }
        boolean zG = this.q.g();
        if (this.o.j()) {
            return zG;
        }
        k0();
        return true;
    }

    public void g0() {
        if (this.A) {
            for (a1 a1Var : this.x) {
                a1Var.T();
            }
        }
        this.o.m(this);
        this.t.removeCallbacksAndMessages(null);
        this.u = null;
        this.S = true;
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return e();
    }

    int j0(int i, long j) throws Throwable {
        if (l0()) {
            return 0;
        }
        V(i);
        a1 a1Var = this.x[i];
        int iH = a1Var.H(j, this.R);
        a1Var.g0(iH);
        if (iH == 0) {
            W(i);
        }
        return iH;
    }

    @Override // e7.s
    public void k(final e7.n0 n0Var) {
        this.t.post(new Runnable() { // from class: z6.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i0(n0Var);
            }
        });
    }

    @Override // z6.c0
    public long l(long j) {
        M();
        boolean[] zArr = this.D.b;
        if (!this.E.d()) {
            j = 0;
        }
        int i = 0;
        this.J = false;
        boolean z = this.N == j;
        this.N = j;
        if (S()) {
            this.O = j;
            return j;
        }
        if (this.H == 7 || ((!this.R && !this.o.j()) || !h0(zArr, j, z))) {
            this.P = false;
            this.O = j;
            this.R = false;
            this.K = false;
            if (this.o.j()) {
                a1[] a1VarArr = this.x;
                int length = a1VarArr.length;
                while (i < length) {
                    a1VarArr[i].s();
                    i++;
                }
                this.o.f();
                return j;
            }
            this.o.g();
            a1[] a1VarArr2 = this.x;
            int length2 = a1VarArr2.length;
            while (i < length2) {
                a1VarArr2[i].X();
                i++;
            }
        }
        return j;
    }

    @Override // z6.c0
    public long m() {
        if (this.K) {
            this.K = false;
            return this.N;
        }
        if (!this.J) {
            return -9223372036854775807L;
        }
        if (!this.R && P() <= this.Q) {
            return -9223372036854775807L;
        }
        this.J = false;
        return this.N;
    }

    @Override // androidx.media3.exoplayer.upstream.m.f
    public void n() {
        for (a1 a1Var : this.x) {
            a1Var.V();
        }
        this.p.release();
    }

    @Override // e7.s
    public void p() {
        this.z = true;
        this.t.post(this.r);
    }

    @Override // z6.c0
    public l1 q() {
        M();
        return this.D.a;
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.u = aVar;
        if (this.m == null) {
            this.q.g();
            k0();
        } else {
            d(this.l, 3).g(this.m);
            i0(new e7.i0(new long[]{0}, new long[]{0}, -9223372036854775807L));
            p();
            this.O = j;
        }
    }

    @Override // z6.a1.d
    public void t(androidx.media3.common.a aVar) {
        this.t.post(this.r);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // z6.c0
    public void u() throws x5.w, IOException {
        X();
        if (this.R && !this.A) {
            throw x5.w.a("Loading finished before preparation is complete.", (Throwable) null);
        }
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        androidx.media3.exoplayer.trackselection.r rVar;
        M();
        g gVar = this.D;
        l1 l1Var = gVar.a;
        boolean[] zArr3 = gVar.c;
        int i = this.L;
        int i2 = 0;
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            b1 b1Var = b1VarArr[i3];
            if (b1Var != null && (rVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((e) b1Var).a;
                com.google.common.base.p.y(zArr3[i4]);
                this.L--;
                zArr3[i4] = false;
                b1VarArr[i3] = null;
            }
        }
        boolean z = !this.I ? j == 0 || this.C : i != 0;
        for (int i5 = 0; i5 < rVarArr.length; i5++) {
            if (b1VarArr[i5] == null && (rVar = rVarArr[i5]) != null) {
                com.google.common.base.p.y(rVar.length() == 1);
                com.google.common.base.p.y(rVar.getIndexInTrackGroup(0) == 0);
                int iD = l1Var.d(rVar.getTrackGroup());
                com.google.common.base.p.y(!zArr3[iD]);
                this.L++;
                zArr3[iD] = true;
                this.K = rVar.getSelectedFormat().u | this.K;
                b1VarArr[i5] = new e(iD);
                zArr2[i5] = true;
                if (this.k) {
                    z |= this.I;
                } else if (!z) {
                    a1 a1Var = this.x[iD];
                    z = (a1Var.F() == 0 || a1Var.b0(j, true)) ? false : true;
                }
            }
        }
        if (this.k) {
            int i10 = 0;
            while (true) {
                b[] bVarArr = this.w;
                if (i10 >= bVarArr.length) {
                    break;
                }
                bVarArr[i10].j(zArr3[i10]);
                i10++;
            }
        }
        if (this.L == 0) {
            this.P = false;
            this.J = false;
            this.K = false;
            if (this.o.j()) {
                a1[] a1VarArr = this.x;
                int length = a1VarArr.length;
                while (i2 < length) {
                    a1VarArr[i2].s();
                    i2++;
                }
                this.o.f();
            } else {
                this.R = false;
                a1[] a1VarArr2 = this.x;
                int length2 = a1VarArr2.length;
                while (i2 < length2) {
                    a1VarArr2[i2].X();
                    i2++;
                }
            }
        } else if (z) {
            j = l(j);
            while (i2 < b1VarArr.length) {
                if (b1VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.I = true;
        return j;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        if (this.C) {
            return;
        }
        M();
        if (S()) {
            return;
        }
        boolean[] zArr = this.D.c;
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            this.x[i].r(j, z, zArr[i]);
        }
    }
}
