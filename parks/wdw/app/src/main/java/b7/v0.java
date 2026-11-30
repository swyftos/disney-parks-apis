package b7;

import android.net.Uri;
import android.os.Handler;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
final class v0 implements c0, j7.s, f7.m.b<c>, f7.m.f, a1.d {
    private static final Map<String, String> V = B();
    private static final androidx.media3.common.a W = new androidx.media3.common.a.b().j0("icy").y0("application/x-icy").P();
    private boolean A;
    private boolean B;
    private boolean C;
    private g D;
    private j7.n0 E;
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
    private boolean Q;
    private int R;
    private boolean S;
    private boolean T;
    private final Uri a;
    private final j6.f b;
    private final q6.u c;
    private final f7.k d;
    private final l0.a e;
    private final q6.t.a f;
    private final d g;
    private final f7.b h;
    private final String i;
    private final long j;
    private final boolean k;
    private final int l;
    private final androidx.media3.common.a m;
    private final long n;
    private final f7.m o;
    private final q0 p;
    private final h6.j q;
    private final Runnable r;
    private final Runnable s;
    private final Handler t;
    private c0.a u;
    private w7.b v;
    private b[] w;
    private a1[] x;
    private f[] y;
    private boolean z;

    class a extends j7.b0 {
        a(j7.n0 n0Var) {
            super(n0Var);
        }

        @Override // j7.b0, j7.n0
        public long getDurationUs() {
            return v0.this.F;
        }
    }

    private static class b extends j7.c0 {
        private final a1 b;
        private final j7.o c;
        private final AtomicReference<a> d;

        enum a {
            PASS_THROUGH,
            DISCARD_AFTER_NEXT_SAMPLE_METADATA,
            DISCARDING
        }

        b(a1 a1Var) {
            super(a1Var);
            this.b = a1Var;
            this.c = new j7.o();
            this.d = new AtomicReference<>(a.PASS_THROUGH);
        }

        private j7.u0 h() {
            return this.d.get() == a.DISCARDING ? this.c : this.b;
        }

        @Override // j7.u0
        public void a(h6.c0 c0Var, int i, int i2) {
            h().a(c0Var, i, i2);
        }

        @Override // j7.u0
        public void c(long j, int i, int i2, int i3, j7.u0.a aVar) {
            h().c(j, i, i2, i3, aVar);
            if (this.d.get() == a.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
                this.b.X();
                this.d.set(a.DISCARDING);
            }
        }

        @Override // j7.u0
        public void e(h6.c0 c0Var, int i) {
            h().e(c0Var, i);
        }

        @Override // j7.u0
        public int f(e6.h hVar, int i, boolean z, int i2) throws IOException {
            return h().f(hVar, i, z, i2);
        }

