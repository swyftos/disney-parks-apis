package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$NetworkRequestMetric;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i1 implements Handler.Callback, b7.c0.a, e7.x.a, d2.d, androidx.media3.exoplayer.e.a, f2.a, f6.g.a, h7.t {
    private static final long y0 = h6.q0.A1(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT);
    private final boolean A;
    private final f6.g B;
    private final boolean C;
    private l6.d0 D;
    private l6.d0 F;
    private boolean G;
    private boolean H;
    private h I;
    private int J;
    private e2 K;
    private e L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean Q;
    private boolean S;
    private int T;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private int Z;
    private final j2[] a;
    private final i2[] b;
    private final boolean[] c;
    private final e7.x d;
    private final e7.y e;
    private final j1 f;
    private final f7.d g;
    private final h6.p h;
    private h h0;
    private final l6.z i;
    private final Looper j;
    private final e6.d0.c k;
    private final e6.d0.b l;
    private final long m;
    private long m0;
    private final boolean n;
    private long n0;
    private final androidx.media3.exoplayer.e o;
    private int o0;
    private final ArrayList<d> p;
    private boolean p0;
    private final h6.g q;
    private m q0;
    private final f r;
    private long r0;
    private final o1 s;
    private final d2 t;
    private ExoPlayer.c t0;
    private final l6.x u;
    private final long v;
    private final m6.k2 w;
    private boolean w0;
    private final boolean x;
    private final m6.a y;
    private final h6.p z;
    private long v0 = -9223372036854775807L;
    private float x0 = 1.0f;
    private l6.c0 E = l6.c0.j;
    private long s0 = -9223372036854775807L;
    private long R = -9223372036854775807L;
    private e6.d0 u0 = e6.d0.a;

    class a implements h2.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.h2.a
        public void a() {
            i1.this.X = true;
        }

        @Override // androidx.media3.exoplayer.h2.a
        public void onWakeup() {
            if (i1.this.c0() || i1.this.Y) {
                i1.this.h.sendEmptyMessage(2);
            }
        }
    }

    private static final class b {
        private final List<d2.c> a;
        private final b7.d1 b;
        private final int c;
        private final long d;

        /* synthetic */ b(List list, b7.d1 d1Var, int i, long j, a aVar) {
            this(list, d1Var, i, j);
        }

        private b(List<d2.c> list, b7.d1 d1Var, int i, long j) {
            this.a = list;
            this.b = d1Var;
            this.c = i;
            this.d = j;
        }
    }

    private static class c {
        public final int a;
        public final int b;
        public final int c;
        public final b7.d1 d;
    }

    private static final class d implements Comparable<d> {
        public final f2 a;
        public int b;
        public long c;
        public Object d;

        public d(f2 f2Var) {
            this.a = f2Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.d;
            if ((obj == null) != (dVar.d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.b - dVar.b;
            return i != 0 ? i : Long.compare(this.c, dVar.c);
        }

        public void c(int i, long j, Object obj) {
            this.b = i;
            this.c = j;
            this.d = obj;
        }
    }

    public static final class e {
        private boolean a;
        public e2 b;
        public int c;
        public boolean d;
        public int e;

        public e(e2 e2Var) {
            this.b = e2Var;
        }

        public void b(int i) {
            this.a |= i > 0;
            this.c += i;
        }

        public void c(e2 e2Var) {
            this.a |= this.b != e2Var;
            this.b = e2Var;
        }

        public void d(int i) {
            if (this.d && this.e != 5) {
                com.google.common.base.s.d(i == 5);
                return;
            }
            this.a = true;
            this.d = true;
            this.e = i;
        }
    }

    public interface f {
        void a(e eVar);
    }

    private static final class g {
        public final b7.d0.b a;
        public final long b;
        public final long c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public g(b7.d0.b bVar, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.a = bVar;
            this.b = j;
            this.c = j2;
            this.d = z;
            this.e = z2;
            this.f = z3;
        }
    }

    private static final class h {
        public final e6.d0 a;
        public final int b;
        public final long c;

        public h(e6.d0 d0Var, int i, long j) {
            this.a = d0Var;
            this.b = i;
            this.c = j;
        }
    }

    public i1(Context context, h2[] h2VarArr, h2[] h2VarArr2, e7.x xVar, e7.y yVar, j1 j1Var, f7.d dVar, int i, boolean z, m6.a aVar, l6.d0 d0Var, l6.x xVar2, long j, boolean z2, boolean z3, Looper looper, h6.g gVar, f fVar, m6.k2 k2Var, l6.z zVar, ExoPlayer.c cVar, final h7.t tVar, boolean z4) {
        this.r = fVar;
        this.d = xVar;
        this.e = yVar;
        this.f = j1Var;
        this.g = dVar;
        this.T = i;
        this.V = z;
        this.D = d0Var;
        this.u = xVar2;
        this.v = j;
        this.r0 = j;
        this.N = z2;
        this.x = z3;
        this.q = gVar;
        this.w = k2Var;
        this.t0 = cVar;
        this.y = aVar;
        this.C = z4;
        this.m = j1Var.d(k2Var);
        this.n = j1Var.k(k2Var);
        e2 e2VarK = e2.k(yVar);
        this.K = e2VarK;
        this.L = new e(e2VarK);
        this.b = new i2[h2VarArr.length];
        this.c = new boolean[h2VarArr.length];
        i2.a aVarD = xVar.d();
        this.a = new j2[h2VarArr.length];
        boolean z10 = false;
        for (int i2 = 0; i2 < h2VarArr.length; i2++) {
            h2VarArr[i2].w(i2, k2Var, gVar);
            this.b[i2] = h2VarArr[i2].getCapabilities();
            if (aVarD != null) {
                this.b[i2].v(aVarD);
            }
            h2 h2Var = h2VarArr2[i2];
            if (h2Var != null) {
                h2Var.w(i2, k2Var, gVar);
                z10 = true;
            }
            this.a[i2] = new j2(h2VarArr[i2], h2VarArr2[i2], i2);
        }
        this.A = z10;
        this.o = new androidx.media3.exoplayer.e(this, gVar);
        this.p = new ArrayList<>();
        this.k = new e6.d0.c();
        this.l = new e6.d0.b();
        xVar.e(this, dVar);
        this.p0 = true;
        h6.p pVarCreateHandler = gVar.createHandler(looper, null);
        this.z = pVarCreateHandler;
        this.s = new o1(aVar, pVarCreateHandler, new l1.a() { // from class: androidx.media3.exoplayer.f1
            @Override // androidx.media3.exoplayer.l1.a
            public final l1 a(m1 m1Var, long j2) {
                return this.a.u(m1Var, j2);
            }
        }, cVar);
        this.t = new d2(this, aVar, pVarCreateHandler, k2Var);
        l6.z zVar2 = zVar == null ? new l6.z() : zVar;
        this.i = zVar2;
        Looper looperA = zVar2.a();
        this.j = looperA;
        h6.p pVarCreateHandler2 = gVar.createHandler(looperA, this);
        this.h = pVarCreateHandler2;
        this.B = new f6.g(context, looperA, this);
        pVarCreateHandler2.obtainMessage(35, new h7.t() { // from class: androidx.media3.exoplayer.g1
            @Override // h7.t
            public final void c(long j2, long j3, androidx.media3.common.a aVar2, MediaFormat mediaFormat) {
                i1.j(this.a, tVar, j2, j3, aVar2, mediaFormat);
            }
        }).sendToTarget();
    }

    private void A(l1 l1Var, int i, boolean z, long j) throws m {
        j2 j2Var = this.a[i];
        if (j2Var.y()) {
            return;
        }
        boolean z2 = l1Var == this.s.u();
        e7.y yVarP = l1Var.p();
        l6.a0 a0Var = yVarP.b[i];
        e7.r rVar = yVarP.c[i];
        boolean z3 = K1() && this.K.e == 3;
        boolean z4 = !z && z3;
        this.Z++;
        j2Var.e(a0Var, rVar, l1Var.c[i], this.m0, z4, z2, j, l1Var.m(), l1Var.h.a, this.o);
        j2Var.n(11, new a(), l1Var);
        if (z3 && z2) {
            j2Var.W();
        }
    }

    private void A0(boolean z) {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (e7.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onPlayWhenReadyChanged(z);
                }
            }
        }
    }

    private void A1(boolean z) throws m {
        this.V = z;
        int iY = this.s.Y(this.K.a, z);
        if ((iY & 1) != 0) {
            X0(true);
        } else if ((iY & 2) != 0) {
            w();
        }
        U(false);
    }

    private void B() throws m {
        C(new boolean[this.a.length], this.s.y().n());
    }

    private void B0() {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (e7.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onRebuffer();
                }
            }
        }
    }

    private void B1(b7.d1 d1Var) throws Throwable {
        this.L.b(1);
        W(this.t.D(d1Var), false);
    }

    private void C(boolean[] zArr, long j) throws m {
        i1 i1Var;
        long j2;
        l1 l1VarY = this.s.y();
        e7.y yVarP = l1VarY.p();
        for (int i = 0; i < this.a.length; i++) {
            if (!yVarP.c(i)) {
                this.a[i].L();
            }
        }
        int i2 = 0;
        while (i2 < this.a.length) {
            if (!yVarP.c(i2) || this.a[i2].x(l1VarY)) {
                i1Var = this;
                j2 = j;
            } else {
                i1Var = this;
                j2 = j;
                i1Var.A(l1VarY, i2, zArr[i2], j2);
            }
            i2++;
            this = i1Var;
            j = j2;
        }
    }

    private void C1(int i) {
        e2 e2Var = this.K;
        if (e2Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && e2Var.p) {
                this.K = e2Var.i(false);
            }
            this.K = this.K.h(i);
        }
    }

    private void D1(h7.t tVar) throws m {
        for (j2 j2Var : this.a) {
            j2Var.T(tVar);
        }
    }

    private com.google.common.collect.v0<e6.u> E(e7.r[] rVarArr) {
        com.google.common.collect.v0.a aVar = new com.google.common.collect.v0.a();
        boolean z = false;
        for (e7.r rVar : rVarArr) {
            if (rVar != null) {
                e6.u uVar = rVar.getFormat(0).l;
                if (uVar == null) {
                    aVar.i(new e6.u(new e6.u.a[0]));
                } else {
                    aVar.i(uVar);
                    z = true;
                }
            }
        }
        return z ? aVar.m() : com.google.common.collect.v0.y();
    }

    private void E0() throws m {
        this.L.b(1);
        M0(false, false, false, true);
        this.f.e(this.w);
        C1(this.K.a.q() ? 4 : 2);
        X1();
        this.t.w(this.g.getTransferListener());
        this.h.sendEmptyMessage(2);
    }

    private long F() {
        e2 e2Var = this.K;
        return I(e2Var.a, e2Var.b.a, e2Var.s);
    }

    private void F1(Object obj, h6.j jVar) throws m {
        for (j2 j2Var : this.a) {
            j2Var.U(obj);
        }
        int i = this.K.e;
        if (i == 3 || i == 2) {
            this.h.sendEmptyMessage(2);
        }
        if (jVar != null) {
            jVar.f();
        }
    }

    private long G(l1 l1Var) {
        com.google.common.base.s.y(l1Var.f);
        return (long) ((l1Var.n() - this.m0) / this.o.getPlaybackParameters().a);
    }

    private void G0(h6.j jVar) {
        try {
            M0(true, false, true, false);
            H0();
            this.f.h(this.w);
            this.B.h();
            this.d.j();
            C1(1);
        } finally {
            this.h.removeCallbacksAndMessages(null);
            this.i.b();
            jVar.f();
        }
    }

    private long H() {
        long jMin = this.K.e == 3 ? 1000L : y0;
        for (j2 j2Var : this.a) {
            jMin = Math.min(jMin, h6.q0.A1(j2Var.j(this.m0, this.n0)));
        }
        if (!this.K.n()) {
            return jMin;
        }
        l1 l1VarK = this.s.u() != null ? this.s.u().k() : null;
        return (l1VarK == null || ((float) this.m0) + (((float) h6.q0.U0(jMin)) * this.K.o.a) < ((float) l1VarK.n())) ? jMin : Math.min(jMin, y0);
    }

    private void H0() {
        for (int i = 0; i < this.a.length; i++) {
            this.b[i].l();
            this.a[i].H();
        }
    }

    private void H1(float f2) throws m {
        this.x0 = f2;
        float f3 = f2 * this.B.f();
        for (j2 j2Var : this.a) {
            j2Var.V(f3);
        }
    }

    private long I(e6.d0 d0Var, Object obj, long j) {
        d0Var.n(d0Var.h(obj, this.l).c, this.k);
        e6.d0.c cVar = this.k;
        if (cVar.f != -9223372036854775807L && cVar.f()) {
            e6.d0.c cVar2 = this.k;
            if (cVar2.i) {
                return h6.q0.U0(cVar2.a() - this.k.f) - (j + this.l.o());
            }
        }
        return -9223372036854775807L;
    }

    private void I0(int i, int i2, b7.d1 d1Var) throws Throwable {
        this.L.b(1);
        W(this.t.A(i, i2, d1Var), false);
    }

    private boolean I1() {
        l1 l1VarU;
        l1 l1VarK;
        return K1() && !this.O && (l1VarU = this.s.u()) != null && (l1VarK = l1VarU.k()) != null && this.m0 >= l1VarK.n() && l1VarK.i;
    }

    private long J(l1 l1Var) {
        if (l1Var == null) {
            return 0L;
        }
        long jM = l1Var.m();
        if (!l1Var.f) {
            return jM;
        }
        int i = 0;
        while (true) {
            j2[] j2VarArr = this.a;
            if (i >= j2VarArr.length) {
                return jM;
            }
            if (j2VarArr[i].x(l1Var)) {
                long jK = this.a[i].k(l1Var);
                if (jK == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(jK, jM);
            }
            i++;
        }
    }

    private boolean J1() {
        if (!e0(this.s.n())) {
            return false;
        }
        l1 l1VarN = this.s.n();
        long jP = P(l1VarN.l());
        j1.a aVar = new j1.a(this.w, this.K.a, l1VarN.h.a, l1VarN == this.s.u() ? l1VarN.C(this.m0) : l1VarN.C(this.m0) - l1VarN.h.b, jP, this.o.getPlaybackParameters().a, this.K.l, this.Q, N1(this.K.a, l1VarN.h.a) ? this.u.getTargetLiveOffsetUs() : -9223372036854775807L, this.R);
        boolean zC = this.f.c(aVar);
        l1 l1VarU = this.s.u();
        if (zC || !l1VarU.f || jP >= 500000 || (this.m <= 0 && !this.n)) {
            return zC;
        }
        l1VarU.a.discardBuffer(this.K.s, false);
        return this.f.c(aVar);
    }

    private Pair<b7.d0.b, Long> K(e6.d0 d0Var) {
        if (d0Var.q()) {
            return Pair.create(e2.l(), 0L);
        }
        Pair<Object, Long> pairJ = d0Var.j(this.k, this.l, d0Var.a(this.V), -9223372036854775807L);
        b7.d0.b bVarQ = this.s.Q(d0Var, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (bVarQ.b()) {
            d0Var.h(bVarQ.a, this.l);
            jLongValue = bVarQ.c == this.l.l(bVarQ.b) ? this.l.g() : 0L;
        }
        return Pair.create(bVarQ, Long.valueOf(jLongValue));
    }

    private void K0() throws m {
        float f2 = this.o.getPlaybackParameters().a;
        l1 l1VarY = this.s.y();
        e7.y yVar = null;
        boolean z = true;
        for (l1 l1VarU = this.s.u(); l1VarU != null && l1VarU.f; l1VarU = l1VarU.k()) {
            e2 e2Var = this.K;
            e7.y yVarZ = l1VarU.z(f2, e2Var.a, e2Var.l);
            if (l1VarU == this.s.u()) {
                yVar = yVarZ;
            }
            if (!yVarZ.a(l1VarU.p())) {
                if (z) {
                    l1 l1VarU2 = this.s.u();
                    boolean z2 = (this.s.N(l1VarU2) & 1) != 0;
                    boolean[] zArr = new boolean[this.a.length];
                    long jB = l1VarU2.b((e7.y) com.google.common.base.s.s(yVar), this.K.s, z2, zArr);
                    e2 e2Var2 = this.K;
                    boolean z3 = (e2Var2.e == 4 || jB == e2Var2.s) ? false : true;
                    e2 e2Var3 = this.K;
                    this.K = a0(e2Var3.b, jB, e2Var3.c, e2Var3.d, z3, 5);
                    if (z3) {
                        O0(jB, true);
                    }
                    w();
                    boolean[] zArr2 = new boolean[this.a.length];
                    int i = 0;
                    while (true) {
                        j2[] j2VarArr = this.a;
                        if (i >= j2VarArr.length) {
                            break;
                        }
                        int iH = j2VarArr[i].h();
                        zArr2[i] = this.a[i].y();
                        this.a[i].B(l1VarU2.c[i], this.o, this.m0, zArr[i]);
                        if (iH - this.a[i].h() > 0) {
                            o0(i, false);
                        }
                        this.Z -= iH - this.a[i].h();
                        i++;
                    }
                    C(zArr2, this.m0);
                    l1VarU2.i = true;
                } else {
                    this.s.N(l1VarU);
                    if (l1VarU.f) {
                        long jMax = Math.max(l1VarU.h.b, l1VarU.C(this.m0));
                        if (this.A && s() && this.s.x() == l1VarU) {
                            w();
                        }
                        l1VarU.a(yVarZ, jMax, false);
                    }
                }
                U(true);
                if (this.K.e != 4) {
                    i0();
                    a2();
                    this.h.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (l1VarU == l1VarY) {
                z = false;
            }
        }
    }

    private boolean K1() {
        e2 e2Var = this.K;
        return e2Var.l && e2Var.n == 0;
    }

    private void L0() throws m {
        K0();
        X0(true);
    }

    private boolean L1(l1 l1Var, long j) {
        if (!this.K.a.q() && l1Var.h.a.equals(this.K.b)) {
            long jD = l1Var.D(j);
            boolean Z = true;
            for (j2 j2Var : this.a) {
                if (j2Var.y()) {
                    Z &= j2Var.Z(l1Var, jD);
                }
            }
            if (!Z) {
                return false;
            }
            b7.c0 c0Var = l1Var.a;
            long j2 = this.K.s;
            l6.d0 d0Var = l6.d0.e;
            if (c0Var.a(j2, d0Var) == l1Var.a.a(j, d0Var)) {
                return true;
            }
        }
        return false;
    }

    private l6.d0 M(long j) {
        l6.c0 c0Var;
        Double d2;
        if (!this.G || j == -9223372036854775807L || (d2 = (c0Var = this.E).b) == null || c0Var.c == null) {
            return this.D;
        }
        double d3 = j;
        double dDoubleValue = d2.doubleValue() * d3;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jF = ka0.b.f(dDoubleValue, roundingMode);
        long jF2 = ka0.b.f(this.E.c.doubleValue() * d3, roundingMode);
        l6.d0 d0Var = this.F;
        if (d0Var == null || d0Var.a != jF || d0Var.b != jF2) {
            this.F = new l6.d0(jF, jF2);
        }
        return this.F;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c A[PHI: r2 r6 r8
  0x009c: PHI (r2v2 b7.d0$b) = (r2v1 b7.d0$b), (r2v12 b7.d0$b) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3 A[PHI: r0
  0x00e3: PHI (r0v12 e6.d0) = (r0v11 e6.d0), (r0v11 e6.d0), (r0v22 e6.d0), (r0v22 e6.d0) binds: [B:32:0x00a9, B:34:0x00ad, B:36:0x00be, B:38:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    private void M0(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z10;
        e6.d0 d0Var;
        b7.d0.b bVar;
        this.h.removeMessages(2);
        this.H = false;
        if (this.I != null) {
            this.L.b(1);
            this.I = null;
        }
        this.q0 = null;
        d2(false, true);
        this.o.h();
        this.m0 = 1000000000000L;
        try {
            y();
        } catch (m | RuntimeException e2) {
            h6.t.d("ExoPlayerImplInternal", "Disable failed.", e2);
        }
        if (z) {
            for (j2 j2Var : this.a) {
                try {
                    j2Var.L();
                } catch (RuntimeException e3) {
                    h6.t.d("ExoPlayerImplInternal", "Reset failed.", e3);
                }
            }
        }
        this.Z = 0;
        e2 e2Var = this.K;
        b7.d0.b bVar2 = e2Var.b;
        long jLongValue = e2Var.s;
        long j = (this.K.b.b() || h0(this.K, this.l)) ? this.K.c : this.K.s;
        if (z2) {
            this.h0 = null;
            Pair<b7.d0.b, Long> pairK = K(this.K.a);
            bVar2 = (b7.d0.b) pairK.first;
            jLongValue = ((Long) pairK.second).longValue();
            j = -9223372036854775807L;
            z10 = bVar2.equals(this.K.b) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        this.s.g();
        this.S = false;
        e6.d0 d0VarE = this.K.a;
        if (z3 && (d0VarE instanceof g2)) {
            d0VarE = ((g2) d0VarE).E(this.t.q());
            if (bVar2.b != -1) {
                d0VarE.h(bVar2.a, this.l);
                if (d0VarE.n(this.l.c, this.k).f()) {
                    d0Var = d0VarE;
                    bVar = new b7.d0.b(bVar2.a, bVar2.d);
                } else {
                    d0Var = d0VarE;
                    bVar = bVar2;
                }
            } else {
                d0Var = d0VarE;
                bVar = bVar2;
            }
        } else {
            d0Var = d0VarE;
            bVar = bVar2;
        }
        e2 e2Var2 = this.K;
        int i = e2Var2.e;
        m mVar = z4 ? null : e2Var2.f;
        b7.l1 l1Var = z10 ? b7.l1.d : e2Var2.h;
        e7.y yVar = z10 ? this.e : e2Var2.i;
        com.google.common.collect.v0 v0VarY = z10 ? com.google.common.collect.v0.y() : e2Var2.j;
        e2 e2Var3 = this.K;
        this.K = new e2(d0Var, bVar, j3, j2, i, mVar, false, l1Var, yVar, v0VarY, bVar, e2Var3.l, e2Var3.m, e2Var3.n, e2Var3.o, j2, 0L, j2, 0L, false);
        if (z3) {
            this.s.M();
            this.t.y();
        }
    }

    private boolean M1(boolean z) {
        if (this.Z == 0) {
            return g0();
        }
        boolean z2 = false;
        if (!z) {
            return false;
        }
        if (!this.K.g) {
            return true;
        }
        l1 l1VarU = this.s.u();
        long targetLiveOffsetUs = N1(this.K.a, l1VarU.h.a) ? this.u.getTargetLiveOffsetUs() : -9223372036854775807L;
        l1 l1VarN = this.s.n();
        boolean z3 = l1VarN.s() && l1VarN.h.j;
        if (l1VarN.h.a.b() && !l1VarN.f) {
            z2 = true;
        }
        if (z3 || z2) {
            return true;
        }
        return this.f.f(new j1.a(this.w, this.K.a, l1VarU.h.a, l1VarU.C(this.m0), P(l1VarN.j()), this.o.getPlaybackParameters().a, this.K.l, this.Q, targetLiveOffsetUs, this.R));
    }

    private long N() {
        if (this.K.e != 3 || K1()) {
            return y0;
        }
        return 1000L;
    }

    private void N0() {
        l1 l1VarU = this.s.u();
        this.O = l1VarU != null && l1VarU.h.i && this.N;
    }

    private boolean N1(e6.d0 d0Var, b7.d0.b bVar) {
        if (!bVar.b() && !d0Var.q()) {
            d0Var.n(d0Var.h(bVar.a, this.l).c, this.k);
            if (this.k.f()) {
                e6.d0.c cVar = this.k;
                if (cVar.i && cVar.f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private long O() {
        return P(this.K.q);
    }

    private void O0(long j, boolean z) throws m {
        l1 l1VarU = this.s.u();
        long jD = l1VarU == null ? j + 1000000000000L : l1VarU.D(j);
        this.m0 = jD;
        this.o.e(jD);
        for (j2 j2Var : this.a) {
            j2Var.M(l1VarU, this.m0, z);
        }
        z0();
    }

    private void O1() throws m {
        l1 l1VarU = this.s.u();
        if (l1VarU == null) {
            return;
        }
        e7.y yVarP = l1VarU.p();
        for (int i = 0; i < this.a.length; i++) {
            if (yVarP.c(i)) {
                this.a[i].W();
            }
        }
    }

    private long P(long j) {
        l1 l1VarN = this.s.n();
        if (l1VarN == null) {
            return 0L;
        }
        return Math.max(0L, j - l1VarN.C(this.m0));
    }

    private static void P0(e6.d0 d0Var, d dVar, e6.d0.c cVar, e6.d0.b bVar) {
        int i = d0Var.n(d0Var.h(dVar.d, bVar).c, cVar).o;
        Object obj = d0Var.g(i, bVar, true).b;
        long j = bVar.d;
        dVar.c(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    private void Q(int i) throws m {
        e2 e2Var = this.K;
        Z1(e2Var.l, i, e2Var.n, e2Var.m);
    }

    private static boolean Q0(d dVar, e6.d0 d0Var, e6.d0 d0Var2, int i, boolean z, e6.d0.c cVar, e6.d0.b bVar) {
        Object obj = dVar.d;
        if (obj == null) {
            Pair<Object, Long> pairT0 = T0(d0Var, new h(dVar.a.g(), dVar.a.c(), dVar.a.e() == Long.MIN_VALUE ? -9223372036854775807L : h6.q0.U0(dVar.a.e())), false, i, z, cVar, bVar);
            if (pairT0 == null) {
                return false;
            }
            dVar.c(d0Var.b(pairT0.first), ((Long) pairT0.second).longValue(), pairT0.first);
            if (dVar.a.e() == Long.MIN_VALUE) {
                P0(d0Var, dVar, cVar, bVar);
            }
            return true;
        }
        int iB = d0Var.b(obj);
        if (iB == -1) {
            return false;
        }
        if (dVar.a.e() == Long.MIN_VALUE) {
            P0(d0Var, dVar, cVar, bVar);
            return true;
        }
        dVar.b = iB;
        d0Var2.h(dVar.d, bVar);
        if (bVar.f && d0Var2.n(bVar.c, cVar).n == d0Var2.b(dVar.d)) {
            Pair<Object, Long> pairJ = d0Var.j(cVar, bVar, d0Var.h(dVar.d, bVar).c, dVar.c + bVar.o());
            dVar.c(d0Var.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    private void Q1(boolean z, boolean z2) {
        M0(z || !this.W, false, true, false);
        this.L.b(z2 ? 1 : 0);
        this.f.a(this.w);
        this.B.n(this.K.l, 1);
        C1(1);
    }

    private void R() throws m {
        H1(this.x0);
    }

    private void R0(e6.d0 d0Var, e6.d0 d0Var2) {
        if (d0Var.q() && d0Var2.q()) {
            return;
        }
        int size = this.p.size() - 1;
        while (size >= 0) {
            e6.d0 d0Var3 = d0Var;
            e6.d0 d0Var4 = d0Var2;
            if (!Q0(this.p.get(size), d0Var3, d0Var4, this.T, this.V, this.k, this.l)) {
                this.p.get(size).a.j(false);
                this.p.remove(size);
            }
            size--;
            d0Var = d0Var3;
            d0Var2 = d0Var4;
        }
        Collections.sort(this.p);
    }

    private void R1() throws m {
        this.o.h();
        for (j2 j2Var : this.a) {
            j2Var.Y();
        }
    }

    private void S(b7.c0 c0Var) {
        if (this.s.F(c0Var)) {
            this.s.K(this.m0);
            i0();
        } else if (this.s.G(c0Var)) {
            j0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:98:0x021b  */
    private static g S0(e6.d0 d0Var, e2 e2Var, h hVar, o1 o1Var, int i, boolean z, e6.d0.c cVar, e6.d0.b bVar) {
        e6.d0 d0Var2;
        e6.d0.b bVar2;
        int iA;
        long jP;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z10;
        long jLongValue;
        long j;
        long j2;
        long j3;
        long jMin;
        int i2;
        int i3;
        long jG;
        int i4;
        long jLongValue2;
        boolean z11;
        boolean z12;
        boolean z13;
        if (d0Var.q()) {
            return new g(e2.l(), 0L, -9223372036854775807L, false, true, false);
        }
        b7.d0.b bVar3 = e2Var.b;
        Object obj = bVar3.a;
        boolean zH0 = h0(e2Var, bVar);
        long j4 = (e2Var.b.b() || zH0) ? e2Var.c : e2Var.s;
        boolean z14 = false;
        int i5 = -1;
        if (hVar != null) {
            d0Var2 = d0Var;
            Pair<Object, Long> pairT0 = T0(d0Var2, hVar, true, i, z, cVar, bVar);
            if (pairT0 == null) {
                iA = d0Var2.a(z);
                jLongValue2 = j4;
                z11 = false;
                z12 = false;
                z13 = true;
            } else {
                if (hVar.c == -9223372036854775807L) {
                    iA = d0Var2.h(pairT0.first, bVar).c;
                    jLongValue2 = j4;
                    z11 = false;
                } else {
                    obj = pairT0.first;
                    jLongValue2 = ((Long) pairT0.second).longValue();
                    iA = -1;
                    z11 = true;
                }
                z12 = e2Var.e == 4;
                z13 = false;
            }
            z4 = z11;
            z2 = z12;
            z3 = z13;
            bVar2 = bVar;
            i5 = -1;
            jP = jLongValue2;
        } else {
            d0Var2 = d0Var;
            if (e2Var.a.q()) {
                iA = d0Var2.a(z);
            } else if (d0Var2.b(obj) == -1) {
                int iU0 = U0(cVar, bVar, i, z, obj, e2Var.a, d0Var2);
                if (iU0 == -1) {
                    d0Var2 = d0Var2;
                    iU0 = d0Var2.a(z);
                    z10 = true;
                } else {
                    d0Var2 = d0Var2;
                    z10 = false;
                }
                iA = iU0;
                obj = obj;
                bVar2 = bVar;
                z3 = z10;
                z2 = false;
                z4 = false;
                jP = j4;
            } else if (j4 == -9223372036854775807L) {
                iA = d0Var2.h(obj, bVar).c;
                obj = obj;
            } else if (zH0) {
                e2Var.a.h(bVar3.a, bVar);
                if (e2Var.a.n(bVar.c, cVar).n == e2Var.a.b(bVar3.a)) {
                    bVar2 = bVar;
                    Pair<Object, Long> pairJ = d0Var2.j(cVar, bVar2, d0Var2.h(obj, bVar).c, bVar.o() + j4);
                    obj = pairJ.first;
                    i5 = -1;
                    jP = ((Long) pairJ.second).longValue();
                } else {
                    bVar2 = bVar;
                    if (d0Var2.h(obj, bVar2).d != -9223372036854775807L) {
                        i5 = -1;
                        jP = h6.q0.p(j4, 0L, bVar2.d - 1);
                        obj = obj;
                    } else {
                        i5 = -1;
                        obj = obj;
                        jP = j4;
                    }
                }
                iA = i5;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                bVar2 = bVar;
                i5 = -1;
                iA = -1;
                jP = j4;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            bVar2 = bVar;
            z2 = false;
            z3 = false;
            z4 = false;
            jP = j4;
        }
        if (iA != i5) {
            obj = obj;
            Pair<Object, Long> pairJ2 = d0Var2.j(cVar, bVar2, iA, -9223372036854775807L);
            obj = pairJ2.first;
            jLongValue = ((Long) pairJ2.second).longValue();
            j = -9223372036854775807L;
        } else {
            obj = obj;
            jLongValue = jP;
            j = jLongValue;
        }
        Object obj2 = obj;
        b7.d0.b bVarQ = o1Var.Q(d0Var2, obj2, jLongValue);
        int i10 = bVarQ.e;
        boolean z15 = i10 == i5 || ((i4 = bVar3.e) != i5 && i10 >= i4);
        boolean zEquals = bVar3.a.equals(obj2);
        if (zEquals && !bVar3.b() && !bVarQ.b() && z15) {
            z14 = true;
        }
        b7.d0.b bVar4 = bVarQ;
        boolean zD0 = d0(zH0, bVar3, j4, bVar4, d0Var2.h(obj2, bVar2), j);
        if (z14 || zD0) {
            bVar4 = bVar3;
        }
        if (bVar4.b()) {
            if (bVar4.equals(bVar3)) {
                jG = e2Var.s;
            } else {
                d0Var2.h(bVar4.a, bVar2);
                jG = bVar4.c == bVar2.l(bVar4.b) ? bVar2.g() : 0L;
            }
            jMin = jG;
            j3 = j;
        } else {
            if (zEquals && bVar3.b()) {
                e6.b.a aVarA = d0Var2.h(obj2, bVar2).g.a(bVar3.b);
                long j5 = aVarA.j;
                long j10 = e2Var.c;
                j2 = jLongValue;
                if (j10 != -9223372036854775807L) {
                    long j11 = aVarA.a;
                    if (j11 == Long.MIN_VALUE || j11 + j5 > j10) {
                        i2 = aVarA.b;
                        i3 = bVar3.c;
                        if (i2 <= i3 && aVarA.f[i3] == 2) {
                            long j12 = d0Var2.h(obj2, bVar2).d;
                            jMin = j12 != -9223372036854775807L ? Math.min(j12 - 1, j2 + j5) : j2 + j5;
                            j3 = jMin;
                        }
                    }
                } else {
                    i2 = aVarA.b;
                    i3 = bVar3.c;
                    if (i2 <= i3) {
                    }
                }
            } else {
                j2 = jLongValue;
            }
            j3 = j;
            jMin = j2;
        }
        return new g(bVar4, jMin, j3, z2, z3, z4);
    }

    private void S1() {
        l1 l1VarN = this.s.n();
        boolean z = this.S || (l1VarN != null && l1VarN.a.isLoading());
        e2 e2Var = this.K;
        if (z != e2Var.g) {
            this.K = e2Var.b(z);
        }
    }

    private void T(IOException iOException, int i) {
        m mVarC = m.c(iOException, i);
        l1 l1VarU = this.s.u();
        if (l1VarU != null) {
            mVarC = mVarC.a(l1VarU.h.a);
        }
        h6.t.d("ExoPlayerImplInternal", "Playback error", mVarC);
        Q1(false, false);
        this.K = this.K.f(mVarC);
    }

    private static Pair<Object, Long> T0(e6.d0 d0Var, h hVar, boolean z, int i, boolean z2, e6.d0.c cVar, e6.d0.b bVar) {
        e6.d0 d0Var2;
        int iU0;
        e6.d0 d0Var3 = hVar.a;
        if (d0Var.q()) {
            return null;
        }
        if (d0Var3.q()) {
            d0Var2 = d0Var3;
            d0Var2 = d0Var;
        }
        try {
            d0Var2 = d0Var3;
            Pair<Object, Long> pairJ = d0Var2.j(cVar, bVar, hVar.b, hVar.c);
            e6.d0 d0Var4 = d0Var2;
            if (d0Var.equals(d0Var4)) {
                return pairJ;
            }
            if (d0Var.b(pairJ.first) != -1) {
                return (d0Var4.h(pairJ.first, bVar).f && d0Var4.n(bVar.c, cVar).n == d0Var4.b(pairJ.first)) ? d0Var.j(cVar, bVar, d0Var.h(pairJ.first, bVar).c, hVar.c) : pairJ;
            }
            if (z && (iU0 = U0(cVar, bVar, i, z2, pairJ.first, d0Var4, d0Var)) != -1) {
                return d0Var.j(cVar, bVar, iU0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private void T1(b7.d0.b bVar, b7.l1 l1Var, e7.y yVar) {
        l1 l1Var2 = (l1) com.google.common.base.s.s(this.s.n());
        this.f.g(new j1.a(this.w, this.K.a, bVar, l1Var2 == this.s.u() ? l1Var2.C(this.m0) : l1Var2.C(this.m0) - l1Var2.h.b, P(l1Var2.j()), this.o.getPlaybackParameters().a, this.K.l, this.Q, N1(this.K.a, l1Var2.h.a) ? this.u.getTargetLiveOffsetUs() : -9223372036854775807L, this.R), l1Var, yVar.c);
    }

    private void U(boolean z) {
        l1 l1VarN = this.s.n();
        b7.d0.b bVar = l1VarN == null ? this.K.b : l1VarN.h.a;
        boolean zEquals = this.K.k.equals(bVar);
        if (!zEquals) {
            this.K = this.K.c(bVar);
        }
        e2 e2Var = this.K;
        e2Var.q = l1VarN == null ? e2Var.s : l1VarN.j();
        this.K.r = O();
        if ((!zEquals || z) && l1VarN != null && l1VarN.f) {
            T1(l1VarN.h.a, l1VarN.o(), l1VarN.p());
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    static int U0(e6.d0.c cVar, e6.d0.b bVar, int i, boolean z, Object obj, e6.d0 d0Var, e6.d0 d0Var2) {
        e6.d0.b bVar2;
        Object obj2 = d0Var.n(d0Var.h(obj, bVar).c, cVar).a;
        int i2 = 0;
        for (int i3 = 0; i3 < d0Var2.p(); i3++) {
            if (d0Var2.n(i3, cVar).a.equals(obj2)) {
                return i3;
            }
        }
        int iB = d0Var.b(obj);
        int i4 = d0Var.i();
        int iD = iB;
        int iB2 = -1;
        while (i2 < i4 && iB2 == -1) {
            e6.d0.c cVar2 = cVar;
            bVar2 = bVar;
            int i5 = i;
            boolean z2 = z;
            e6.d0 d0Var3 = d0Var;
            iD = d0Var3.d(iD, bVar2, cVar2, i5, z2);
            if (iD == -1) {
                if (iB2 == -1) {
                    return -1;
                }
                return d0Var2.f(iB2, bVar2).c;
            }
            iB2 = d0Var2.b(d0Var3.m(iD));
            i2++;
            d0Var = d0Var3;
            bVar = bVar2;
            cVar = cVar2;
            i = i5;
            z = z2;
        }
        bVar2 = bVar;
        if (iB2 == -1) {
            return -1;
        }
        return d0Var2.f(iB2, bVar2).c;
    }

    private void U1(int i, int i2, List<e6.r> list) throws Throwable {
        this.L.b(1);
        W(this.t.E(i, i2, list), false);
    }

    private void V(l1 l1Var) throws m {
        i1 i1Var;
        if (!l1Var.f) {
            float f2 = this.o.getPlaybackParameters().a;
            e2 e2Var = this.K;
            l1Var.q(f2, e2Var.a, e2Var.l);
        }
        T1(l1Var.h.a, l1Var.o(), l1Var.p());
        if (l1Var == this.s.u()) {
            O0(l1Var.h.b, true);
            B();
            l1Var.i = true;
            e2 e2Var2 = this.K;
            b7.d0.b bVar = e2Var2.b;
            long j = l1Var.h.b;
            i1Var = this;
            i1Var.K = i1Var.a0(bVar, j, e2Var2.c, j, false, 5);
        } else {
            i1Var = this;
        }
        i1Var.i0();
    }

    private void V0(long j) {
        this.h.sendEmptyMessageAtTime(2, j + (c0() ? H() : N()));
    }

    private void V1() throws m {
        if (this.K.a.q() || !this.t.t()) {
            return;
        }
        boolean zQ0 = q0();
        u0();
        v0();
        w0();
        s0();
        t0(zQ0);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:118:0x0202  */
    /* JADX WARN: Code duplicated, block: B:119:0x0204  */
    /* JADX WARN: Code duplicated, block: B:122:0x020f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0215  */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [long] */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r21v1, types: [long] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6, types: [long] */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [androidx.media3.exoplayer.i1] */
    /* JADX WARN: Type inference failed for: r5v4, types: [long] */
    /* JADX WARN: Type inference failed for: r5v8, types: [long] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    private void W(e6.d0 d0Var, boolean z) throws Throwable {
        b7.d0.b bVar;
        boolean z2;
        boolean z3;
        ?? r21;
        int i;
        ?? r12;
        long j;
        b7.d0.b bVar2;
        Object obj;
        ?? r10;
        long j2;
        int i2;
        ?? r22;
        int i3;
        ?? r23;
        ?? r24;
        boolean z4;
        ?? r25;
        e6.d0 d0Var2 = d0Var;
        g gVarS0 = S0(d0Var2, this.K, this.h0, this.s, this.T, this.V, this.k, this.l);
        b7.d0.b bVar3 = gVarS0.a;
        ?? r13 = gVarS0.c;
        boolean z10 = gVarS0.d;
        long jZ0 = gVarS0.b;
        boolean z11 = (this.K.b.equals(bVar3) && jZ0 == this.K.s) ? false : true;
        int i4 = 4;
        try {
            if (gVarS0.e) {
                if (this.K.e != 1) {
                    C1(4);
                }
                M0(false, false, false, true);
            }
            for (j2 j2Var : this.a) {
                try {
                    j2Var.S(d0Var2);
                } catch (Throwable th2) {
                    th = th2;
                    bVar = bVar3;
                    z3 = false;
                    z2 = true;
                    i = -1;
                    r12 = z3;
                    r21 = r13;
                    e2 e2Var = this.K;
                    e6.d0 d0Var3 = e2Var.a;
                    b7.d0.b bVar4 = e2Var.b;
                    if (gVarS0.f) {
                        j = jZ0;
                    } else {
                        j = -9223372036854775807L;
                    }
                    bVar2 = bVar;
                    b2(d0Var2, bVar2, d0Var3, bVar4, j, false);
                    if (z11 || r21 != this.K.c) {
                        e2 e2Var2 = this.K;
                        obj = e2Var2.b.a;
                        e6.d0 d0Var4 = e2Var2.a;
                        if (z11 || !z || d0Var4.q() || d0Var4.h(obj, this.l).f) {
                            r10 = r12;
                        } else {
                            r10 = z2;
                        }
                        if (r10 != 0) {
                            j2 = jZ0;
                        } else {
                            j2 = this.K.d;
                        }
                        if (d0Var2.b(obj) == i) {
                            i2 = i4;
                        } else {
                            i2 = 3;
                        }
                        this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                    }
                    N0();
                    R0(d0Var2, this.K.a);
                    this.K = this.K.j(d0Var2);
                    if (!d0Var2.q()) {
                        this.h0 = null;
                    }
                    U(r12);
                    this.h.sendEmptyMessage(2);
                    throw th;
                }
            }
            try {
                if (z11) {
                    i3 = 2;
                    i4 = 4;
                    r25 = r13;
                    z4 = false;
                    z4 = false;
                    z2 = true;
                    i = -1;
                    if (!d0Var2.q()) {
                        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
                            if (l1VarU.h.a.equals(bVar3)) {
                                r24 = r25;
                                l1VarU.h = this.s.z(d0Var2, l1VarU.h);
                                l1VarU.E();
                            } else {
                                r24 = r25;
                            }
                        }
                        r24 = r25;
                        jZ0 = Z0(bVar3, jZ0, z10);
                        r24 = r25;
                    }
                } else {
                    try {
                        long J = 0;
                        long J2 = this.s.y() == null ? 0L : J(this.s.y());
                        if (s() && this.s.x() != null) {
                            J = J(this.s.x());
                        }
                        try {
                            try {
                                i3 = 2;
                                z2 = true;
                                i4 = 4;
                                r23 = r13;
                                r13 = 0;
                                z4 = false;
                                z4 = false;
                                z4 = false;
                                i = -1;
                                try {
                                    int iW = this.s.W(d0Var, this.m0, J2, J);
                                    d0Var2 = d0Var;
                                    if ((iW & 1) != 0) {
                                        X0(false);
                                        r24 = r23;
                                    } else if ((iW & 2) != 0) {
                                        r24 = r23;
                                        w();
                                        r24 = r23;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    d0Var2 = d0Var;
                                    r22 = r23;
                                    d0Var2 = d0Var2;
                                    bVar = bVar3;
                                    r12 = r13;
                                    r21 = r22;
                                    e2 e2Var3 = this.K;
                                    e6.d0 d0Var5 = e2Var3.a;
                                    b7.d0.b bVar5 = e2Var3.b;
                                    if (gVarS0.f) {
                                        j = jZ0;
                                    } else {
                                        j = -9223372036854775807L;
                                    }
                                    bVar2 = bVar;
                                    b2(d0Var2, bVar2, d0Var5, bVar5, j, false);
                                    if (z11) {
                                        e2 e2Var4 = this.K;
                                        obj = e2Var4.b.a;
                                        e6.d0 d0Var6 = e2Var4.a;
                                        if (z11) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        if (r10 != 0) {
                                            j2 = jZ0;
                                        } else {
                                            j2 = this.K.d;
                                        }
                                        if (d0Var2.b(obj) == i) {
                                            i2 = i4;
                                        } else {
                                            i2 = 3;
                                        }
                                        this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                                    } else {
                                        e2 e2Var5 = this.K;
                                        obj = e2Var5.b.a;
                                        e6.d0 d0Var7 = e2Var5.a;
                                        if (z11) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        if (r10 != 0) {
                                            j2 = jZ0;
                                        } else {
                                            j2 = this.K.d;
                                        }
                                        if (d0Var2.b(obj) == i) {
                                            i2 = i4;
                                        } else {
                                            i2 = 3;
                                        }
                                        this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                                    }
                                    N0();
                                    R0(d0Var2, this.K.a);
                                    this.K = this.K.j(d0Var2);
                                    if (!d0Var2.q()) {
                                        this.h0 = null;
                                    }
                                    U(r12);
                                    this.h.sendEmptyMessage(2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                d0Var2 = d0Var;
                                i4 = 4;
                                r22 = r13;
                                r13 = 0;
                                z2 = true;
                                i = -1;
                                d0Var2 = d0Var2;
                                bVar = bVar3;
                                r12 = r13;
                                r21 = r22;
                                e2 e2Var6 = this.K;
                                e6.d0 d0Var8 = e2Var6.a;
                                b7.d0.b bVar6 = e2Var6.b;
                                if (gVarS0.f) {
                                    j = jZ0;
                                } else {
                                    j = -9223372036854775807L;
                                }
                                bVar2 = bVar;
                                b2(d0Var2, bVar2, d0Var8, bVar6, j, false);
                                if (z11) {
                                    e2 e2Var7 = this.K;
                                    obj = e2Var7.b.a;
                                    e6.d0 d0Var9 = e2Var7.a;
                                    if (z11) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    if (r10 != 0) {
                                        j2 = jZ0;
                                    } else {
                                        j2 = this.K.d;
                                    }
                                    if (d0Var2.b(obj) == i) {
                                        i2 = i4;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                                } else {
                                    e2 e2Var8 = this.K;
                                    obj = e2Var8.b.a;
                                    e6.d0 d0Var10 = e2Var8.a;
                                    if (z11) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    if (r10 != 0) {
                                        j2 = jZ0;
                                    } else {
                                        j2 = this.K.d;
                                    }
                                    if (d0Var2.b(obj) == i) {
                                        i2 = i4;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                                }
                                N0();
                                R0(d0Var2, this.K.a);
                                this.K = this.K.j(d0Var2);
                                if (!d0Var2.q()) {
                                    this.h0 = null;
                                }
                                U(r12);
                                this.h.sendEmptyMessage(2);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            d0Var2 = d0Var;
                            i4 = 4;
                            r22 = r13;
                            r13 = 0;
                            z2 = true;
                            i = -1;
                            d0Var2 = d0Var2;
                            bVar = bVar3;
                            r12 = r13;
                            r21 = r22;
                            e2 e2Var9 = this.K;
                            e6.d0 d0Var11 = e2Var9.a;
                            b7.d0.b bVar7 = e2Var9.b;
                            if (gVarS0.f) {
                                j = jZ0;
                            } else {
                                j = -9223372036854775807L;
                            }
                            bVar2 = bVar;
                            b2(d0Var2, bVar2, d0Var11, bVar7, j, false);
                            if (z11) {
                                e2 e2Var10 = this.K;
                                obj = e2Var10.b.a;
                                e6.d0 d0Var12 = e2Var10.a;
                                if (z11) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                if (r10 != 0) {
                                    j2 = jZ0;
                                } else {
                                    j2 = this.K.d;
                                }
                                if (d0Var2.b(obj) == i) {
                                    i2 = i4;
                                } else {
                                    i2 = 3;
                                }
                                this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                            } else {
                                e2 e2Var11 = this.K;
                                obj = e2Var11.b.a;
                                e6.d0 d0Var13 = e2Var11.a;
                                if (z11) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                if (r10 != 0) {
                                    j2 = jZ0;
                                } else {
                                    j2 = this.K.d;
                                }
                                if (d0Var2.b(obj) == i) {
                                    i2 = i4;
                                } else {
                                    i2 = 3;
                                }
                                this.K = a0(bVar2, jZ0, r21, j2, r10, i2);
                            }
                            N0();
                            R0(d0Var2, this.K.a);
                            this.K = this.K.j(d0Var2);
                            if (!d0Var2.q()) {
                                this.h0 = null;
                            }
                            U(r12);
                            this.h.sendEmptyMessage(2);
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                r24 = r23;
                r24 = r25;
                e2 e2Var12 = this.K;
                b2(d0Var2, bVar3, e2Var12.a, e2Var12.b, gVarS0.f ? jZ0 : -9223372036854775807L, false);
                e6.d0 d0Var14 = d0Var2;
                if (z11 || r24 != this.K.c) {
                    e2 e2Var13 = this.K;
                    Object obj2 = e2Var13.b.a;
                    e6.d0 d0Var15 = e2Var13.a;
                    boolean z12 = (!z11 || !z || d0Var15.q() || d0Var15.h(obj2, this.l).f) ? z4 : z2;
                    this.K = a0(bVar3, jZ0, r24, z12 ? jZ0 : this.K.d, z12, d0Var14.b(obj2) == i ? i4 : 3);
                }
                N0();
                R0(d0Var14, this.K.a);
                this.K = this.K.j(d0Var14);
                if (!d0Var14.q()) {
                    this.h0 = null;
                }
                U(z4);
                this.h.sendEmptyMessage(i3);
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            bVar = bVar3;
            z2 = true;
            z3 = false;
        }
    }

    private static int W1(int i, int i2) {
        if (i == -1) {
            return 2;
        }
        if (i2 == 2) {
            return 1;
        }
        return i2;
    }

    private void X(b7.c0 c0Var) throws m {
        if (this.s.F(c0Var)) {
            V((l1) com.google.common.base.s.s(this.s.n()));
            return;
        }
        l1 l1VarV = this.s.v(c0Var);
        if (l1VarV != null) {
            com.google.common.base.s.y(!l1VarV.f);
            float f2 = this.o.getPlaybackParameters().a;
            e2 e2Var = this.K;
            l1VarV.q(f2, e2Var.a, e2Var.l);
            if (this.s.G(c0Var)) {
                j0();
            }
        }
    }

    private void X0(boolean z) throws m {
        b7.d0.b bVar = this.s.u().h.a;
        long jA1 = a1(bVar, this.K.s, true, false);
        if (jA1 != this.K.s) {
            e2 e2Var = this.K;
            this.K = a0(bVar, jA1, e2Var.c, e2Var.d, z, 5);
        }
    }

    private void X1() throws m {
        e2 e2Var = this.K;
        Y1(e2Var.l, e2Var.n, e2Var.m);
    }

    private void Y(e6.y yVar, float f2, boolean z, boolean z2) throws m {
        if (z) {
            if (z2) {
                this.L.b(1);
            }
            this.K = this.K.g(yVar);
        }
        f2(yVar.a);
        for (j2 j2Var : this.a) {
            j2Var.Q(f2, yVar.a);
        }
    }

    private void Y0(h hVar) throws Throwable {
        long jLongValue;
        b7.d0.b bVarQ;
        long j;
        boolean z;
        long jMax;
        long j2;
        long jA;
        b7.d0.b bVar;
        long j3;
        e2 e2Var;
        int i;
        int i2;
        long j4;
        i1 i1Var = this;
        if (i1Var.H) {
            if (i1Var.I != null) {
                i1Var.J++;
                i1Var.L.b(1);
            }
            i1Var.I = hVar;
            return;
        }
        i1Var.L.b(1);
        Pair<Object, Long> pairT0 = T0(i1Var.K.a, hVar, true, i1Var.T, i1Var.V, i1Var.k, i1Var.l);
        if (pairT0 == null) {
            Pair<b7.d0.b, Long> pairK = i1Var.K(i1Var.K.a);
            bVarQ = (b7.d0.b) pairK.first;
            jLongValue = ((Long) pairK.second).longValue();
            z = !i1Var.K.a.q();
            jMax = -9223372036854775807L;
            j = 0;
        } else {
            Object obj = pairT0.first;
            jLongValue = ((Long) pairT0.second).longValue();
            long j5 = hVar.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            bVarQ = i1Var.s.Q(i1Var.K.a, obj, jLongValue);
            if (bVarQ.b()) {
                i1Var.K.a.h(bVarQ.a, i1Var.l);
                jLongValue = i1Var.l.l(bVarQ.b) == bVarQ.c ? i1Var.l.g() : 0L;
                e6.b.a aVarA = i1Var.l.g.a(bVarQ.b);
                j = 0;
                jMax = Math.max(j5, aVarA.a + aVarA.j);
                z = true;
            } else {
                j = 0;
                z = hVar.c == -9223372036854775807L;
                jMax = j5;
            }
        }
        try {
            try {
                if (!i1Var.K.a.q()) {
                    if (pairT0 == null) {
                        if (i1Var.K.e != 1) {
                            i1Var.C1(4);
                        }
                        i1Var.M0(false, true, false, true);
                    } else {
                        if (bVarQ.equals(i1Var.K.b)) {
                            l1 l1VarU = i1Var.s.u();
                            jA = (l1VarU == null || !l1VarU.f || jLongValue == j) ? jLongValue : l1VarU.a.a(jLongValue, i1Var.M(i1Var.k.m));
                            if (h6.q0.A1(jA) == h6.q0.A1(i1Var.K.s) && ((i = (e2Var = i1Var.K).e) == 2 || i == 3)) {
                                j3 = e2Var.s;
                                bVar = bVarQ;
                                i2 = 2;
                                z = z;
                                j4 = j3;
                            }
                        } else {
                            jA = jLongValue;
                        }
                        try {
                            if (i1Var.G) {
                                for (j2 j2Var : i1Var.a) {
                                    if (j2Var.y() && j2Var.m() == 2) {
                                        i1Var.H = true;
                                        break;
                                    }
                                }
                            }
                            long jZ0 = i1Var.Z0(bVarQ, jA, i1Var.K.e == 4);
                            z = (jLongValue != jZ0) | z;
                            try {
                                e2 e2Var2 = i1Var.K;
                                b7.d0.b bVar2 = bVarQ;
                                try {
                                    e6.d0 d0Var = e2Var2.a;
                                    long j10 = jMax;
                                    try {
                                        i1Var.b2(d0Var, bVar2, d0Var, e2Var2.b, j10, true);
                                        bVar = bVar2;
                                        jMax = j10;
                                        j3 = jZ0;
                                        i2 = 2;
                                        j4 = j3;
                                        i1Var = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bVarQ = bVar2;
                                        jMax = j10;
                                        j2 = jZ0;
                                        i1Var.K = i1Var.a0(bVarQ, j2, jMax, j2, z, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    bVarQ = bVar2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j2 = jLongValue;
                            i1Var.K = i1Var.a0(bVarQ, j2, jMax, j2, z, 2);
                            throw th;
                        }
                    }
                    i1Var.K = i1Var.a0(bVar, j3, jMax, j4, z, i2);
                }
                i1Var.h0 = hVar;
                z = z;
                bVar = bVarQ;
                j3 = jLongValue;
                i2 = 2;
                j4 = j3;
                i1Var = this;
                i1Var.K = i1Var.a0(bVar, j3, jMax, j4, z, i2);
            } catch (Throwable th6) {
                th = th6;
                bVarQ = bVarQ;
                j2 = jLongValue;
                i1Var.K = i1Var.a0(bVarQ, j2, jMax, j2, z, 2);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            bVarQ = bVarQ;
        }
    }

    private void Y1(boolean z, int i, int i2) throws m {
        Z1(z, this.B.n(z, this.K.e), i, i2);
    }

    private void Z(e6.y yVar, boolean z) throws m {
        Y(yVar, yVar.a, true, z);
    }

    private long Z0(b7.d0.b bVar, long j, boolean z) throws m {
        return a1(bVar, j, this.s.u() != this.s.y(), z);
    }

    private void Z1(boolean z, int i, int i2, int i3) throws m {
        boolean z2 = z && i != -1;
        int iW1 = W1(i, i3);
        int iC2 = c2(i, i2, this.G);
        e2 e2Var = this.K;
        if (e2Var.l == z2 && e2Var.n == iC2 && e2Var.m == iW1) {
            return;
        }
        this.K = e2Var.e(z2, iW1, iC2);
        d2(false, false);
        A0(z2);
        if (!K1()) {
            R1();
            a2();
            e2 e2Var2 = this.K;
            if (e2Var2.p) {
                this.K = e2Var2.i(false);
            }
            this.s.K(this.m0);
            return;
        }
        int i4 = this.K.e;
        if (i4 == 3) {
            this.o.g();
            O1();
            this.h.sendEmptyMessage(2);
        } else if (i4 == 2) {
            this.h.sendEmptyMessage(2);
        }
    }

    private e2 a0(b7.d0.b bVar, long j, long j2, long j3, boolean z, int i) {
        List list;
        b7.l1 l1Var;
        e7.y yVar;
        this.p0 = (!this.p0 && j == this.K.s && bVar.equals(this.K.b)) ? false : true;
        N0();
        e2 e2Var = this.K;
        b7.l1 l1Var2 = e2Var.h;
        e7.y yVar2 = e2Var.i;
        List listY = e2Var.j;
        if (this.t.t()) {
            l1 l1VarU = this.s.u();
            b7.l1 l1VarO = l1VarU == null ? b7.l1.d : l1VarU.o();
            e7.y yVarP = l1VarU == null ? this.e : l1VarU.p();
            List listE = E(yVarP.c);
            if (l1VarU != null) {
                m1 m1Var = l1VarU.h;
                if (m1Var.c != j2) {
                    l1VarU.h = m1Var.a(j2);
                }
            }
            r0();
            l1Var = l1VarO;
            yVar = yVarP;
            list = listE;
        } else {
            if (!bVar.equals(this.K.b)) {
                l1Var2 = b7.l1.d;
                yVar2 = this.e;
                listY = com.google.common.collect.v0.y();
            }
            list = listY;
            l1Var = l1Var2;
            yVar = yVar2;
        }
        if (z) {
            this.L.d(i);
        }
        return this.K.d(bVar, j, j2, j3, O(), l1Var, yVar, list);
    }

    private long a1(b7.d0.b bVar, long j, boolean z, boolean z2) throws m {
        R1();
        boolean z3 = true;
        d2(false, true);
        if (z2 || this.K.e == 3) {
            C1(2);
        }
        l1 l1VarU = this.s.u();
        l1 l1VarK = l1VarU;
        while (l1VarK != null && !bVar.equals(l1VarK.h.a)) {
            l1VarK = l1VarK.k();
        }
        if (z || l1VarU != l1VarK || (l1VarK != null && l1VarK.D(j) < 0)) {
            y();
            if (l1VarK != null) {
                while (this.s.u() != l1VarK) {
                    this.s.b();
                }
                this.s.N(l1VarK);
                l1VarK.B(1000000000000L);
                B();
                l1VarK.i = true;
            }
        }
        w();
        if (l1VarK != null) {
            this.s.N(l1VarK);
            if (!l1VarK.f) {
                l1VarK.h = l1VarK.h.b(j);
            } else if (l1VarK.g) {
                if (this.G && this.E.i && L1(l1VarK, j)) {
                    z3 = false;
                } else {
                    j = l1VarK.a.seekToUs(j);
                    l1VarK.a.discardBuffer(j - this.m, this.n);
                }
            }
            O0(j, z3);
            i0();
        } else {
            this.s.g();
            O0(j, true);
        }
        U(false);
        this.h.sendEmptyMessage(2);
        return j;
    }

    private void a2() throws m {
        l1 l1VarU = this.s.u();
        if (l1VarU == null) {
            return;
        }
        long discontinuity = l1VarU.f ? l1VarU.a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            if (!l1VarU.s()) {
                this.s.N(l1VarU);
                U(false);
                i0();
            }
            O0(discontinuity, true);
            if (discontinuity != this.K.s) {
                e2 e2Var = this.K;
                long j = discontinuity;
                this.K = a0(e2Var.b, j, e2Var.c, j, true, 5);
            }
        } else {
            long jI = this.o.i(l1VarU != this.s.y());
            this.m0 = jI;
            long jC = l1VarU.C(jI);
            p0(this.K.s, jC);
            if (this.o.d()) {
                boolean z = !this.L.d;
                e2 e2Var2 = this.K;
                this.K = a0(e2Var2.b, jC, e2Var2.c, jC, z, 6);
            } else {
                this.K.o(jC);
            }
        }
        this.K.q = this.s.n().j();
        this.K.r = O();
        e2 e2Var3 = this.K;
        if (e2Var3.l && e2Var3.e == 3 && N1(e2Var3.a, e2Var3.b) && this.K.o.a == 1.0f) {
            float adjustedPlaybackSpeed = this.u.getAdjustedPlaybackSpeed(F(), this.K.r);
            if (this.o.getPlaybackParameters().a != adjustedPlaybackSpeed) {
                i1(this.K.o.b(adjustedPlaybackSpeed));
                Y(this.K.o, this.o.getPlaybackParameters().a, false, false);
            }
        }
    }

    private boolean b0() {
        l1 l1VarY = this.s.y();
        if (!l1VarY.f) {
            return false;
        }
        int i = 0;
        while (true) {
            j2[] j2VarArr = this.a;
            if (i >= j2VarArr.length) {
                return true;
            }
            if (!j2VarArr[i].o(l1VarY)) {
                return false;
            }
            i++;
        }
    }

    private void b1(f2 f2Var) throws m {
        if (f2Var.e() == -9223372036854775807L) {
            c1(f2Var);
            return;
        }
        if (this.K.a.q()) {
            this.p.add(new d(f2Var));
            return;
        }
        d dVar = new d(f2Var);
        e6.d0 d0Var = this.K.a;
        if (!Q0(dVar, d0Var, d0Var, this.T, this.V, this.k, this.l)) {
            f2Var.j(false);
        } else {
            this.p.add(dVar);
            Collections.sort(this.p);
        }
    }

    private void b2(e6.d0 d0Var, b7.d0.b bVar, e6.d0 d0Var2, b7.d0.b bVar2, long j, boolean z) throws m {
        if (!N1(d0Var, bVar)) {
            e6.y yVar = bVar.b() ? e6.y.d : this.K.o;
            if (this.o.getPlaybackParameters().equals(yVar)) {
                return;
            }
            i1(yVar);
            Y(this.K.o, yVar.a, false, false);
            return;
        }
        d0Var.n(d0Var.h(bVar.a, this.l).c, this.k);
        this.u.a((e6.r.g) h6.q0.i(this.k.j));
        if (j != -9223372036854775807L) {
            this.u.setTargetLiveOffsetOverrideUs(I(d0Var, bVar.a, j));
            return;
        }
        if (!Objects.equals(!d0Var2.q() ? d0Var2.n(d0Var2.h(bVar2.a, this.l).c, this.k).a : null, this.k.a) || z) {
            this.u.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c0() {
        if (this.x) {
            return true;
        }
        return this.G && this.E.g;
    }

    private void c1(f2 f2Var) throws m {
        if (f2Var.b() != this.j) {
            this.h.obtainMessage(15, f2Var).sendToTarget();
            return;
        }
        v(f2Var);
        int i = this.K.e;
        if (i == 3 || i == 2) {
            this.h.sendEmptyMessage(2);
        }
    }

    private static int c2(int i, int i2, boolean z) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 1) {
            return z ? 4 : 0;
        }
        return i2;
    }

    private static boolean d0(boolean z, b7.d0.b bVar, long j, b7.d0.b bVar2, e6.d0.b bVar3, long j2) {
        if (!z && j == j2 && bVar.a.equals(bVar2.a)) {
            if (bVar.b() && bVar3.s(bVar.b)) {
                return (bVar3.h(bVar.b, bVar.c) == 4 || bVar3.h(bVar.b, bVar.c) == 2) ? false : true;
            }
            if (bVar2.b() && bVar3.s(bVar2.b)) {
                return true;
            }
        }
        return false;
    }

    private void d1(final f2 f2Var) {
        Looper looperB = f2Var.b();
        if (looperB.getThread().isAlive()) {
            this.q.createHandler(looperB, null).post(new Runnable() { // from class: androidx.media3.exoplayer.h1
                @Override // java.lang.Runnable
                public final void run() {
                    i1.i(this.a, f2Var);
                }
            });
        } else {
            h6.t.h("TAG", "Trying to send message on a dead thread.");
            f2Var.j(false);
        }
    }

    private void d2(boolean z, boolean z2) {
        this.Q = z;
        this.R = (!z || z2) ? -9223372036854775807L : this.q.elapsedRealtime();
    }

    private boolean e0(l1 l1Var) {
        return (l1Var == null || l1Var.r() || l1Var.l() == Long.MIN_VALUE) ? false : true;
    }

    private void e1(long j) {
        for (j2 j2Var : this.a) {
            j2Var.N(j);
        }
    }

    private boolean e2() throws m {
        i1 i1Var;
        l1 l1VarY = this.s.y();
        e7.y yVarP = l1VarY.p();
        int i = 0;
        boolean z = true;
        int i2 = 0;
        while (true) {
            j2[] j2VarArr = this.a;
            if (i2 >= j2VarArr.length) {
                break;
            }
            int iH = j2VarArr[i2].h();
            int iJ = this.a[i2].J(l1VarY, yVarP, this.o);
            if ((iJ & 2) != 0 && this.Y) {
                l1(false);
            }
            this.Z -= iH - this.a[i2].h();
            z &= (iJ & 1) != 0;
            i2++;
        }
        if (z) {
            while (i < this.a.length) {
                if (!yVarP.c(i) || this.a[i].x(l1VarY)) {
                    i1Var = this;
                } else {
                    i1Var = this;
                    i1Var.A(l1VarY, i, false, l1VarY.n());
                }
                i++;
                this = i1Var;
            }
        }
        return z;
    }

    private boolean f0(int i, b7.d0.b bVar) {
        if (this.s.x() == null || !this.s.x().h.a.equals(bVar)) {
            return false;
        }
        return this.a[i].v(this.s.x());
    }

    private void f2(float f2) {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (e7.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onPlaybackSpeed(f2);
                }
            }
        }
    }

    private boolean g0() {
        l1 l1VarU = this.s.u();
        long j = l1VarU.h.e;
        if (l1VarU.f) {
            return j == -9223372036854775807L || this.K.s < j || !K1();
        }
        return false;
    }

    private void g1(e6.c cVar, boolean z) throws m {
        this.d.l(cVar);
        f6.g gVar = this.B;
        if (!z) {
            cVar = null;
        }
        gVar.k(cVar);
        X1();
    }

    private static boolean h0(e2 e2Var, e6.d0.b bVar) {
        b7.d0.b bVar2 = e2Var.b;
        e6.d0 d0Var = e2Var.a;
        return d0Var.q() || d0Var.h(bVar2.a, bVar).f;
    }

    private void h1(boolean z, h6.j jVar) {
        if (this.W != z) {
            this.W = z;
            if (!z) {
                for (j2 j2Var : this.a) {
                    j2Var.L();
                }
            }
        }
        if (jVar != null) {
            jVar.f();
        }
    }

    public static /* synthetic */ void i(i1 i1Var, f2 f2Var) {
        i1Var.getClass();
        try {
            i1Var.v(f2Var);
        } catch (m e2) {
            h6.t.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    private void i0() {
        boolean zJ1 = J1();
        this.S = zJ1;
        if (zJ1) {
            l1 l1Var = (l1) com.google.common.base.s.s(this.s.n());
            l1Var.e(new k1.b().f(l1Var.C(this.m0)).g(this.o.getPlaybackParameters().a).e(this.R).d());
        }
        S1();
    }

    private void i1(e6.y yVar) {
        this.h.removeMessages(16);
        this.o.b(yVar);
    }

    public static /* synthetic */ void j(i1 i1Var, h7.t tVar, long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        i1Var.getClass();
        tVar.c(j, j2, aVar, mediaFormat);
        i1Var.c(j, j2, aVar, mediaFormat);
    }

    private void j0() {
        this.s.I();
        l1 l1VarW = this.s.w();
        if (l1VarW != null) {
            if ((!l1VarW.e || l1VarW.f) && !l1VarW.a.isLoading()) {
                if (this.f.j(this.w, this.K.a, l1VarW.h.a, l1VarW.f ? l1VarW.a.getBufferedPositionUs() : 0L)) {
                    if (l1VarW.e) {
                        l1VarW.e(new k1.b().f(l1VarW.C(this.m0)).g(this.o.getPlaybackParameters().a).e(this.R).d());
                    } else {
                        l1VarW.v(this, l1VarW.h.b);
                    }
                }
            }
        }
    }

    private void j1(b bVar) throws Throwable {
        this.L.b(1);
        if (bVar.c != -1) {
            this.h0 = new h(new g2(bVar.a, bVar.b), bVar.c, bVar.d);
        }
        W(this.t.C(bVar.a, bVar.b), false);
    }

    private void k0() throws m {
        for (j2 j2Var : this.a) {
            j2Var.D();
        }
    }

    private void l0() {
        this.L.c(this.K);
        if (this.L.a) {
            this.r.a(this.L);
            this.L = new e(this.K);
        }
    }

    private void l1(boolean z) {
        if (z == this.Y) {
            return;
        }
        this.Y = z;
        if (z || !this.K.p) {
            return;
        }
        this.h.sendEmptyMessage(2);
    }

    private void m0() throws m {
        i1 i1Var;
        l1 l1VarX = this.s.x();
        if (l1VarX == null) {
            return;
        }
        e7.y yVarP = l1VarX.p();
        int i = 0;
        while (i < this.a.length) {
            if (yVarP.c(i) && this.a[i].s() && !this.a[i].u()) {
                this.a[i].X();
                i1Var = this;
                i1Var.A(l1VarX, i, false, l1VarX.n());
            } else {
                i1Var = this;
            }
            i++;
            this = i1Var;
        }
        i1 i1Var2 = this;
        if (i1Var2.s()) {
            i1Var2.v0 = l1VarX.a.readDiscontinuity();
            if (l1VarX.s()) {
                return;
            }
            i1Var2.s.N(l1VarX);
            i1Var2.U(false);
            i1Var2.i0();
        }
    }

    private void m1(boolean z) throws m {
        this.N = z;
        N0();
        if (!this.O || this.s.y() == this.s.u()) {
            return;
        }
        X0(true);
        U(false);
    }

    private void n0(int i) throws IOException, m {
        j2 j2Var = this.a[i];
        try {
            j2Var.G((l1) com.google.common.base.s.s(this.s.u()));
        } catch (IOException | RuntimeException e2) {
            int iM = j2Var.m();
            if (iM != 3 && iM != 5) {
                throw e2;
            }
            e7.y yVarP = this.s.u().p();
            h6.t.d("ExoPlayerImplInternal", "Disabling track due to error: " + androidx.media3.common.a.h(yVarP.c[i].getSelectedFormat()), e2);
            e7.y yVar = new e7.y((l6.a0[]) yVarP.b.clone(), (e7.r[]) yVarP.c.clone(), yVarP.d, yVarP.e);
            yVar.b[i] = null;
            yVar.c[i] = null;
            x(i);
            this.s.u().a(yVar, this.K.s, false);
        }
    }

    private void o0(final int i, final boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.z.post(new Runnable() { // from class: androidx.media3.exoplayer.e1
                @Override // java.lang.Runnable
                public final void run() {
                    i1 i1Var = this.a;
                    int i2 = i;
                    i1Var.y.s(i2, i1Var.a[i2].m(), z);
                }
            });
        }
    }

    private void o1(boolean z, int i, boolean z2, int i2) throws m {
        this.L.b(z2 ? 1 : 0);
        Y1(z, i, i2);
    }

    private void p(b bVar, int i) throws Throwable {
        this.L.b(1);
        d2 d2Var = this.t;
        if (i == -1) {
            i = d2Var.r();
        }
        W(d2Var.f(i, bVar.a, bVar.b), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p0(long j, long j2) throws m {
        if (this.p.isEmpty() || this.K.b.b()) {
            return;
        }
        if (this.p0) {
            j--;
            this.p0 = false;
        }
        e2 e2Var = this.K;
        int iB = e2Var.a.b(e2Var.b.a);
        int iMin = Math.min(this.o0, this.p.size());
        d dVar = iMin > 0 ? this.p.get(iMin - 1) : null;
        while (dVar != null) {
            int i = dVar.b;
            if (i <= iB && (i != iB || dVar.c <= j)) {
                break;
            }
            int i2 = iMin - 1;
            dVar = i2 > 0 ? this.p.get(iMin - 2) : null;
            iMin = i2;
        }
        if (iMin < this.p.size()) {
            d dVar2 = this.p.get(iMin);
            while (dVar2 != null && dVar2.d != null) {
                int i3 = dVar2.b;
                if (i3 >= iB && (i3 != iB || dVar2.c > j)) {
                    break;
                }
                iMin++;
                dVar2 = iMin < this.p.size() ? this.p.get(iMin) : null;
            }
            while (dVar2 != null && dVar2.d != null && dVar2.b == iB) {
                long j3 = dVar2.c;
                if (j3 <= j || j3 > j2) {
                    break;
                }
                try {
                    c1(dVar2.a);
                    if (dVar2.a.a() || dVar2.a.i()) {
                        this.p.remove(iMin);
                    } else {
                        iMin++;
                    }
                    dVar2 = iMin < this.p.size() ? this.p.get(iMin) : null;
                } catch (Throwable th2) {
                    if (dVar2.a.a() || dVar2.a.i()) {
                        this.p.remove(iMin);
                    }
                    throw th2;
                }
            }
            this.o0 = iMin;
        }
    }

    private void q() {
        e7.y yVarP = this.s.u().p();
        for (int i = 0; i < this.a.length; i++) {
            if (yVarP.c(i)) {
                this.a[i].f();
            }
        }
    }

    private boolean q0() throws m {
        m1 m1VarT;
        this.s.K(this.m0);
        boolean z = false;
        if (this.s.T() && (m1VarT = this.s.t(this.m0, this.K)) != null) {
            l1 l1VarH = this.s.h(m1VarT);
            if (!l1VarH.e) {
                l1VarH.v(this, m1VarT.b);
            } else if (l1VarH.f) {
                this.h.obtainMessage(8, l1VarH.a).sendToTarget();
            }
            if (this.s.u() == l1VarH) {
                O0(m1VarT.b, true);
            }
            U(false);
            z = true;
        }
        if (!this.S) {
            i0();
            return z;
        }
        this.S = e0(this.s.n());
        S1();
        return z;
    }

    private void q1(e6.y yVar) throws m {
        i1(yVar);
        Z(this.o.getPlaybackParameters(), true);
    }

    private void r() throws m {
        for (j2 j2Var : this.a) {
            j2Var.R(this.G ? this.E : null);
        }
    }

    private void r0() {
        l1 l1VarU;
        boolean z;
        if (this.s.u() == this.s.y() && (l1VarU = this.s.u()) != null) {
            e7.y yVarP = l1VarU.p();
            boolean z2 = false;
            int i = 0;
            boolean z3 = false;
            while (true) {
                if (i >= this.a.length) {
                    z = true;
                    break;
                }
                if (yVarP.c(i)) {
                    if (this.a[i].m() != 1) {
                        z = false;
                        break;
                    } else if (yVarP.b[i].a != 0) {
                        z3 = true;
                    }
                }
                i++;
            }
            if (z3 && z) {
                z2 = true;
            }
            l1(z2);
        }
    }

    private void r1(ExoPlayer.c cVar) {
        this.t0 = cVar;
        this.s.V(this.K.a, cVar);
    }

    private boolean s() {
        if (!this.A) {
            return false;
        }
        for (j2 j2Var : this.a) {
            if (j2Var.u()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    private void s0() throws m {
        boolean z;
        boolean z2 = false;
        while (this.I1()) {
            if (z2) {
                this.l0();
            }
            this.w0 = false;
            l1 l1Var = (l1) com.google.common.base.s.s(this.s.b());
            if (this.K.b.a.equals(l1Var.h.a.a)) {
                b7.d0.b bVar = this.K.b;
                if (bVar.b == -1) {
                    b7.d0.b bVar2 = l1Var.h.a;
                    if (bVar2.b != -1 || bVar.e == bVar2.e) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            m1 m1Var = l1Var.h;
            b7.d0.b bVar3 = m1Var.a;
            long j = m1Var.b;
            i1 i1Var = this;
            i1Var.K = i1Var.a0(bVar3, j, m1Var.c, j, !z, 0);
            i1Var.N0();
            i1Var.a2();
            if (i1Var.s() && l1Var == i1Var.s.x()) {
                i1Var.k0();
            }
            if (i1Var.K.e == 3) {
                i1Var.O1();
            }
            i1Var.q();
            z2 = true;
            this = i1Var;
        }
    }

    private void t() throws m {
        L0();
    }

    private void t0(boolean z) {
        if (this.t0.a == -9223372036854775807L) {
            return;
        }
        if (z || !this.K.a.equals(this.u0)) {
            e6.d0 d0Var = this.K.a;
            this.u0 = d0Var;
            this.s.B(d0Var);
        }
        j0();
    }

    private void t1(int i) throws m {
        this.T = i;
        int iX = this.s.X(this.K.a, i);
        if ((iX & 1) != 0) {
            X0(true);
        } else if ((iX & 2) != 0) {
            w();
        }
        U(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l1 u(m1 m1Var, long j) {
        return new l1(this.b, j, this.d, this.f.b(this.w), this.t, m1Var, this.e, this.t0.a);
    }

    private void u0() throws m {
        l1 l1VarX;
        if (this.O || !this.A || this.w0 || s() || (l1VarX = this.s.x()) == null || l1VarX != this.s.y() || l1VarX.k() == null || !l1VarX.k().f || G(l1VarX.k()) > 10000000) {
            return;
        }
        this.s.c();
        m0();
    }

    private void v(f2 f2Var) throws m {
        if (f2Var.i()) {
            return;
        }
        try {
            f2Var.f().handleMessage(f2Var.h(), f2Var.d());
        } finally {
            f2Var.j(true);
        }
    }

    private void v0() throws m {
        l1 l1VarY = this.s.y();
        if (l1VarY == null) {
            return;
        }
        int i = 0;
        if (l1VarY.k() == null || this.O) {
            if (l1VarY.h.j || this.O) {
                j2[] j2VarArr = this.a;
                int length = j2VarArr.length;
                while (i < length) {
                    j2 j2Var = j2VarArr[i];
                    if (j2Var.x(l1VarY) && j2Var.r(l1VarY)) {
                        long j = l1VarY.h.e;
                        j2Var.O(l1VarY, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : l1VarY.m() + l1VarY.h.e);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        if (b0()) {
            if (s() && this.s.x() == this.s.y()) {
                return;
            }
            if (l1VarY.k().f || this.m0 >= l1VarY.k().n()) {
                if (!l1VarY.k().f || G(l1VarY.k()) <= 10000000) {
                    e7.y yVarP = l1VarY.p();
                    l1 l1VarD = this.s.d();
                    e7.y yVarP2 = l1VarD.p();
                    e6.d0 d0Var = this.K.a;
                    b2(d0Var, l1VarD.h.a, d0Var, l1VarY.h.a, -9223372036854775807L, false);
                    if (l1VarD.f && ((this.A && this.v0 != -9223372036854775807L) || l1VarD.a.readDiscontinuity() != -9223372036854775807L)) {
                        this.v0 = -9223372036854775807L;
                        boolean z = this.A && !this.w0;
                        if (z) {
                            for (int i2 = 0; i2 < this.a.length; i2++) {
                                if (yVarP2.c(i2) && this.a[i2].m() != -2 && !e6.v.a(yVarP2.c[i2].getSelectedFormat().o, yVarP2.c[i2].getSelectedFormat().k) && !this.a[i2].u()) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        if (!z) {
                            e1(l1VarD.n());
                            if (l1VarD.s()) {
                                return;
                            }
                            this.s.N(l1VarD);
                            U(false);
                            i0();
                            return;
                        }
                    }
                    j2[] j2VarArr2 = this.a;
                    int length2 = j2VarArr2.length;
                    while (i < length2) {
                        j2VarArr2[i].F(yVarP, yVarP2, l1VarD.n());
                        i++;
                    }
                }
            }
        }
    }

    private void v1(boolean z) throws Throwable {
        if (!z) {
            if (this.I != null && this.H && !this.h.hasMessages(37)) {
                this.J++;
            }
            final int i = this.J;
            if (i > 0) {
                this.z.post(new Runnable() { // from class: androidx.media3.exoplayer.d1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.y.p(i);
                    }
                });
            }
            this.J = 0;
            this.H = false;
            this.h.removeMessages(37);
            h hVar = this.I;
            if (hVar != null) {
                Y0(hVar);
                this.I = null;
                this.H = false;
            }
        }
        this.G = z;
        r();
    }

    private void w() {
        if (this.A && s()) {
            for (j2 j2Var : this.a) {
                int iH = j2Var.h();
                j2Var.c(this.o);
                this.Z -= iH - j2Var.h();
            }
            this.v0 = -9223372036854775807L;
        }
    }

    private void w0() throws m {
        l1 l1VarY = this.s.y();
        if (l1VarY == null || this.s.u() == l1VarY || l1VarY.i || !e2()) {
            return;
        }
        this.s.y().i = true;
    }

    private void x(int i) throws m {
        int iH = this.a[i].h();
        this.a[i].b(this.o);
        o0(i, false);
        this.Z -= iH;
    }

    private void x0() throws Throwable {
        W(this.t.i(), true);
    }

    private void x1(l6.c0 c0Var) throws m {
        this.E = c0Var;
        r();
    }

    private void y() throws m {
        for (int i = 0; i < this.a.length; i++) {
            x(i);
        }
        this.v0 = -9223372036854775807L;
    }

    private void y0(c cVar) throws Throwable {
        this.L.b(1);
        W(this.t.v(cVar.a, cVar.b, cVar.c, cVar.d), false);
    }

    private void y1(l6.d0 d0Var) {
        this.D = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0192  */
    /* JADX WARN: Code duplicated, block: B:109:0x019b  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:119:0x01af  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:140:0x014a A[EDGE_INSN: B:140:0x014a->B:90:0x014a BREAK  A[LOOP:1: B:84:0x0137->B:89:0x0147], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0144  */
    /* JADX WARN: Code duplicated, block: B:92:0x0150  */
    private void z() throws IOException, m {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        boolean z10;
        e2 e2Var;
        int i;
        int i2;
        j2[] j2VarArr;
        e2 e2Var2;
        long jUptimeMillis = this.q.uptimeMillis();
        this.h.removeMessages(2);
        if (!this.C) {
            V1();
        }
        int i3 = this.K.e;
        if (i3 == 1 || i3 == 4) {
            return;
        }
        if (this.C) {
            V1();
        }
        l1 l1VarU = this.s.u();
        if (l1VarU == null) {
            V0(jUptimeMillis);
            return;
        }
        h6.m0.a("doSomeWork");
        a2();
        if (l1VarU.f) {
            this.n0 = h6.q0.U0(this.q.elapsedRealtime());
            l1VarU.a.discardBuffer(this.K.s - this.m, this.n);
            z = true;
            z2 = true;
            int i4 = 0;
            while (true) {
                j2[] j2VarArr2 = this.a;
                if (i4 >= j2VarArr2.length) {
                    break;
                }
                j2 j2Var = j2VarArr2[i4];
                if (j2Var.h() == 0) {
                    o0(i4, false);
                } else {
                    j2Var.I(this.m0, this.n0);
                    z = z && j2Var.t();
                    boolean zA = j2Var.a(l1VarU);
                    o0(i4, zA);
                    z2 = z2 && zA;
                    if (!zA) {
                        n0(i4);
                    }
                }
                i4++;
            }
        } else {
            l1VarU.a.maybeThrowPrepareError();
            z = true;
            z2 = true;
        }
        long j2 = l1VarU.h.e;
        if (z && l1VarU.f) {
            if (j2 != -9223372036854775807L) {
                j = -9223372036854775807L;
                if (j2 <= this.K.s) {
                }
                if (z3 && this.O) {
                    this.O = false;
                    o1(false, this.K.n, false, 5);
                }
                if (!z3 && l1VarU.h.j) {
                    C1(4);
                    R1();
                } else if (this.K.e != 2 && M1(z2)) {
                    C1(3);
                    this.q0 = null;
                    if (K1()) {
                        d2(false, false);
                        this.o.g();
                        O1();
                    }
                } else if (this.K.e == 3 && (this.Z != 0 ? !z2 : !g0())) {
                    d2(K1(), false);
                    C1(2);
                    if (this.Q) {
                        B0();
                        this.u.notifyRebuffer();
                    }
                    R1();
                }
                if (this.K.e == 2) {
                    i2 = 0;
                    while (true) {
                        j2VarArr = this.a;
                        if (i2 >= j2VarArr.length) {
                            break;
                        }
                        if (j2VarArr[i2].x(l1VarU)) {
                            n0(i2);
                        }
                        i2++;
                    }
                    e2Var2 = this.K;
                    if (!e2Var2.g || e2Var2.r >= 500000 || !e0(this.s.n()) || !K1()) {
                        this.s0 = j;
                    } else if (this.s0 == j) {
                        this.s0 = this.q.elapsedRealtime();
                    } else if (this.q.elapsedRealtime() - this.s0 >= 4000) {
                        throw new h6.h0(0, 4000);
                    }
                } else {
                    this.s0 = j;
                }
                if (K1() || this.K.e != 3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                z10 = !this.Y && this.X && z4;
                e2Var = this.K;
                if (e2Var.p != z10) {
                    this.K = e2Var.i(z10);
                }
                this.X = false;
                if (!z10 && (i = this.K.e) != 4 && (z4 || i == 2 || (i == 3 && this.Z != 0))) {
                    V0(jUptimeMillis);
                }
                h6.m0.b();
            }
            j = -9223372036854775807L;
            z3 = true;
            if (z3) {
                this.O = false;
                o1(false, this.K.n, false, 5);
            }
            if (!z3) {
                if (this.K.e != 2) {
                    if (this.K.e == 3) {
                        d2(K1(), false);
                        C1(2);
                        if (this.Q) {
                            B0();
                            this.u.notifyRebuffer();
                        }
                        R1();
                    }
                } else if (this.K.e == 3) {
                    d2(K1(), false);
                    C1(2);
                    if (this.Q) {
                        B0();
                        this.u.notifyRebuffer();
                    }
                    R1();
                }
            } else if (this.K.e != 2) {
                if (this.K.e == 3) {
                    d2(K1(), false);
                    C1(2);
                    if (this.Q) {
                        B0();
                        this.u.notifyRebuffer();
                    }
                    R1();
                }
            } else if (this.K.e == 3) {
                d2(K1(), false);
                C1(2);
                if (this.Q) {
                    B0();
                    this.u.notifyRebuffer();
                }
                R1();
            }
            if (this.K.e == 2) {
                i2 = 0;
                while (true) {
                    j2VarArr = this.a;
                    if (i2 >= j2VarArr.length) {
                        break;
                        break;
                    } else {
                        if (j2VarArr[i2].x(l1VarU)) {
                            n0(i2);
                        }
                        i2++;
                    }
                }
                e2Var2 = this.K;
                if (!e2Var2.g) {
                    this.s0 = j;
                } else {
                    this.s0 = j;
                }
            } else {
                this.s0 = j;
            }
            if (K1()) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (this.Y) {
            }
            e2Var = this.K;
            if (e2Var.p != z10) {
                this.K = e2Var.i(z10);
            }
            this.X = false;
            if (!z10) {
                V0(jUptimeMillis);
            }
            h6.m0.b();
        }
        j = -9223372036854775807L;
        z3 = false;
        if (z3) {
            this.O = false;
            o1(false, this.K.n, false, 5);
        }
        if (!z3) {
            if (this.K.e != 2) {
                if (this.K.e == 3) {
                    d2(K1(), false);
                    C1(2);
                    if (this.Q) {
                        B0();
                        this.u.notifyRebuffer();
                    }
                    R1();
                }
            } else if (this.K.e == 3) {
                d2(K1(), false);
                C1(2);
                if (this.Q) {
                    B0();
                    this.u.notifyRebuffer();
                }
                R1();
            }
        } else if (this.K.e != 2) {
            if (this.K.e == 3) {
                d2(K1(), false);
                C1(2);
                if (this.Q) {
                    B0();
                    this.u.notifyRebuffer();
                }
                R1();
            }
        } else if (this.K.e == 3) {
            d2(K1(), false);
            C1(2);
            if (this.Q) {
                B0();
                this.u.notifyRebuffer();
            }
            R1();
        }
        if (this.K.e == 2) {
            i2 = 0;
            while (true) {
                j2VarArr = this.a;
                if (i2 >= j2VarArr.length) {
                    break;
                    break;
                } else {
                    if (j2VarArr[i2].x(l1VarU)) {
                        n0(i2);
                    }
                    i2++;
                }
            }
            e2Var2 = this.K;
            if (!e2Var2.g) {
                this.s0 = j;
            } else {
                this.s0 = j;
            }
        } else {
            this.s0 = j;
        }
        if (K1()) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (this.Y) {
        }
        e2Var = this.K;
        if (e2Var.p != z10) {
            this.K = e2Var.i(z10);
        }
        this.X = false;
        if (!z10) {
            V0(jUptimeMillis);
        }
        h6.m0.b();
    }

    private void z0() {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (e7.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onDiscontinuity();
                }
            }
        }
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void d(b7.c0 c0Var) {
        this.h.obtainMessage(9, c0Var).sendToTarget();
    }

    public void D(long j) {
        this.r0 = j;
    }

    public void D0() {
        this.h.obtainMessage(29).sendToTarget();
    }

    public boolean E1(Object obj, long j) {
        if (!this.M && this.j.getThread().isAlive()) {
            h6.j jVar = new h6.j(this.q);
            this.h.obtainMessage(30, new Pair(obj, jVar)).sendToTarget();
            if (j != -9223372036854775807L) {
                return jVar.c(j);
            }
        }
        return true;
    }

    public boolean F0() {
        if (this.M || !this.j.getThread().isAlive()) {
            return true;
        }
        this.M = true;
        h6.j jVar = new h6.j(this.q);
        this.h.obtainMessage(7, jVar).sendToTarget();
        return jVar.c(this.v);
    }

    public void G1(float f2) {
        this.h.obtainMessage(32, Float.valueOf(f2)).sendToTarget();
    }

    public void J0(int i, int i2, b7.d1 d1Var) {
        this.h.obtainMessage(20, i, i2, d1Var).sendToTarget();
    }

    public Looper L() {
        return this.j;
    }

    public void P1() {
        this.h.obtainMessage(6).sendToTarget();
    }

    public void W0(e6.d0 d0Var, int i, long j) {
        this.h.obtainMessage(3, new h(d0Var, i, j)).sendToTarget();
    }

    @Override // e7.x.a
    public void a(h2 h2Var) {
        this.h.sendEmptyMessage(26);
    }

    @Override // androidx.media3.exoplayer.f2.a
    public void b(f2 f2Var) {
        if (!this.M && this.j.getThread().isAlive()) {
            this.h.obtainMessage(14, f2Var).sendToTarget();
        } else {
            h6.t.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            f2Var.j(false);
        }
    }

    @Override // h7.t
    public void c(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        if (this.H) {
            this.h.obtainMessage(37).sendToTarget();
        }
    }

    @Override // f6.g.a
    public void executePlayerCommand(int i) {
        this.h.obtainMessage(33, i, 0).sendToTarget();
    }

    @Override // b7.c0.a
    public void f(b7.c0 c0Var) {
        this.h.obtainMessage(8, c0Var).sendToTarget();
    }

    public void f1(e6.c cVar, boolean z) {
        this.h.obtainMessage(31, z ? 1 : 0, 0, cVar).sendToTarget();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        b7.d0.b bVar;
        l1 l1VarY;
        int i2 = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    o1(z, i3 >> 4, true, i3 & 15);
                    break;
                case 2:
                    z();
                    break;
                case 3:
                    Y0((h) message.obj);
                    break;
                case 4:
                    q1((e6.y) message.obj);
                    break;
                case 5:
                    y1((l6.d0) message.obj);
                    break;
                case 6:
                    Q1(false, true);
                    break;
                case 7:
                    G0((h6.j) message.obj);
                    return true;
                case 8:
                    X((b7.c0) message.obj);
                    break;
                case 9:
                    S((b7.c0) message.obj);
                    break;
                case 10:
                    K0();
                    break;
                case 11:
                    t1(message.arg1);
                    break;
                case 12:
                    A1(message.arg1 != 0);
                    break;
                case 13:
                    h1(message.arg1 != 0, (h6.j) message.obj);
                    break;
                case 14:
                    b1((f2) message.obj);
                    break;
                case 15:
                    d1((f2) message.obj);
                    break;
                case 16:
                    Z((e6.y) message.obj, false);
                    break;
                case 17:
                    j1((b) message.obj);
                    break;
                case 18:
                    p((b) message.obj, message.arg1);
                    break;
                case 19:
                    y0((c) message.obj);
                    break;
                case 20:
                    I0(message.arg1, message.arg2, (b7.d1) message.obj);
                    break;
                case 21:
                    B1((b7.d1) message.obj);
                    break;
                case 22:
                    x0();
                    break;
                case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
                    m1(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    t();
                    break;
                case 26:
                    L0();
                    break;
                case 27:
                    U1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    r1((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    E0();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    F1(pair.first, (h6.j) pair.second);
                    break;
                case 31:
                    g1((e6.c) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    H1(((Float) message.obj).floatValue());
                    break;
                case 33:
                    Q(message.arg1);
                    break;
                case 34:
                    R();
                    break;
                case 35:
                    D1((h7.t) message.obj);
                    break;
                case 36:
                    v1(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.H = false;
                    h hVar = this.I;
                    if (hVar != null) {
                        Y0(hVar);
                        this.I = null;
                    }
                    break;
                case 38:
                    x1((l6.c0) message.obj);
                    break;
            }
        } catch (m e2) {
            e = e2;
            if (e.j == 1 && (l1VarY = this.s.y()) != null && e.o == null) {
                e = e.a(l1VarY.h.a);
            }
            if (e.j == 1 && (bVar = e.o) != null && f0(e.l, bVar)) {
                this.w0 = true;
                w();
                l1 l1VarX = this.s.x();
                l1 l1VarU = this.s.u();
                if (this.s.u() != l1VarX) {
                    while (l1VarU != null && l1VarU.k() != l1VarX) {
                        l1VarU = l1VarU.k();
                    }
                }
                this.s.N(l1VarU);
                if (this.K.e != 4) {
                    i0();
                    this.h.sendEmptyMessage(2);
                }
            } else {
                m mVar = this.q0;
                if (mVar != null) {
                    mVar.addSuppressed(e);
                    e = this.q0;
                }
                if (e.j == 1 && this.s.u() != this.s.y()) {
                    while (this.s.u() != this.s.y()) {
                        this.s.b();
                    }
                    l1 l1Var = (l1) com.google.common.base.s.s(this.s.u());
                    l0();
                    m1 m1Var = l1Var.h;
                    b7.d0.b bVar2 = m1Var.a;
                    long j = m1Var.b;
                    this.K = a0(bVar2, j, m1Var.c, j, true, 0);
                }
                if (e.p && (this.q0 == null || (i = e.a) == 5004 || i == 5003)) {
                    h6.t.i("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.q0 == null) {
                        this.q0 = e;
                    }
                    h6.p pVar = this.h;
                    pVar.a(pVar.obtainMessage(25, e));
                } else {
                    h6.t.d("ExoPlayerImplInternal", "Playback error", e);
                    Q1(true, false);
                    this.K = this.K.f(e);
                }
            }
        } catch (b7.b e3) {
            T(e3, 1002);
        } catch (e6.w e4) {
            int i4 = e4.b;
            if (i4 == 1) {
                i2 = e4.a ? 3001 : 3003;
            } else if (i4 == 4) {
                i2 = e4.a ? 3002 : 3004;
            }
            T(e4, i2);
        } catch (j6.g e5) {
            T(e5, e5.a);
        } catch (q6.m.a e10) {
            T(e10, e10.a);
        } catch (IOException e11) {
            T(e11, 2000);
        } catch (RuntimeException e12) {
            if ((e12 instanceof IllegalStateException) || (e12 instanceof IllegalArgumentException)) {
                i2 = 1004;
            }
            m mVarD = m.d(e12, i2);
            h6.t.d("ExoPlayerImplInternal", "Playback error", mVarD);
            Q1(true, false);
            this.K = this.K.f(mVarD);
        }
        l0();
        return true;
    }

    public void k1(List<d2.c> list, int i, long j, b7.d1 d1Var) {
        this.h.obtainMessage(17, new b(list, d1Var, i, j, null)).sendToTarget();
    }

    public void n1(boolean z, int i, int i2) {
        this.h.obtainMessage(1, z ? 1 : 0, i | (i2 << 4)).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.e.a
    public void onPlaybackParametersChanged(e6.y yVar) {
        this.h.obtainMessage(16, yVar).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.d2.d
    public void onPlaylistUpdateRequested() {
        this.h.removeMessages(2);
        this.h.sendEmptyMessage(22);
    }

    @Override // e7.x.a
    public void onTrackSelectionsInvalidated() {
        this.h.sendEmptyMessage(10);
    }

    public void p1(e6.y yVar) {
        this.h.obtainMessage(4, yVar).sendToTarget();
    }

    public void s1(int i) {
        this.h.obtainMessage(11, i, 0).sendToTarget();
    }

    @Override // f6.g.a
    public void setVolumeMultiplier(float f2) {
        this.h.sendEmptyMessage(34);
    }

    public void u1(boolean z) {
        this.h.obtainMessage(36, Boolean.valueOf(z)).sendToTarget();
    }

    public void w1(l6.c0 c0Var) {
        this.h.obtainMessage(38, c0Var).sendToTarget();
    }

    public void z1(boolean z) {
        this.h.obtainMessage(12, z ? 1 : 0, 0).sendToTarget();
    }
}