        @Override // j7.u0
        public int g(e6.h hVar, int i, boolean z) throws IOException {
            return h().g(hVar, i, z);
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

    final class c implements f7.m.e, x.a {
        private final Uri b;
        private final j6.w c;
        private final q0 d;
        private final j7.s e;
        private final h6.j f;
        private volatile boolean h;
        private long j;
        private j7.u0 l;
        private boolean m;
        private final j7.m0 g = new j7.m0();
        private boolean i = true;
        private final long a = y.b();
        private j6.j k = g(0, null);

        public c(Uri uri, j6.f fVar, q0 q0Var, j7.s sVar, h6.j jVar) {
            this.b = uri;
            this.c = new j6.w(fVar);
            this.d = q0Var;
            this.e = sVar;
            this.f = jVar;
        }

        private j6.j g(long j, String str) {
            com.google.common.collect.a1 a1VarC = v0.V;
            if (str != null && !str.startsWith("W/")) {
                a1VarC = com.google.common.collect.a1.b().j(a1VarC).g("If-Range", str).c();
            }
            return new j6.j.b().i(this.b).h(j).f(v0.this.i).b(6).e(a1VarC).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(long j, long j2) {
            this.g.a = j;
            this.j = j2;
            this.i = true;
            this.m = false;
        }

        @Override // b7.x.a
        public void a(h6.c0 c0Var) {
            long jMax = !this.m ? this.j : Math.max(v0.this.D(true), this.j);
            int iA = c0Var.a();
            j7.u0 u0Var = (j7.u0) com.google.common.base.s.s(this.l);
            u0Var.e(c0Var, iA);
            u0Var.c(jMax, 1, iA, 0, null);
            this.m = true;
        }

        @Override // f7.m.e
        public void cancelLoad() {
            this.h = true;
        }

        @Override // f7.m.e
        public void load() throws IOException {
            int iA = 0;
            String str = null;
            while (iA == 0 && !this.h) {
                try {
                    long j = this.g.a;
                    j6.j jVarG = g(j, str);
                    this.k = jVarG;
                    long jB = this.c.b(jVarG);
                    if (this.h) {
                        if (iA != 1 && this.d.getCurrentInputPosition() != -1) {
                            this.g.a = this.d.getCurrentInputPosition();
                        }
                        j6.i.a(this.c);
                        return;
                    }
                    List<String> list = this.c.getResponseHeaders().get("ETag");
                    str = (list == null || list.isEmpty()) ? null : list.get(0);
                    if (jB != -1) {
                        jB += j;
                        v0.this.M();
                    }
                    long j2 = jB;
                    v0.this.v = w7.b.b(this.c.getResponseHeaders());
                    e6.h xVar = this.c;
                    if (v0.this.v != null && v0.this.v.f != -1) {
                        xVar = new x(this.c, v0.this.v.f, this);
                        j7.u0 u0VarE = v0.this.E();
                        this.l = u0VarE;
                        u0VarE.d(v0.W);
                    }
                    this.d.b(xVar, this.b, this.c.getResponseHeaders(), j, j2, this.e);
                    if (v0.this.v != null) {
                        this.d.disableSeekingOnMp3Streams();
                    }
                    if (this.i) {
                        this.d.seek(j, this.j);
                        this.i = false;
                    }
                    while (iA == 0 && !this.h) {
                        try {
                            this.f.a();
                            iA = this.d.a(this.g);
                            long currentInputPosition = this.d.getCurrentInputPosition();
                            if (currentInputPosition > v0.this.j + j) {
                                this.f.d();
                                v0.this.t.post(v0.this.s);
                                j = currentInputPosition;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iA == 1) {
                        iA = 0;
                    } else if (this.d.getCurrentInputPosition() != -1) {
                        this.g.a = this.d.getCurrentInputPosition();
                    }
                    j6.i.a(this.c);
                } catch (Throwable th2) {
                    if (iA != 1 && this.d.getCurrentInputPosition() != -1) {
                        this.g.a = this.d.getCurrentInputPosition();
                    }
                    j6.i.a(this.c);
                    throw th2;
                }
            }
        }
    }

    interface d {
        void g(long j, j7.n0 n0Var, boolean z);
    }

    private final class e implements b1 {
        private final int a;

        public e(int i) {
            this.a = i;
        }

        @Override // b7.b1
        public int e(l6.y yVar, k6.f fVar, int i) {
            return v0.this.S(this.a, yVar, fVar, i);
        }

        @Override // b7.b1
        public boolean isReady() {
            return v0.this.G(this.a);
        }

        @Override // b7.b1
        public void maybeThrowError() throws IOException {
            v0.this.L(this.a);
        }

        @Override // b7.b1
        public int skipData(long j) {
            return v0.this.W(this.a, j);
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

    public v0(Uri uri, j6.f fVar, q0 q0Var, q6.u uVar, q6.t.a aVar, f7.k kVar, l0.a aVar2, d dVar, f7.b bVar, String str, int i, boolean z, int i2, androidx.media3.common.a aVar3, long j, g7.a aVar4) {
        this.a = uri;
        this.b = fVar;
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
        this.o = aVar4 != null ? new f7.m(aVar4) : new f7.m("ProgressiveMediaPeriod");
        this.p = q0Var;
        this.n = j;
        this.q = new h6.j();
        this.r = new Runnable() { // from class: b7.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.H();
            }
        };
        this.s = new Runnable() { // from class: b7.t0
            @Override // java.lang.Runnable
            public final void run() {
                v0.k(this.a);
            }
        };
        this.t = h6.q0.z();
        this.y = new f[0];
        this.x = new a1[0];
        this.w = new b[0];
        this.O = -9223372036854775807L;
        this.H = 1;
    }

    private boolean A(c cVar, int i) {
        j7.n0 n0Var;
        if (this.M || !((n0Var = this.E) == null || n0Var.getDurationUs() == -9223372036854775807L)) {
            this.R = i;
            return true;
        }
        if (this.A && !Y()) {
            this.Q = true;
            return false;
        }
        this.J = this.A;
        this.N = 0L;
        this.R = 0;
        for (a1 a1Var : this.x) {
            a1Var.X();
        }
        cVar.h(0L, 0L);
        return true;
    }

    private static Map<String, String> B() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int C() {
        int iJ = 0;
        for (a1 a1Var : this.x) {
            iJ += a1Var.J();
        }
        return iJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long D(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.x.length; i++) {
            if (z || ((g) com.google.common.base.s.s(this.D)).c[i]) {
                jMax = Math.max(jMax, this.x[i].C());
            }
        }
        return jMax;
    }

    private boolean F() {
        return this.O != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        if (this.T || this.A || !this.z || this.E == null) {
            return;
        }
        for (a1 a1Var : this.x) {
            if (a1Var.I() == null) {
                return;
            }
        }
        this.q.d();
        int length = this.x.length;
        e6.e0[] e0VarArr = new e6.e0[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            androidx.media3.common.a aVarP = (androidx.media3.common.a) com.google.common.base.s.s(this.x[i].I());
            String str = aVarP.o;
            boolean zO = e6.v.o(str);
            boolean z = zO || e6.v.t(str);
            zArr[i] = z;
            this.B = z | this.B;
            this.C = this.n != -9223372036854775807L && length == 1 && e6.v.q(str);
            w7.b bVar = this.v;
            if (bVar != null) {
                if (zO || this.y[i].b) {
                    e6.u uVar = aVarP.l;
                    aVarP = aVarP.b().r0(uVar == null ? new e6.u(bVar) : uVar.a(bVar)).P();
                }
                if (zO && aVarP.h == -1 && aVarP.i == -1 && bVar.a != -1) {
                    aVarP = aVarP.b().S(bVar.a).P();
                }
            }
            androidx.media3.common.a aVarC = aVarP.c(this.c.b(aVarP));
            e0VarArr[i] = new e6.e0(Integer.toString(i), aVarC);
            this.K = aVarC.u | this.K;
        }
        this.D = new g(new l1(e0VarArr), zArr);
        if (this.C && this.F == -9223372036854775807L) {
            this.F = this.n;
            this.E = new a(this.E);
        }
        this.g.g(this.F, this.E, this.G);
        this.A = true;
        ((c0.a) com.google.common.base.s.s(this.u)).f(this);
    }

    private void I(int i) {
        z();
        g gVar = this.D;
        boolean[] zArr = gVar.d;
        if (zArr[i]) {
            return;
        }
        androidx.media3.common.a aVarA = gVar.a.b(i).a(0);
        this.e.j(e6.v.k(aVarA.o), aVarA, 0, null, this.N);
        zArr[i] = true;
    }

    private void J(int i) {
        z();
        if (this.Q) {
            if (!this.B || this.D.b[i]) {
                if (this.x[i].N(false)) {
                    return;
                }
                this.O = 0L;
                this.Q = false;
                this.J = true;
                this.N = 0L;
                this.R = 0;
                for (a1 a1Var : this.x) {
                    a1Var.X();
                }
                ((c0.a) com.google.common.base.s.s(this.u)).d(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        this.t.post(new Runnable() { // from class: b7.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.M = true;
            }
        });
    }

    private j7.u0 R(f fVar) {
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            if (fVar.equals(this.y[i])) {
                return this.x[i];
            }
        }
        if (this.z) {
            h6.t.h("ProgressiveMediaPeriod", "Extractor added new track (id=" + fVar.a + ") after finishing tracks.");
            return new j7.o();
        }
        a1 a1VarL = a1.l(this.h, this.c, this.f);
        b bVar = new b(a1VarL);
        a1VarL.f0(this);
        int i2 = length + 1;
        f[] fVarArr = (f[]) Arrays.copyOf(this.y, i2);
        fVarArr[length] = fVar;
        this.y = (f[]) h6.q0.j(fVarArr);
        a1[] a1VarArr = (a1[]) Arrays.copyOf(this.x, i2);
        a1VarArr[length] = a1VarL;
        this.x = (a1[]) h6.q0.j(a1VarArr);
        b[] bVarArr = (b[]) Arrays.copyOf(this.w, i2);
        bVarArr[length] = bVar;
        this.w = (b[]) h6.q0.j(bVarArr);
        return bVar;
    }

    private boolean U(boolean[] zArr, long j, boolean z) {
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            a1 a1Var = this.x[i];
            if (this.w[i].i() && (a1Var.F() != 0 || !z)) {
                if (!(this.C ? a1Var.a0(a1Var.A()) : a1Var.b0(j, this.S)) && (zArr[i] || !this.B)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(j7.n0 n0Var) {
        this.E = this.v == null ? n0Var : new j7.n0.b(-9223372036854775807L);
        this.F = n0Var.getDurationUs();
        boolean z = !this.M && n0Var.getDurationUs() == -9223372036854775807L;
        this.G = z;
        this.H = z ? 7 : 1;
        if (this.A) {
            this.g.g(this.F, n0Var, z);
        } else {
            H();
        }
    }

    private void X() {
        c cVar = new c(this.a, this.b, this.p, this, this.q);
        if (this.A) {
            com.google.common.base.s.y(F());
            long j = this.F;
            if (j != -9223372036854775807L && this.O > j) {
                this.S = true;
                this.O = -9223372036854775807L;
                return;
            }
            cVar.h(((j7.n0) com.google.common.base.s.s(this.E)).getSeekPoints(this.O).a.b, this.O);
            for (a1 a1Var : this.x) {
                a1Var.d0(this.O);
            }
            this.O = -9223372036854775807L;
        }
        this.R = C();
        this.o.m(cVar, this, this.d.getMinimumLoadableRetryCount(this.H));
    }

    private boolean Y() {
        return this.J || F();
    }

    public static /* synthetic */ void k(v0 v0Var) {
        if (v0Var.T) {
            return;
        }
        ((c0.a) com.google.common.base.s.s(v0Var.u)).d(v0Var);
    }

    private void z() {
        com.google.common.base.s.y(this.A);
        com.google.common.base.s.s(this.D);
        com.google.common.base.s.s(this.E);
    }

    j7.u0 E() {
        return R(new f(0, true));
    }

    boolean G(int i) {
        return !Y() && this.x[i].N(this.S);
    }

    void K() throws IOException {
        this.o.j(this.d.getMinimumLoadableRetryCount(this.H));
    }

    void L(int i) throws IOException {
        this.x[i].P();
        K();
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void f(c cVar, long j, long j2, boolean z) {
        j6.w wVar = cVar.c;
        y yVar = new y(cVar.a, cVar.k, wVar.f(), wVar.g(), j, j2, wVar.d());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.m(yVar, 1, -1, null, 0, null, cVar.j, this.F);
        if (z) {
            return;
        }
        for (a1 a1Var : this.x) {
            a1Var.X();
        }
        if (this.L > 0) {
            ((c0.a) com.google.common.base.s.s(this.u)).d(this);
        }
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void n(c cVar, long j, long j2) {
        if (this.F == -9223372036854775807L && this.E != null) {
            long jD = D(true);
            long j3 = jD == Long.MIN_VALUE ? 0L : jD + ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT;
            this.F = j3;
            this.g.g(j3, this.E, this.G);
        }
        j6.w wVar = cVar.c;
        y yVar = new y(cVar.a, cVar.k, wVar.f(), wVar.g(), j, j2, wVar.d());
        this.d.onLoadTaskConcluded(cVar.a);
        this.e.p(yVar, 1, -1, null, 0, null, cVar.j, this.F);
        this.S = true;
        ((c0.a) com.google.common.base.s.s(this.u)).d(this);
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public f7.m.c d(c cVar, long j, long j2, IOException iOException, int i) {
        c cVar2;
        f7.m.c cVarG;
        j6.w wVar = cVar.c;
        y yVar = new y(cVar.a, cVar.k, wVar.f(), wVar.g(), j, j2, wVar.d());
        long jB = this.d.b(new f7.k.c(yVar, new b0(1, -1, null, 0, null, h6.q0.A1(cVar.j), h6.q0.A1(this.F)), iOException, i));
        if (jB == -9223372036854775807L) {
            cVarG = f7.m.g;
            cVar2 = cVar;
        } else {
            int iC = C();
            cVar2 = cVar;
            cVarG = A(cVar2, iC) ? f7.m.g(iC > this.R, jB) : f7.m.f;
        }
        boolean zC = cVarG.c();
        this.e.r(yVar, 1, -1, null, 0, null, cVar2.j, this.F, iOException, !zC);
        if (!zC) {
            this.d.onLoadTaskConcluded(cVar2.a);
        }
        return cVarG;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void l(c cVar, long j, long j2, int i) {
        j6.w wVar = cVar.c;
        this.e.v(i == 0 ? new y(cVar.a, cVar.k, j) : new y(cVar.a, cVar.k, wVar.f(), wVar.g(), j, j2, wVar.d()), 1, -1, null, 0, null, cVar.j, this.F, i);
    }

    int S(int i, l6.y yVar, k6.f fVar, int i2) {
        if (Y()) {
            return -3;
        }
        I(i);
        int iU = this.x[i].U(yVar, fVar, i2, this.S);
        if (iU == -3) {
            J(i);
        }
        return iU;
    }

    public void T() {
        if (this.A) {
            for (a1 a1Var : this.x) {
                a1Var.T();
            }
        }
        this.o.l(this);
        this.t.removeCallbacksAndMessages(null);
        this.u = null;
        this.T = true;
    }

    int W(int i, long j) throws Throwable {
        if (Y()) {
            return 0;
        }
        I(i);
        a1 a1Var = this.x[i];
        int iH = a1Var.H(j, this.S);
        a1Var.g0(iH);
        if (iH == 0) {
            J(i);
        }
        return iH;
    }

    @Override // b7.c0
    public long a(long j, l6.f0 f0Var) {
        z();
        if (!this.E.isSeekable()) {
            return 0L;
        }
        j7.n0.a seekPoints = this.E.getSeekPoints(j);
        return f0Var.a(j, seekPoints.a.a, seekPoints.b.a);
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        if (this.S || this.o.h() || this.Q) {
            return false;
        }
        if ((this.A || this.m != null) && this.L == 0) {
            return false;
        }
        boolean zF = this.q.f();
        if (this.o.i()) {
            return zF;
        }
        X();
        return true;
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.u = aVar;
        if (this.m == null) {
            this.q.f();
            X();
        } else {
            track(this.l, 3).d(this.m);
            V(new j7.i0(new long[]{0}, new long[]{0}, -9223372036854775807L));
            endTracks();
            this.O = j;
        }
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        if (this.C) {
            return;
        }
        z();
        if (F()) {
            return;
        }
        boolean[] zArr = this.D.c;
        int length = this.x.length;
        for (int i = 0; i < length; i++) {
            this.x[i].r(j, z, zArr[i]);
        }
    }

    @Override // j7.s
    public void e(final j7.n0 n0Var) {
        this.t.post(new Runnable() { // from class: b7.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.V(n0Var);
            }
        });
    }

    @Override // j7.s
    public void endTracks() {
        this.z = true;
        this.t.post(this.r);
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        e7.r rVar;
        z();
        g gVar = this.D;
        l1 l1Var = gVar.a;
        boolean[] zArr3 = gVar.c;
        int i = this.L;
        int i2 = 0;
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            b1 b1Var = b1VarArr[i3];
            if (b1Var != null && (rVarArr[i3] == null || !zArr[i3])) {
                int i4 = ((e) b1Var).a;
                com.google.common.base.s.y(zArr3[i4]);
                this.L--;
                zArr3[i4] = false;
                b1VarArr[i3] = null;
            }
        }
        boolean z = !this.I ? j == 0 || this.C : i != 0;
        for (int i5 = 0; i5 < rVarArr.length; i5++) {
            if (b1VarArr[i5] == null && (rVar = rVarArr[i5]) != null) {
                com.google.common.base.s.y(rVar.length() == 1);
                com.google.common.base.s.y(rVar.getIndexInTrackGroup(0) == 0);
                int iD = l1Var.d(rVar.getTrackGroup());
                com.google.common.base.s.y(!zArr3[iD]);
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
            this.Q = false;
            this.J = false;
            this.K = false;
            if (this.o.i()) {
                a1[] a1VarArr = this.x;
                int length = a1VarArr.length;
                while (i2 < length) {
                    a1VarArr[i2].s();
                    i2++;
                }
                this.o.e();
            } else {
                this.S = false;
                a1[] a1VarArr2 = this.x;
                int length2 = a1VarArr2.length;
                while (i2 < length2) {
                    a1VarArr2[i2].X();
                    i2++;
                }
            }
        } else if (z) {
            j = seekToUs(j);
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

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        long jD;
        z();
        if (this.S || this.L == 0) {
            return Long.MIN_VALUE;
        }
        if (F()) {
            return this.O;
        }
        if (this.B) {
            int length = this.x.length;
            jD = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                g gVar = this.D;
                if (gVar.b[i] && gVar.c[i] && !this.x[i].M()) {
                    jD = Math.min(jD, this.x[i].C());
                }
            }
        } else {
            jD = Long.MAX_VALUE;
        }
        if (jD == Long.MAX_VALUE) {
            jD = D(false);
        }
        return jD == Long.MIN_VALUE ? this.N : jD;
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        z();
        return this.D.a;
    }

    @Override // b7.a1.d
    public void h(androidx.media3.common.a aVar) {
        this.t.post(this.r);
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.o.i() && this.q.e();
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        K();
        if (this.S && !this.A) {
            throw e6.w.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // f7.m.f
    public void onLoaderReleased() {
        for (a1 a1Var : this.x) {
            a1Var.V();
        }
        this.p.release();
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        if (this.K) {
            this.K = false;
            return this.N;
        }
        if (!this.J) {
            return -9223372036854775807L;
        }
        if (!this.S && C() <= this.R) {
            return -9223372036854775807L;
        }
        this.J = false;
        return this.N;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        z();
        boolean[] zArr = this.D.b;
        if (!this.E.isSeekable()) {
            j = 0;
        }
        int i = 0;
        this.J = false;
        boolean z = this.N == j;
        this.N = j;
        if (F()) {
            this.O = j;
            return j;
        }
        if (this.H == 7 || ((!this.S && !this.o.i()) || !U(zArr, j, z))) {
            this.Q = false;
            this.O = j;
            this.S = false;
            this.K = false;
            if (this.o.i()) {
                a1[] a1VarArr = this.x;
                int length = a1VarArr.length;
                while (i < length) {
                    a1VarArr[i].s();
                    i++;
                }
                this.o.e();
                return j;
            }
            this.o.f();
            a1[] a1VarArr2 = this.x;
            int length2 = a1VarArr2.length;
            while (i < length2) {
                a1VarArr2[i].X();
                i++;
            }
        }
        return j;
    }

    @Override // j7.s
    public j7.u0 track(int i, int i2) {
        return R(new f(i, false));
    }
}
