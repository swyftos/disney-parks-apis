package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i1 implements Handler.Callback, z6.c0.a, androidx.media3.exoplayer.trackselection.x.a, d2.d, androidx.media3.exoplayer.e.a, f2.a, androidx.media3.common.audio.g.a, c7.t {
    private static final long l0 = z5.t0.F1(10000);
    private final boolean A;
    private final androidx.media3.common.audio.g B;
    private final boolean C;
    private f6.l0 D;
    private f6.l0 F;
    private boolean G;
    private boolean H;
    private h I;
    private int J;
    private e2 K;
    private e L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean R;
    private int S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private h Y;
    private long Z;
    private final j2[] a;
    private long a0;
    private final i2[] b;
    private int b0;
    private final boolean[] c;
    private boolean c0;
    private final androidx.media3.exoplayer.trackselection.x d;
    private m d0;
    private final androidx.media3.exoplayer.trackselection.y e;
    private long e0;
    private final j1 f;
    private final androidx.media3.exoplayer.upstream.d g;
    private ExoPlayer.c g0;
    private final z5.r h;
    private final f6.g0 i;
    private final Looper j;
    private boolean j0;
    private final x5.d0.c k;
    private final x5.d0.b l;
    private final long m;
    private final boolean n;
    private final androidx.media3.exoplayer.e o;
    private final ArrayList<d> p;
    private final z5.i q;
    private final f r;
    private final o1 s;
    private final d2 t;
    private final f6.e0 u;
    private final long v;
    private final g6.k2 w;
    private final boolean x;
    private final g6.a y;
    private final z5.r z;
    private long i0 = -9223372036854775807L;
    private float k0 = 1.0f;
    private f6.k0 E = f6.k0.j;
    private long f0 = -9223372036854775807L;
    private long Q = -9223372036854775807L;
    private x5.d0 h0 = x5.d0.a;

    class a implements h2.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.h2.a
        public void a() {
            i1.this.V = true;
        }

        @Override // androidx.media3.exoplayer.h2.a
        public void b() {
            if (i1.this.g0() || i1.this.W) {
                i1.this.h.l(2);
            }
        }
    }

    private static final class b {
        private final List<d2.c> a;
        private final z6.d1 b;
        private final int c;
        private final long d;

        /* synthetic */ b(List list, z6.d1 d1Var, int i, long j, a aVar) {
            this(list, d1Var, i, j);
        }

        private b(List<d2.c> list, z6.d1 d1Var, int i, long j) {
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
        public final z6.d1 d;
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
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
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
                com.google.common.base.p.d(i == 5);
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
        public final z6.d0.b a;
        public final long b;
        public final long c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public g(z6.d0.b bVar, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.a = bVar;
            this.b = j;
            this.c = j2;
            this.d = z;
            this.e = z2;
            this.f = z3;
        }
    }

    private static final class h {
        public final x5.d0 a;
        public final int b;
        public final long c;

        public h(x5.d0 d0Var, int i, long j) {
            this.a = d0Var;
            this.b = i;
            this.c = j;
        }
    }

    public i1(Context context, h2[] h2VarArr, h2[] h2VarArr2, androidx.media3.exoplayer.trackselection.x xVar, androidx.media3.exoplayer.trackselection.y yVar, j1 j1Var, androidx.media3.exoplayer.upstream.d dVar, int i, boolean z, g6.a aVar, f6.l0 l0Var, f6.e0 e0Var, long j, boolean z2, boolean z3, Looper looper, z5.i iVar, f fVar, g6.k2 k2Var, f6.g0 g0Var, ExoPlayer.c cVar, final c7.t tVar, boolean z4) {
        this.r = fVar;
        this.d = xVar;
        this.e = yVar;
        this.f = j1Var;
        this.g = dVar;
        this.S = i;
        this.T = z;
        this.D = l0Var;
        this.u = e0Var;
        this.v = j;
        this.e0 = j;
        this.N = z2;
        this.x = z3;
        this.q = iVar;
        this.w = k2Var;
        this.g0 = cVar;
        this.y = aVar;
        this.C = z4;
        this.m = j1Var.m(k2Var);
        this.n = j1Var.e(k2Var);
        e2 e2VarK = e2.k(yVar);
        this.K = e2VarK;
        this.L = new e(e2VarK);
        this.b = new i2[h2VarArr.length];
        this.c = new boolean[h2VarArr.length];
        i2.a aVarD = xVar.d();
        this.a = new j2[h2VarArr.length];
        boolean z5 = false;
        for (int i2 = 0; i2 < h2VarArr.length; i2++) {
            h2VarArr[i2].p(i2, k2Var, iVar);
            this.b[i2] = h2VarArr[i2].N();
            if (aVarD != null) {
                this.b[i2].O(aVarD);
            }
            h2 h2Var = h2VarArr2[i2];
            if (h2Var != null) {
                h2Var.p(i2, k2Var, iVar);
                z5 = true;
            }
            this.a[i2] = new j2(h2VarArr[i2], h2VarArr2[i2], i2);
        }
        this.A = z5;
        this.o = new androidx.media3.exoplayer.e(this, iVar);
        this.p = new ArrayList<>();
        this.k = new x5.d0.c();
        this.l = new x5.d0.b();
        xVar.e(this, dVar);
        this.c0 = true;
        z5.r rVarC = iVar.c(looper, (Handler.Callback) null);
        this.z = rVarC;
        this.s = new o1(aVar, rVarC, new l1.a() { // from class: androidx.media3.exoplayer.f1
            @Override // androidx.media3.exoplayer.l1.a
            public final l1 a(m1 m1Var, long j2) {
                return this.a.y(m1Var, j2);
            }
        }, cVar);
        this.t = new d2(this, aVar, rVarC, k2Var);
        f6.g0 g0Var2 = g0Var == null ? new f6.g0() : g0Var;
        this.i = g0Var2;
        Looper looperA = g0Var2.a();
        this.j = looperA;
        z5.r rVarC2 = iVar.c(looperA, this);
        this.h = rVarC2;
        this.B = new androidx.media3.common.audio.g(context, looperA, this);
        rVarC2.d(35, new c7.t() { // from class: androidx.media3.exoplayer.g1
            @Override // c7.t
            public final void onVideoFrameAboutToBeRendered(long j2, long j3, androidx.media3.common.a aVar2, MediaFormat mediaFormat) {
                i1.m(this.a, tVar, j2, j3, aVar2, mediaFormat);
            }
        }).a();
    }

    private void A() {
        if (this.A && w()) {
            for (j2 j2Var : this.a) {
                int iH = j2Var.h();
                j2Var.c(this.o);
                this.X -= iH - j2Var.h();
            }
            this.i0 = -9223372036854775807L;
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void A0() {
        l1 l1VarY = this.s.y();
        if (l1VarY == null || this.s.u() == l1VarY || l1VarY.i || !i2()) {
            return;
        }
        this.s.y().i = true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void A1(f6.k0 k0Var) {
        this.E = k0Var;
        v();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void B(int i) {
        int iH = this.a[i].h();
        this.a[i].b(this.o);
        s0(i, false);
        this.X -= iH;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void B0() throws Throwable {
        a0(this.t.i(), true);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void C() {
        for (int i = 0; i < this.a.length; i++) {
            B(i);
        }
        this.i0 = -9223372036854775807L;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void C0(c cVar) throws Throwable {
        this.L.b(1);
        a0(this.t.v(cVar.a, cVar.b, cVar.c, cVar.d), false);
    }

    private void C1(f6.l0 l0Var) {
        this.D = l0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX INFO: Thrown type has an unknown type hierarchy: z5.k0 */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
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
    private void D() throws x5.x, z5.k0, IOException {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        boolean z5;
        e2 e2Var;
        int i;
        int i2;
        j2[] j2VarArr;
        e2 e2Var2;
        long jA = this.q.a();
        this.h.n(2);
        if (!this.C) {
            Z1();
        }
        int i3 = this.K.e;
        if (i3 == 1 || i3 == 4) {
            return;
        }
        if (this.C) {
            Z1();
        }
        l1 l1VarU = this.s.u();
        if (l1VarU == null) {
            Y0(jA);
            return;
        }
        z5.p0.a("doSomeWork");
        e2();
        if (l1VarU.f) {
            this.a0 = z5.t0.U0(this.q.elapsedRealtime());
            l1VarU.a.x(this.K.s - this.m, this.n);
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
                    s0(i4, false);
                } else {
                    j2Var.I(this.Z, this.a0);
                    z = z && j2Var.t();
                    boolean zA = j2Var.a(l1VarU);
                    s0(i4, zA);
                    z2 = z2 && zA;
                    if (!zA) {
                        r0(i4);
                    }
                }
                i4++;
            }
        } else {
            l1VarU.a.u();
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
                    r1(false, this.K.n, false, 5);
                }
                if (!z3 && l1VarU.h.j) {
                    G1(4);
                    V1();
                } else if (this.K.e != 2 && Q1(z2)) {
                    G1(3);
                    this.d0 = null;
                    if (O1()) {
                        h2(false, false);
                        this.o.g();
                        S1();
                    }
                } else if (this.K.e == 3 && (this.X != 0 ? !z2 : !k0())) {
                    h2(O1(), false);
                    G1(2);
                    if (this.P) {
                        F0();
                        this.u.d();
                    }
                    V1();
                }
                if (this.K.e == 2) {
                    i2 = 0;
                    while (true) {
                        j2VarArr = this.a;
                        if (i2 >= j2VarArr.length) {
                            break;
                        }
                        if (j2VarArr[i2].x(l1VarU)) {
                            r0(i2);
                        }
                        i2++;
                    }
                    e2Var2 = this.K;
                    if (!e2Var2.g || e2Var2.r >= 500000 || !i0(this.s.n()) || !O1()) {
                        this.f0 = j;
                    } else if (this.f0 == j) {
                        this.f0 = this.q.elapsedRealtime();
                    } else if (this.q.elapsedRealtime() - this.f0 >= 4000) {
                        throw new z5.k0(0, 4000);
                    }
                } else {
                    this.f0 = j;
                }
                if (O1() || this.K.e != 3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                z5 = !this.W && this.V && z4;
                e2Var = this.K;
                if (e2Var.p != z5) {
                    this.K = e2Var.i(z5);
                }
                this.V = false;
                if (!z5 && (i = this.K.e) != 4 && (z4 || i == 2 || (i == 3 && this.X != 0))) {
                    Y0(jA);
                }
                z5.p0.b();
            }
            j = -9223372036854775807L;
            z3 = true;
            if (z3) {
                this.O = false;
                r1(false, this.K.n, false, 5);
            }
            if (!z3) {
                if (this.K.e != 2) {
                    if (this.K.e == 3) {
                        h2(O1(), false);
                        G1(2);
                        if (this.P) {
                            F0();
                            this.u.d();
                        }
                        V1();
                    }
                } else if (this.K.e == 3) {
                    h2(O1(), false);
                    G1(2);
                    if (this.P) {
                        F0();
                        this.u.d();
                    }
                    V1();
                }
            } else if (this.K.e != 2) {
                if (this.K.e == 3) {
                    h2(O1(), false);
                    G1(2);
                    if (this.P) {
                        F0();
                        this.u.d();
                    }
                    V1();
                }
            } else if (this.K.e == 3) {
                h2(O1(), false);
                G1(2);
                if (this.P) {
                    F0();
                    this.u.d();
                }
                V1();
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
                            r0(i2);
                        }
                        i2++;
                    }
                }
                e2Var2 = this.K;
                if (!e2Var2.g) {
                    this.f0 = j;
                } else {
                    this.f0 = j;
                }
            } else {
                this.f0 = j;
            }
            if (O1()) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (this.W) {
            }
            e2Var = this.K;
            if (e2Var.p != z5) {
                this.K = e2Var.i(z5);
            }
            this.V = false;
            if (!z5) {
                Y0(jA);
            }
            z5.p0.b();
        }
        j = -9223372036854775807L;
        z3 = false;
        if (z3) {
            this.O = false;
            r1(false, this.K.n, false, 5);
        }
        if (!z3) {
            if (this.K.e != 2) {
                if (this.K.e == 3) {
                    h2(O1(), false);
                    G1(2);
                    if (this.P) {
                        F0();
                        this.u.d();
                    }
                    V1();
                }
            } else if (this.K.e == 3) {
                h2(O1(), false);
                G1(2);
                if (this.P) {
                    F0();
                    this.u.d();
                }
                V1();
            }
        } else if (this.K.e != 2) {
            if (this.K.e == 3) {
                h2(O1(), false);
                G1(2);
                if (this.P) {
                    F0();
                    this.u.d();
                }
                V1();
            }
        } else if (this.K.e == 3) {
            h2(O1(), false);
            G1(2);
            if (this.P) {
                F0();
                this.u.d();
            }
            V1();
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
                        r0(i2);
                    }
                    i2++;
                }
            }
            e2Var2 = this.K;
            if (!e2Var2.g) {
                this.f0 = j;
            } else {
                this.f0 = j;
            }
        } else {
            this.f0 = j;
        }
        if (O1()) {
            z4 = false;
        } else {
            z4 = false;
        }
        if (this.W) {
        }
        e2Var = this.K;
        if (e2Var.p != z5) {
            this.K = e2Var.i(z5);
        }
        this.V = false;
        if (!z5) {
            Y0(jA);
        }
        z5.p0.b();
    }

    private void D0() {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onDiscontinuity();
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void E(l1 l1Var, int i, boolean z, long j) throws x5.x {
        j2 j2Var = this.a[i];
        if (j2Var.y()) {
            return;
        }
        boolean z2 = l1Var == this.s.u();
        androidx.media3.exoplayer.trackselection.y yVarP = l1Var.p();
        f6.i0 i0Var = yVarP.b[i];
        androidx.media3.exoplayer.trackselection.r rVar = yVarP.c[i];
        boolean z3 = O1() && this.K.e == 3;
        boolean z4 = !z && z3;
        this.X++;
        j2Var.e(i0Var, rVar, l1Var.c[i], this.Z, z4, z2, j, l1Var.m(), l1Var.h.a, this.o);
        j2Var.n(11, new a(), l1Var);
        if (z3 && z2) {
            j2Var.W();
        }
    }

    private void E0(boolean z) {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onPlayWhenReadyChanged(z);
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void E1(boolean z) throws x5.x {
        this.T = z;
        int iY = this.s.Y(this.K.a, z);
        if ((iY & 1) != 0) {
            a1(true);
        } else if ((iY & 2) != 0) {
            A();
        }
        Y(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void F() throws x5.x {
        G(new boolean[this.a.length], this.s.y().n());
    }

    private void F0() {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onRebuffer();
                }
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void F1(z6.d1 d1Var) throws Throwable {
        this.L.b(1);
        a0(this.t.D(d1Var), false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void G(boolean[] zArr, long j) throws x5.x {
        i1 i1Var;
        long j2;
        l1 l1VarY = this.s.y();
        androidx.media3.exoplayer.trackselection.y yVarP = l1VarY.p();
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
                i1Var.E(l1VarY, i2, zArr[i2], j2);
            }
            i2++;
            this = i1Var;
            j = j2;
        }
    }

    private void G1(int i) {
        e2 e2Var = this.K;
        if (e2Var.e != i) {
            if (i != 2) {
                this.f0 = -9223372036854775807L;
            }
            if (i != 3 && e2Var.p) {
                this.K = e2Var.i(false);
            }
            this.K = this.K.h(i);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void H1(c7.t tVar) {
        for (j2 j2Var : this.a) {
            j2Var.T(tVar);
        }
    }

    private com.google.common.collect.j0<x5.u> I(androidx.media3.exoplayer.trackselection.r[] rVarArr) {
        com.google.common.collect.j0.a aVar = new com.google.common.collect.j0.a();
        boolean z = false;
        for (androidx.media3.exoplayer.trackselection.r rVar : rVarArr) {
            if (rVar != null) {
                x5.u uVar = rVar.getFormat(0).l;
                if (uVar == null) {
                    aVar.i(new x5.u(new x5.u.a[0]));
                } else {
                    aVar.i(uVar);
                    z = true;
                }
            }
        }
        return z ? aVar.m() : com.google.common.collect.j0.w();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void I0() {
        this.L.b(1);
        P0(false, false, false, true);
        this.f.r(this.w);
        G1(this.K.a.q() ? 4 : 2);
        b2();
        this.t.w(this.g.h());
        this.h.l(2);
    }

    private long J() {
        e2 e2Var = this.K;
        return M(e2Var.a, e2Var.b.a, e2Var.s);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void J1(Object obj, z5.l lVar) {
        for (j2 j2Var : this.a) {
            j2Var.U(obj);
        }
        int i = this.K.e;
        if (i == 3 || i == 2) {
            this.h.l(2);
        }
        if (lVar != null) {
            lVar.g();
        }
    }

    private long K(l1 l1Var) {
        com.google.common.base.p.y(l1Var.f);
        return (long) ((l1Var.n() - this.Z) / this.o.c().a);
    }

    private void K0(z5.l lVar) {
        try {
            P0(true, false, true, false);
            L0();
            this.f.q(this.w);
            this.B.h();
            this.d.j();
            G1(1);
        } finally {
            this.h.e((Object) null);
            this.i.b();
            lVar.g();
        }
    }

    private long L() {
        long jMin = this.K.e == 3 ? 1000L : l0;
        for (j2 j2Var : this.a) {
            jMin = Math.min(jMin, z5.t0.F1(j2Var.j(this.Z, this.a0)));
        }
        if (!this.K.n()) {
            return jMin;
        }
        l1 l1VarK = this.s.u() != null ? this.s.u().k() : null;
        return (l1VarK == null || ((float) this.Z) + (((float) z5.t0.U0(jMin)) * this.K.o.a) < ((float) l1VarK.n())) ? jMin : Math.min(jMin, l0);
    }

    private void L0() {
        for (int i = 0; i < this.a.length; i++) {
            this.b[i].z();
            this.a[i].H();
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void L1(float f2) {
        this.k0 = f2;
        float f3 = f2 * this.B.f();
        for (j2 j2Var : this.a) {
            j2Var.V(f3);
        }
    }

    private long M(x5.d0 d0Var, Object obj, long j) {
        d0Var.n(d0Var.h(obj, this.l).c, this.k);
        x5.d0.c cVar = this.k;
        if (cVar.f != -9223372036854775807L && cVar.f()) {
            x5.d0.c cVar2 = this.k;
            if (cVar2.i) {
                return z5.t0.U0(cVar2.a() - this.k.f) - (j + this.l.o());
            }
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void M0(int i, int i2, z6.d1 d1Var) throws Throwable {
        this.L.b(1);
        a0(this.t.A(i, i2, d1Var), false);
    }

    private boolean M1() {
        l1 l1VarU;
        l1 l1VarK;
        return O1() && !this.O && (l1VarU = this.s.u()) != null && (l1VarK = l1VarU.k()) != null && this.Z >= l1VarK.n() && l1VarK.i;
    }

    private long N(l1 l1Var) {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void N0() throws x5.x {
        float f2 = this.o.c().a;
        l1 l1VarY = this.s.y();
        androidx.media3.exoplayer.trackselection.y yVar = null;
        boolean z = true;
        for (l1 l1VarU = this.s.u(); l1VarU != null && l1VarU.f; l1VarU = l1VarU.k()) {
            e2 e2Var = this.K;
            androidx.media3.exoplayer.trackselection.y yVarZ = l1VarU.z(f2, e2Var.a, e2Var.l);
            if (l1VarU == this.s.u()) {
                yVar = yVarZ;
            }
            if (!yVarZ.a(l1VarU.p())) {
                if (z) {
                    l1 l1VarU2 = this.s.u();
                    boolean z2 = (this.s.N(l1VarU2) & 1) != 0;
                    boolean[] zArr = new boolean[this.a.length];
                    long jB = l1VarU2.b((androidx.media3.exoplayer.trackselection.y) com.google.common.base.p.s(yVar), this.K.s, z2, zArr);
                    e2 e2Var2 = this.K;
                    boolean z3 = (e2Var2.e == 4 || jB == e2Var2.s) ? false : true;
                    e2 e2Var3 = this.K;
                    this.K = e0(e2Var3.b, jB, e2Var3.c, e2Var3.d, z3, 5);
                    if (z3) {
                        R0(jB, true);
                    }
                    A();
                    boolean[] zArr2 = new boolean[this.a.length];
                    int i = 0;
                    while (true) {
                        j2[] j2VarArr = this.a;
                        if (i >= j2VarArr.length) {
                            break;
                        }
                        int iH = j2VarArr[i].h();
                        zArr2[i] = this.a[i].y();
                        this.a[i].B(l1VarU2.c[i], this.o, this.Z, zArr[i]);
                        if (iH - this.a[i].h() > 0) {
                            s0(i, false);
                        }
                        this.X -= iH - this.a[i].h();
                        i++;
                    }
                    G(zArr2, this.Z);
                    l1VarU2.i = true;
                } else {
                    this.s.N(l1VarU);
                    if (l1VarU.f) {
                        long jMax = Math.max(l1VarU.h.b, l1VarU.C(this.Z));
                        if (this.A && w() && this.s.x() == l1VarU) {
                            A();
                        }
                        l1VarU.a(yVarZ, jMax, false);
                    }
                }
                Y(true);
                if (this.K.e != 4) {
                    m0();
                    e2();
                    this.h.l(2);
                    return;
                }
                return;
            }
            if (l1VarU == l1VarY) {
                z = false;
            }
        }
    }

    private boolean N1() {
        if (!i0(this.s.n())) {
            return false;
        }
        l1 l1VarN = this.s.n();
        long jT = T(l1VarN.l());
        j1.a aVar = new j1.a(this.w, this.K.a, l1VarN.h.a, l1VarN == this.s.u() ? l1VarN.C(this.Z) : l1VarN.C(this.Z) - l1VarN.h.b, jT, this.o.c().a, this.K.l, this.P, R1(this.K.a, l1VarN.h.a) ? this.u.c() : -9223372036854775807L, this.Q);
        boolean zF = this.f.f(aVar);
        l1 l1VarU = this.s.u();
        if (zF || !l1VarU.f || jT >= 500000 || (this.m <= 0 && !this.n)) {
            return zF;
        }
        l1VarU.a.x(this.K.s, false);
        return this.f.f(aVar);
    }

    private Pair<z6.d0.b, Long> O(x5.d0 d0Var) {
        if (d0Var.q()) {
            return Pair.create(e2.l(), 0L);
        }
        Pair pairJ = d0Var.j(this.k, this.l, d0Var.a(this.T), -9223372036854775807L);
        z6.d0.b bVarQ = this.s.Q(d0Var, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (bVarQ.b()) {
            d0Var.h(bVarQ.a, this.l);
            jLongValue = bVarQ.c == this.l.l(bVarQ.b) ? this.l.g() : 0L;
        }
        return Pair.create(bVarQ, Long.valueOf(jLongValue));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void O0() throws x5.x {
        N0();
        a1(true);
    }

    private boolean O1() {
        e2 e2Var = this.K;
        return e2Var.l && e2Var.n == 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c A[PHI: r2 r6 r8
  0x009c: PHI (r2v2 z6.d0$b) = (r2v1 z6.d0$b), (r2v12 z6.d0$b) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:26:0x0072, B:28:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e3 A[PHI: r0
  0x00e3: PHI (r0v12 x5.d0) = (r0v11 x5.d0), (r0v11 x5.d0), (r0v22 x5.d0), (r0v22 x5.d0) binds: [B:32:0x00a9, B:34:0x00ad, B:36:0x00be, B:38:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    private void P0(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        x5.d0 d0Var;
        z6.d0.b bVar;
        this.h.n(2);
        this.H = false;
        if (this.I != null) {
            this.L.b(1);
            this.I = null;
        }
        this.d0 = null;
        h2(false, true);
        this.o.i();
        this.Z = 1000000000000L;
        try {
            C();
        } catch (m | RuntimeException e2) {
            z5.v.d("ExoPlayerImplInternal", "Disable failed.", e2);
        }
        if (z) {
            for (j2 j2Var : this.a) {
                try {
                    j2Var.L();
                } catch (RuntimeException e3) {
                    z5.v.d("ExoPlayerImplInternal", "Reset failed.", e3);
                }
            }
        }
        this.X = 0;
        e2 e2Var = this.K;
        z6.d0.b bVar2 = e2Var.b;
        long jLongValue = e2Var.s;
        long j = (this.K.b.b() || l0(this.K, this.l)) ? this.K.c : this.K.s;
        if (z2) {
            this.Y = null;
            Pair<z6.d0.b, Long> pairO = O(this.K.a);
            bVar2 = (z6.d0.b) pairO.first;
            jLongValue = ((Long) pairO.second).longValue();
            j = -9223372036854775807L;
            z5 = bVar2.equals(this.K.b) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        this.s.g();
        this.R = false;
        x5.d0 d0VarE = this.K.a;
        if (z3 && (d0VarE instanceof g2)) {
            d0VarE = ((g2) d0VarE).E(this.t.q());
            if (bVar2.b != -1) {
                d0VarE.h(bVar2.a, this.l);
                if (d0VarE.n(this.l.c, this.k).f()) {
                    d0Var = d0VarE;
                    bVar = new z6.d0.b(bVar2.a, bVar2.d);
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
        z6.l1 l1Var = z5 ? z6.l1.d : e2Var2.h;
        androidx.media3.exoplayer.trackselection.y yVar = z5 ? this.e : e2Var2.i;
        com.google.common.collect.j0 j0VarW = z5 ? com.google.common.collect.j0.w() : e2Var2.j;
        e2 e2Var3 = this.K;
        this.K = new e2(d0Var, bVar, j3, j2, i, mVar, false, l1Var, yVar, j0VarW, bVar, e2Var3.l, e2Var3.m, e2Var3.n, e2Var3.o, j2, 0L, j2, 0L, false);
        if (z3) {
            this.s.M();
            this.t.y();
        }
    }

    private boolean P1(l1 l1Var, long j) {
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
            z6.c0 c0Var = l1Var.a;
            long j2 = this.K.s;
            f6.l0 l0Var = f6.l0.e;
            if (c0Var.c(j2, l0Var) == l1Var.a.c(j, l0Var)) {
                return true;
            }
        }
        return false;
    }

    private f6.l0 Q(long j) {
        f6.k0 k0Var;
        Double d2;
        if (!this.G || j == -9223372036854775807L || (d2 = (k0Var = this.E).b) == null || k0Var.c == null) {
            return this.D;
        }
        double d3 = j;
        double dDoubleValue = d2.doubleValue() * d3;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jF = lb0.b.f(dDoubleValue, roundingMode);
        long jF2 = lb0.b.f(this.E.c.doubleValue() * d3, roundingMode);
        f6.l0 l0Var = this.F;
        if (l0Var == null || l0Var.a != jF || l0Var.b != jF2) {
            this.F = new f6.l0(jF, jF2);
        }
        return this.F;
    }

    private void Q0() {
        l1 l1VarU = this.s.u();
        this.O = l1VarU != null && l1VarU.h.i && this.N;
    }

    private boolean Q1(boolean z) {
        if (this.X == 0) {
            return k0();
        }
        boolean z2 = false;
        if (!z) {
            return false;
        }
        if (!this.K.g) {
            return true;
        }
        l1 l1VarU = this.s.u();
        long jC = R1(this.K.a, l1VarU.h.a) ? this.u.c() : -9223372036854775807L;
        l1 l1VarN = this.s.n();
        boolean z3 = l1VarN.s() && l1VarN.h.j;
        if (l1VarN.h.a.b() && !l1VarN.f) {
            z2 = true;
        }
        if (z3 || z2) {
            return true;
        }
        return this.f.j(new j1.a(this.w, this.K.a, l1VarU.h.a, l1VarU.C(this.Z), T(l1VarN.j()), this.o.c().a, this.K.l, this.P, jC, this.Q));
    }

    private long R() {
        if (this.K.e != 3 || O1()) {
            return l0;
        }
        return 1000L;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void R0(long j, boolean z) {
        l1 l1VarU = this.s.u();
        long jD = l1VarU == null ? j + 1000000000000L : l1VarU.D(j);
        this.Z = jD;
        this.o.e(jD);
        for (j2 j2Var : this.a) {
            j2Var.M(l1VarU, this.Z, z);
        }
        D0();
    }

    private boolean R1(x5.d0 d0Var, z6.d0.b bVar) {
        if (!bVar.b() && !d0Var.q()) {
            d0Var.n(d0Var.h(bVar.a, this.l).c, this.k);
            if (this.k.f()) {
                x5.d0.c cVar = this.k;
                if (cVar.i && cVar.f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private long S() {
        return T(this.K.q);
    }

    private static void S0(x5.d0 d0Var, d dVar, x5.d0.c cVar, x5.d0.b bVar) {
        int i = d0Var.n(d0Var.h(dVar.d, bVar).c, cVar).o;
        Object obj = d0Var.g(i, bVar, true).b;
        long j = bVar.d;
        dVar.c(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void S1() {
        l1 l1VarU = this.s.u();
        if (l1VarU == null) {
            return;
        }
        androidx.media3.exoplayer.trackselection.y yVarP = l1VarU.p();
        for (int i = 0; i < this.a.length; i++) {
            if (yVarP.c(i)) {
                this.a[i].W();
            }
        }
    }

    private long T(long j) {
        l1 l1VarN = this.s.n();
        if (l1VarN == null) {
            return 0L;
        }
        return Math.max(0L, j - l1VarN.C(this.Z));
    }

    private static boolean T0(d dVar, x5.d0 d0Var, x5.d0 d0Var2, int i, boolean z, x5.d0.c cVar, x5.d0.b bVar) {
        Object obj = dVar.d;
        if (obj == null) {
            Pair<Object, Long> pairW0 = W0(d0Var, new h(dVar.a.g(), dVar.a.c(), dVar.a.e() == Long.MIN_VALUE ? -9223372036854775807L : z5.t0.U0(dVar.a.e())), false, i, z, cVar, bVar);
            if (pairW0 == null) {
                return false;
            }
            dVar.c(d0Var.b(pairW0.first), ((Long) pairW0.second).longValue(), pairW0.first);
            if (dVar.a.e() == Long.MIN_VALUE) {
                S0(d0Var, dVar, cVar, bVar);
            }
            return true;
        }
        int iB = d0Var.b(obj);
        if (iB == -1) {
            return false;
        }
        if (dVar.a.e() == Long.MIN_VALUE) {
            S0(d0Var, dVar, cVar, bVar);
            return true;
        }
        dVar.b = iB;
        d0Var2.h(dVar.d, bVar);
        if (bVar.f && d0Var2.n(bVar.c, cVar).n == d0Var2.b(dVar.d)) {
            Pair pairJ = d0Var.j(cVar, bVar, d0Var.h(dVar.d, bVar).c, dVar.c + bVar.o());
            dVar.c(d0Var.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void U(int i) {
        e2 e2Var = this.K;
        d2(e2Var.l, i, e2Var.n, e2Var.m);
    }

    private void U0(x5.d0 d0Var, x5.d0 d0Var2) {
        if (d0Var.q() && d0Var2.q()) {
            return;
        }
        int size = this.p.size() - 1;
        while (size >= 0) {
            x5.d0 d0Var3 = d0Var;
            x5.d0 d0Var4 = d0Var2;
            if (!T0(this.p.get(size), d0Var3, d0Var4, this.S, this.T, this.k, this.l)) {
                this.p.get(size).a.j(false);
                this.p.remove(size);
            }
            size--;
            d0Var = d0Var3;
            d0Var2 = d0Var4;
        }
        Collections.sort(this.p);
    }

    private void U1(boolean z, boolean z2) {
        P0(z || !this.U, false, true, false);
        this.L.b(z2 ? 1 : 0);
        this.f.h(this.w);
        this.B.n(this.K.l, 1);
        G1(1);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void V() {
        L1(this.k0);
    }

    /* JADX WARN: Code duplicated, block: B:98:0x021b  */
    private static g V0(x5.d0 d0Var, e2 e2Var, h hVar, o1 o1Var, int i, boolean z, x5.d0.c cVar, x5.d0.b bVar) {
        x5.d0 d0Var2;
        x5.d0.b bVar2;
        int iA;
        long jP;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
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
        boolean z10;
        boolean z11;
        boolean z12;
        if (d0Var.q()) {
            return new g(e2.l(), 0L, -9223372036854775807L, false, true, false);
        }
        z6.d0.b bVar3 = e2Var.b;
        Object obj = bVar3.a;
        boolean zL0 = l0(e2Var, bVar);
        long j4 = (e2Var.b.b() || zL0) ? e2Var.c : e2Var.s;
        boolean z13 = false;
        int i5 = -1;
        if (hVar != null) {
            d0Var2 = d0Var;
            Pair<Object, Long> pairW0 = W0(d0Var2, hVar, true, i, z, cVar, bVar);
            if (pairW0 == null) {
                iA = d0Var2.a(z);
                jLongValue2 = j4;
                z10 = false;
                z11 = false;
                z12 = true;
            } else {
                if (hVar.c == -9223372036854775807L) {
                    iA = d0Var2.h(pairW0.first, bVar).c;
                    jLongValue2 = j4;
                    z10 = false;
                } else {
                    obj = pairW0.first;
                    jLongValue2 = ((Long) pairW0.second).longValue();
                    iA = -1;
                    z10 = true;
                }
                z11 = e2Var.e == 4;
                z12 = false;
            }
            z4 = z10;
            z2 = z11;
            z3 = z12;
            bVar2 = bVar;
            i5 = -1;
            jP = jLongValue2;
        } else {
            d0Var2 = d0Var;
            if (e2Var.a.q()) {
                iA = d0Var2.a(z);
            } else if (d0Var2.b(obj) == -1) {
                int iX0 = X0(cVar, bVar, i, z, obj, e2Var.a, d0Var2);
                if (iX0 == -1) {
                    d0Var2 = d0Var2;
                    iX0 = d0Var2.a(z);
                    z5 = true;
                } else {
                    d0Var2 = d0Var2;
                    z5 = false;
                }
                iA = iX0;
                obj = obj;
                bVar2 = bVar;
                z3 = z5;
                z2 = false;
                z4 = false;
                jP = j4;
            } else if (j4 == -9223372036854775807L) {
                iA = d0Var2.h(obj, bVar).c;
                obj = obj;
            } else if (zL0) {
                e2Var.a.h(bVar3.a, bVar);
                if (e2Var.a.n(bVar.c, cVar).n == e2Var.a.b(bVar3.a)) {
                    bVar2 = bVar;
                    Pair pairJ = d0Var2.j(cVar, bVar2, d0Var2.h(obj, bVar).c, bVar.o() + j4);
                    obj = pairJ.first;
                    i5 = -1;
                    jP = ((Long) pairJ.second).longValue();
                } else {
                    bVar2 = bVar;
                    if (d0Var2.h(obj, bVar2).d != -9223372036854775807L) {
                        i5 = -1;
                        jP = z5.t0.p(j4, 0L, bVar2.d - 1);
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
            Pair pairJ2 = d0Var2.j(cVar, bVar2, iA, -9223372036854775807L);
            obj = pairJ2.first;
            jLongValue = ((Long) pairJ2.second).longValue();
            j = -9223372036854775807L;
        } else {
            obj = obj;
            jLongValue = jP;
            j = jLongValue;
        }
        Object obj2 = obj;
        z6.d0.b bVarQ = o1Var.Q(d0Var2, obj2, jLongValue);
        int i10 = bVarQ.e;
        boolean z14 = i10 == i5 || ((i4 = bVar3.e) != i5 && i10 >= i4);
        boolean zEquals = bVar3.a.equals(obj2);
        if (zEquals && !bVar3.b() && !bVarQ.b() && z14) {
            z13 = true;
        }
        z6.d0.b bVar4 = bVarQ;
        boolean zH0 = h0(zL0, bVar3, j4, bVar4, d0Var2.h(obj2, bVar2), j);
        if (z13 || zH0) {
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
                x5.b.a aVarA = d0Var2.h(obj2, bVar2).g.a(bVar3.b);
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

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void V1() {
        this.o.i();
        for (j2 j2Var : this.a) {
            j2Var.Y();
        }
    }

    private void W(z6.c0 c0Var) {
        if (this.s.F(c0Var)) {
            this.s.K(this.Z);
            m0();
        } else if (this.s.G(c0Var)) {
            n0();
        }
    }

    private static Pair<Object, Long> W0(x5.d0 d0Var, h hVar, boolean z, int i, boolean z2, x5.d0.c cVar, x5.d0.b bVar) {
        int iX0;
        x5.d0 d0Var2 = hVar.a;
        if (d0Var.q()) {
            return null;
        }
        if (d0Var2.q()) {
            d0Var2 = d0Var;
        }
        try {
            Pair<Object, Long> pairJ = d0Var2.j(cVar, bVar, hVar.b, hVar.c);
            x5.d0 d0Var3 = d0Var2;
            if (d0Var.equals(d0Var3)) {
                return pairJ;
            }
            if (d0Var.b(pairJ.first) != -1) {
                return (d0Var3.h(pairJ.first, bVar).f && d0Var3.n(bVar.c, cVar).n == d0Var3.b(pairJ.first)) ? d0Var.j(cVar, bVar, d0Var.h(pairJ.first, bVar).c, hVar.c) : pairJ;
            }
            if (z && (iX0 = X0(cVar, bVar, i, z2, pairJ.first, d0Var3, d0Var)) != -1) {
                return d0Var.j(cVar, bVar, iX0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private void W1() {
        l1 l1VarN = this.s.n();
        boolean z = this.R || (l1VarN != null && l1VarN.a.b());
        e2 e2Var = this.K;
        if (z != e2Var.g) {
            this.K = e2Var.b(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.media3.exoplayer.m, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void X(IOException iOException, int i) {
        m mVarE = m.e(iOException, i);
        l1 l1VarU = this.s.u();
        ?? C = mVarE;
        if (l1VarU != null) {
            C = mVarE.c(l1VarU.h.a);
        }
        z5.v.d("ExoPlayerImplInternal", "Playback error", (Throwable) C);
        U1(false, false);
        this.K = this.K.f(C);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    static int X0(x5.d0.c cVar, x5.d0.b bVar, int i, boolean z, Object obj, x5.d0 d0Var, x5.d0 d0Var2) {
        x5.d0.b bVar2;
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
            x5.d0.c cVar2 = cVar;
            bVar2 = bVar;
            int i5 = i;
            boolean z2 = z;
            x5.d0 d0Var3 = d0Var;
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

    private void X1(z6.d0.b bVar, z6.l1 l1Var, androidx.media3.exoplayer.trackselection.y yVar) {
        l1 l1Var2 = (l1) com.google.common.base.p.s(this.s.n());
        this.f.g(new j1.a(this.w, this.K.a, bVar, l1Var2 == this.s.u() ? l1Var2.C(this.Z) : l1Var2.C(this.Z) - l1Var2.h.b, T(l1Var2.j()), this.o.c().a, this.K.l, this.P, R1(this.K.a, l1Var2.h.a) ? this.u.c() : -9223372036854775807L, this.Q), l1Var, yVar.c);
    }

    private void Y(boolean z) {
        l1 l1VarN = this.s.n();
        z6.d0.b bVar = l1VarN == null ? this.K.b : l1VarN.h.a;
        boolean zEquals = this.K.k.equals(bVar);
        if (!zEquals) {
            this.K = this.K.c(bVar);
        }
        e2 e2Var = this.K;
        e2Var.q = l1VarN == null ? e2Var.s : l1VarN.j();
        this.K.r = S();
        if ((!zEquals || z) && l1VarN != null && l1VarN.f) {
            X1(l1VarN.h.a, l1VarN.o(), l1VarN.p());
        }
    }

    private void Y0(long j) {
        this.h.m(2, j + (g0() ? L() : R()));
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void Y1(int i, int i2, List<x5.r> list) throws Throwable {
        this.L.b(1);
        a0(this.t.E(i, i2, list), false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void Z(l1 l1Var) throws x5.x {
        i1 i1Var;
        if (!l1Var.f) {
            float f2 = this.o.c().a;
            e2 e2Var = this.K;
            l1Var.q(f2, e2Var.a, e2Var.l);
        }
        X1(l1Var.h.a, l1Var.o(), l1Var.p());
        if (l1Var == this.s.u()) {
            R0(l1Var.h.b, true);
            F();
            l1Var.i = true;
            e2 e2Var2 = this.K;
            z6.d0.b bVar = e2Var2.b;
            long j = l1Var.h.b;
            i1Var = this;
            i1Var.K = i1Var.e0(bVar, j, e2Var2.c, j, false, 5);
        } else {
            i1Var = this;
        }
        i1Var.m0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void Z1() throws x5.x {
        if (this.K.a.q() || !this.t.t()) {
            return;
        }
        boolean zU0 = u0();
        y0();
        z0();
        A0();
        w0();
        x0(zU0);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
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
    private void a0(x5.d0 d0Var, boolean z) throws Throwable {
        z6.d0.b bVar;
        boolean z2;
        boolean z3;
        ?? r21;
        int i;
        ?? r12;
        long j;
        z6.d0.b bVar2;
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
        x5.d0 d0Var2 = d0Var;
        g gVarV0 = V0(d0Var2, this.K, this.Y, this.s, this.S, this.T, this.k, this.l);
        z6.d0.b bVar3 = gVarV0.a;
        ?? r13 = gVarV0.c;
        boolean z5 = gVarV0.d;
        long jC1 = gVarV0.b;
        boolean z10 = (this.K.b.equals(bVar3) && jC1 == this.K.s) ? false : true;
        int i4 = 4;
        try {
            if (gVarV0.e) {
                if (this.K.e != 1) {
                    G1(4);
                }
                P0(false, false, false, true);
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
                    x5.d0 d0Var3 = e2Var.a;
                    z6.d0.b bVar4 = e2Var.b;
                    if (gVarV0.f) {
                        j = jC1;
                    } else {
                        j = -9223372036854775807L;
                    }
                    bVar2 = bVar;
                    f2(d0Var2, bVar2, d0Var3, bVar4, j, false);
                    if (z10 || r21 != this.K.c) {
                        e2 e2Var2 = this.K;
                        obj = e2Var2.b.a;
                        x5.d0 d0Var4 = e2Var2.a;
                        if (z10 || !z || d0Var4.q() || d0Var4.h(obj, this.l).f) {
                            r10 = r12;
                        } else {
                            r10 = z2;
                        }
                        if (r10 != 0) {
                            j2 = jC1;
                        } else {
                            j2 = this.K.d;
                        }
                        if (d0Var2.b(obj) == i) {
                            i2 = i4;
                        } else {
                            i2 = 3;
                        }
                        this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                    }
                    Q0();
                    U0(d0Var2, this.K.a);
                    this.K = this.K.j(d0Var2);
                    if (!d0Var2.q()) {
                        this.Y = null;
                    }
                    Y(r12);
                    this.h.l(2);
                    throw th;
                }
            }
            try {
                if (z10) {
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
                        jC1 = c1(bVar3, jC1, z5);
                        r24 = r25;
                    }
                } else {
                    try {
                        long jN = 0;
                        long jN2 = this.s.y() == null ? 0L : N(this.s.y());
                        if (w() && this.s.x() != null) {
                            jN = N(this.s.x());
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
                                    int iW = this.s.W(d0Var, this.Z, jN2, jN);
                                    d0Var2 = d0Var;
                                    if ((iW & 1) != 0) {
                                        a1(false);
                                        r24 = r23;
                                    } else if ((iW & 2) != 0) {
                                        r24 = r23;
                                        A();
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
                                    x5.d0 d0Var5 = e2Var3.a;
                                    z6.d0.b bVar5 = e2Var3.b;
                                    if (gVarV0.f) {
                                        j = jC1;
                                    } else {
                                        j = -9223372036854775807L;
                                    }
                                    bVar2 = bVar;
                                    f2(d0Var2, bVar2, d0Var5, bVar5, j, false);
                                    if (z10) {
                                        e2 e2Var4 = this.K;
                                        obj = e2Var4.b.a;
                                        x5.d0 d0Var6 = e2Var4.a;
                                        if (z10) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        if (r10 != 0) {
                                            j2 = jC1;
                                        } else {
                                            j2 = this.K.d;
                                        }
                                        if (d0Var2.b(obj) == i) {
                                            i2 = i4;
                                        } else {
                                            i2 = 3;
                                        }
                                        this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                                    } else {
                                        e2 e2Var5 = this.K;
                                        obj = e2Var5.b.a;
                                        x5.d0 d0Var7 = e2Var5.a;
                                        if (z10) {
                                            r10 = r12;
                                        } else {
                                            r10 = r12;
                                        }
                                        if (r10 != 0) {
                                            j2 = jC1;
                                        } else {
                                            j2 = this.K.d;
                                        }
                                        if (d0Var2.b(obj) == i) {
                                            i2 = i4;
                                        } else {
                                            i2 = 3;
                                        }
                                        this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                                    }
                                    Q0();
                                    U0(d0Var2, this.K.a);
                                    this.K = this.K.j(d0Var2);
                                    if (!d0Var2.q()) {
                                        this.Y = null;
                                    }
                                    Y(r12);
                                    this.h.l(2);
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
                                x5.d0 d0Var8 = e2Var6.a;
                                z6.d0.b bVar6 = e2Var6.b;
                                if (gVarV0.f) {
                                    j = jC1;
                                } else {
                                    j = -9223372036854775807L;
                                }
                                bVar2 = bVar;
                                f2(d0Var2, bVar2, d0Var8, bVar6, j, false);
                                if (z10) {
                                    e2 e2Var7 = this.K;
                                    obj = e2Var7.b.a;
                                    x5.d0 d0Var9 = e2Var7.a;
                                    if (z10) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    if (r10 != 0) {
                                        j2 = jC1;
                                    } else {
                                        j2 = this.K.d;
                                    }
                                    if (d0Var2.b(obj) == i) {
                                        i2 = i4;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                                } else {
                                    e2 e2Var8 = this.K;
                                    obj = e2Var8.b.a;
                                    x5.d0 d0Var10 = e2Var8.a;
                                    if (z10) {
                                        r10 = r12;
                                    } else {
                                        r10 = r12;
                                    }
                                    if (r10 != 0) {
                                        j2 = jC1;
                                    } else {
                                        j2 = this.K.d;
                                    }
                                    if (d0Var2.b(obj) == i) {
                                        i2 = i4;
                                    } else {
                                        i2 = 3;
                                    }
                                    this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                                }
                                Q0();
                                U0(d0Var2, this.K.a);
                                this.K = this.K.j(d0Var2);
                                if (!d0Var2.q()) {
                                    this.Y = null;
                                }
                                Y(r12);
                                this.h.l(2);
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
                            x5.d0 d0Var11 = e2Var9.a;
                            z6.d0.b bVar7 = e2Var9.b;
                            if (gVarV0.f) {
                                j = jC1;
                            } else {
                                j = -9223372036854775807L;
                            }
                            bVar2 = bVar;
                            f2(d0Var2, bVar2, d0Var11, bVar7, j, false);
                            if (z10) {
                                e2 e2Var10 = this.K;
                                obj = e2Var10.b.a;
                                x5.d0 d0Var12 = e2Var10.a;
                                if (z10) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                if (r10 != 0) {
                                    j2 = jC1;
                                } else {
                                    j2 = this.K.d;
                                }
                                if (d0Var2.b(obj) == i) {
                                    i2 = i4;
                                } else {
                                    i2 = 3;
                                }
                                this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                            } else {
                                e2 e2Var11 = this.K;
                                obj = e2Var11.b.a;
                                x5.d0 d0Var13 = e2Var11.a;
                                if (z10) {
                                    r10 = r12;
                                } else {
                                    r10 = r12;
                                }
                                if (r10 != 0) {
                                    j2 = jC1;
                                } else {
                                    j2 = this.K.d;
                                }
                                if (d0Var2.b(obj) == i) {
                                    i2 = i4;
                                } else {
                                    i2 = 3;
                                }
                                this.K = e0(bVar2, jC1, r21, j2, r10, i2);
                            }
                            Q0();
                            U0(d0Var2, this.K.a);
                            this.K = this.K.j(d0Var2);
                            if (!d0Var2.q()) {
                                this.Y = null;
                            }
                            Y(r12);
                            this.h.l(2);
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                r24 = r23;
                r24 = r25;
                e2 e2Var12 = this.K;
                f2(d0Var2, bVar3, e2Var12.a, e2Var12.b, gVarV0.f ? jC1 : -9223372036854775807L, false);
                x5.d0 d0Var14 = d0Var2;
                if (z10 || r24 != this.K.c) {
                    e2 e2Var13 = this.K;
                    Object obj2 = e2Var13.b.a;
                    x5.d0 d0Var15 = e2Var13.a;
                    boolean z11 = (!z10 || !z || d0Var15.q() || d0Var15.h(obj2, this.l).f) ? z4 : z2;
                    this.K = e0(bVar3, jC1, r24, z11 ? jC1 : this.K.d, z11, d0Var14.b(obj2) == i ? i4 : 3);
                }
                Q0();
                U0(d0Var14, this.K.a);
                this.K = this.K.j(d0Var14);
                if (!d0Var14.q()) {
                    this.Y = null;
                }
                Y(z4);
                this.h.l(i3);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void a1(boolean z) throws x5.x {
        z6.d0.b bVar = this.s.u().h.a;
        long jD1 = d1(bVar, this.K.s, true, false);
        if (jD1 != this.K.s) {
            e2 e2Var = this.K;
            this.K = e0(bVar, jD1, e2Var.c, e2Var.d, z, 5);
        }
    }

    private static int a2(int i, int i2) {
        if (i == -1) {
            return 2;
        }
        if (i2 == 2) {
            return 1;
        }
        return i2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void b0(z6.c0 c0Var) throws x5.x {
        if (this.s.F(c0Var)) {
            Z((l1) com.google.common.base.p.s(this.s.n()));
            return;
        }
        l1 l1VarV = this.s.v(c0Var);
        if (l1VarV != null) {
            com.google.common.base.p.y(!l1VarV.f);
            float f2 = this.o.c().a;
            e2 e2Var = this.K;
            l1VarV.q(f2, e2Var.a, e2Var.l);
            if (this.s.G(c0Var)) {
                n0();
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void b1(h hVar) throws Throwable {
        long jLongValue;
        z6.d0.b bVarQ;
        long j;
        boolean z;
        long jMax;
        long j2;
        long jC;
        z6.d0.b bVar;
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
        Pair<Object, Long> pairW0 = W0(i1Var.K.a, hVar, true, i1Var.S, i1Var.T, i1Var.k, i1Var.l);
        if (pairW0 == null) {
            Pair<z6.d0.b, Long> pairO = i1Var.O(i1Var.K.a);
            bVarQ = (z6.d0.b) pairO.first;
            jLongValue = ((Long) pairO.second).longValue();
            z = !i1Var.K.a.q();
            jMax = -9223372036854775807L;
            j = 0;
        } else {
            Object obj = pairW0.first;
            jLongValue = ((Long) pairW0.second).longValue();
            long j5 = hVar.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            bVarQ = i1Var.s.Q(i1Var.K.a, obj, jLongValue);
            if (bVarQ.b()) {
                i1Var.K.a.h(bVarQ.a, i1Var.l);
                jLongValue = i1Var.l.l(bVarQ.b) == bVarQ.c ? i1Var.l.g() : 0L;
                x5.b.a aVarA = i1Var.l.g.a(bVarQ.b);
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
                    if (pairW0 == null) {
                        if (i1Var.K.e != 1) {
                            i1Var.G1(4);
                        }
                        i1Var.P0(false, true, false, true);
                    } else {
                        if (bVarQ.equals(i1Var.K.b)) {
                            l1 l1VarU = i1Var.s.u();
                            jC = (l1VarU == null || !l1VarU.f || jLongValue == j) ? jLongValue : l1VarU.a.c(jLongValue, i1Var.Q(i1Var.k.m));
                            if (z5.t0.F1(jC) == z5.t0.F1(i1Var.K.s) && ((i = (e2Var = i1Var.K).e) == 2 || i == 3)) {
                                j3 = e2Var.s;
                                bVar = bVarQ;
                                i2 = 2;
                                z = z;
                                j4 = j3;
                            }
                        } else {
                            jC = jLongValue;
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
                            long jC1 = i1Var.c1(bVarQ, jC, i1Var.K.e == 4);
                            z = (jLongValue != jC1) | z;
                            try {
                                e2 e2Var2 = i1Var.K;
                                z6.d0.b bVar2 = bVarQ;
                                try {
                                    x5.d0 d0Var = e2Var2.a;
                                    long j10 = jMax;
                                    try {
                                        i1Var.f2(d0Var, bVar2, d0Var, e2Var2.b, j10, true);
                                        bVar = bVar2;
                                        jMax = j10;
                                        j3 = jC1;
                                        i2 = 2;
                                        j4 = j3;
                                        i1Var = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bVarQ = bVar2;
                                        jMax = j10;
                                        j2 = jC1;
                                        i1Var.K = i1Var.e0(bVarQ, j2, jMax, j2, z, 2);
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
                            i1Var.K = i1Var.e0(bVarQ, j2, jMax, j2, z, 2);
                            throw th;
                        }
                    }
                    i1Var.K = i1Var.e0(bVar, j3, jMax, j4, z, i2);
                }
                i1Var.Y = hVar;
                z = z;
                bVar = bVarQ;
                j3 = jLongValue;
                i2 = 2;
                j4 = j3;
                i1Var = this;
                i1Var.K = i1Var.e0(bVar, j3, jMax, j4, z, i2);
            } catch (Throwable th6) {
                th = th6;
                bVarQ = bVarQ;
                j2 = jLongValue;
                i1Var.K = i1Var.e0(bVarQ, j2, jMax, j2, z, 2);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            bVarQ = bVarQ;
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void b2() {
        e2 e2Var = this.K;
        c2(e2Var.l, e2Var.n, e2Var.m);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void c0(x5.y yVar, float f2, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                this.L.b(1);
            }
            this.K = this.K.g(yVar);
        }
        j2(yVar.a);
        for (j2 j2Var : this.a) {
            j2Var.Q(f2, yVar.a);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private long c1(z6.d0.b bVar, long j, boolean z) {
        return d1(bVar, j, this.s.u() != this.s.y(), z);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void c2(boolean z, int i, int i2) {
        d2(z, this.B.n(z, this.K.e), i, i2);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void d0(x5.y yVar, boolean z) {
        c0(yVar, yVar.a, true, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private long d1(z6.d0.b bVar, long j, boolean z, boolean z2) throws x5.x {
        V1();
        boolean z3 = true;
        h2(false, true);
        if (z2 || this.K.e == 3) {
            G1(2);
        }
        l1 l1VarU = this.s.u();
        l1 l1VarK = l1VarU;
        while (l1VarK != null && !bVar.equals(l1VarK.h.a)) {
            l1VarK = l1VarK.k();
        }
        if (z || l1VarU != l1VarK || (l1VarK != null && l1VarK.D(j) < 0)) {
            C();
            if (l1VarK != null) {
                while (this.s.u() != l1VarK) {
                    this.s.b();
                }
                this.s.N(l1VarK);
                l1VarK.B(1000000000000L);
                F();
                l1VarK.i = true;
            }
        }
        A();
        if (l1VarK != null) {
            this.s.N(l1VarK);
            if (!l1VarK.f) {
                l1VarK.h = l1VarK.h.b(j);
            } else if (l1VarK.g) {
                if (this.G && this.E.i && P1(l1VarK, j)) {
                    z3 = false;
                } else {
                    j = l1VarK.a.l(j);
                    l1VarK.a.x(j - this.m, this.n);
                }
            }
            R0(j, z3);
            m0();
        } else {
            this.s.g();
            R0(j, true);
        }
        Y(false);
        this.h.l(2);
        return j;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void d2(boolean z, int i, int i2, int i3) {
        boolean z2 = z && i != -1;
        int iA2 = a2(i, i3);
        int iG2 = g2(i, i2, this.G);
        e2 e2Var = this.K;
        if (e2Var.l == z2 && e2Var.n == iG2 && e2Var.m == iA2) {
            return;
        }
        this.K = e2Var.e(z2, iA2, iG2);
        h2(false, false);
        E0(z2);
        if (!O1()) {
            V1();
            e2();
            e2 e2Var2 = this.K;
            if (e2Var2.p) {
                this.K = e2Var2.i(false);
            }
            this.s.K(this.Z);
            return;
        }
        int i4 = this.K.e;
        if (i4 == 3) {
            this.o.g();
            S1();
            this.h.l(2);
        } else if (i4 == 2) {
            this.h.l(2);
        }
    }

    private e2 e0(z6.d0.b bVar, long j, long j2, long j3, boolean z, int i) {
        List list;
        z6.l1 l1Var;
        androidx.media3.exoplayer.trackselection.y yVar;
        this.c0 = (!this.c0 && j == this.K.s && bVar.equals(this.K.b)) ? false : true;
        Q0();
        e2 e2Var = this.K;
        z6.l1 l1Var2 = e2Var.h;
        androidx.media3.exoplayer.trackselection.y yVar2 = e2Var.i;
        List listW = e2Var.j;
        if (this.t.t()) {
            l1 l1VarU = this.s.u();
            z6.l1 l1VarO = l1VarU == null ? z6.l1.d : l1VarU.o();
            androidx.media3.exoplayer.trackselection.y yVarP = l1VarU == null ? this.e : l1VarU.p();
            List listI = I(yVarP.c);
            if (l1VarU != null) {
                m1 m1Var = l1VarU.h;
                if (m1Var.c != j2) {
                    l1VarU.h = m1Var.a(j2);
                }
            }
            v0();
            l1Var = l1VarO;
            yVar = yVarP;
            list = listI;
        } else {
            if (!bVar.equals(this.K.b)) {
                l1Var2 = z6.l1.d;
                yVar2 = this.e;
                listW = com.google.common.collect.j0.w();
            }
            list = listW;
            l1Var = l1Var2;
            yVar = yVar2;
        }
        if (z) {
            this.L.d(i);
        }
        return this.K.d(bVar, j, j2, j3, S(), l1Var, yVar, list);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void e1(f2 f2Var) {
        if (f2Var.e() == -9223372036854775807L) {
            f1(f2Var);
            return;
        }
        if (this.K.a.q()) {
            this.p.add(new d(f2Var));
            return;
        }
        d dVar = new d(f2Var);
        x5.d0 d0Var = this.K.a;
        if (!T0(dVar, d0Var, d0Var, this.S, this.T, this.k, this.l)) {
            f2Var.j(false);
        } else {
            this.p.add(dVar);
            Collections.sort(this.p);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void e2() {
        l1 l1VarU = this.s.u();
        if (l1VarU == null) {
            return;
        }
        long jM = l1VarU.f ? l1VarU.a.m() : -9223372036854775807L;
        if (jM != -9223372036854775807L) {
            if (!l1VarU.s()) {
                this.s.N(l1VarU);
                Y(false);
                m0();
            }
            R0(jM, true);
            if (jM != this.K.s) {
                e2 e2Var = this.K;
                long j = jM;
                this.K = e0(e2Var.b, j, e2Var.c, j, true, 5);
            }
        } else {
            long j2 = this.o.j(l1VarU != this.s.y());
            this.Z = j2;
            long jC = l1VarU.C(j2);
            t0(this.K.s, jC);
            if (this.o.k()) {
                boolean z = !this.L.d;
                e2 e2Var2 = this.K;
                this.K = e0(e2Var2.b, jC, e2Var2.c, jC, z, 6);
            } else {
                this.K.o(jC);
            }
        }
        this.K.q = this.s.n().j();
        this.K.r = S();
        e2 e2Var3 = this.K;
        if (e2Var3.l && e2Var3.e == 3 && R1(e2Var3.a, e2Var3.b) && this.K.o.a == 1.0f) {
            float fB = this.u.b(J(), this.K.r);
            if (this.o.c().a != fB) {
                l1(this.K.o.b(fB));
                c0(this.K.o, this.o.c().a, false, false);
            }
        }
    }

    private boolean f0() {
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

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void f1(f2 f2Var) {
        if (f2Var.b() != this.j) {
            this.h.d(15, f2Var).a();
            return;
        }
        z(f2Var);
        int i = this.K.e;
        if (i == 3 || i == 2) {
            this.h.l(2);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void f2(x5.d0 d0Var, z6.d0.b bVar, x5.d0 d0Var2, z6.d0.b bVar2, long j, boolean z) {
        if (!R1(d0Var, bVar)) {
            x5.y yVar = bVar.b() ? x5.y.d : this.K.o;
            if (this.o.c().equals(yVar)) {
                return;
            }
            l1(yVar);
            c0(this.K.o, yVar.a, false, false);
            return;
        }
        d0Var.n(d0Var.h(bVar.a, this.l).c, this.k);
        this.u.a((x5.r.g) z5.t0.i(this.k.j));
        if (j != -9223372036854775807L) {
            this.u.e(M(d0Var, bVar.a, j));
            return;
        }
        if (!Objects.equals(!d0Var2.q() ? d0Var2.n(d0Var2.h(bVar2.a, this.l).c, this.k).a : null, this.k.a) || z) {
            this.u.e(-9223372036854775807L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g0() {
        if (this.x) {
            return true;
        }
        return this.G && this.E.g;
    }

    private void g1(final f2 f2Var) {
        Looper looperB = f2Var.b();
        if (looperB.getThread().isAlive()) {
            this.q.c(looperB, (Handler.Callback) null).j(new Runnable() { // from class: androidx.media3.exoplayer.h1
                @Override // java.lang.Runnable
                public final void run() {
                    i1.l(this.a, f2Var);
                }
            });
        } else {
            z5.v.h("TAG", "Trying to send message on a dead thread.");
            f2Var.j(false);
        }
    }

    private static int g2(int i, int i2, boolean z) {
        if (i == 0) {
            return 1;
        }
        if (i2 == 1) {
            return z ? 4 : 0;
        }
        return i2;
    }

    private static boolean h0(boolean z, z6.d0.b bVar, long j, z6.d0.b bVar2, x5.d0.b bVar3, long j2) {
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

    private void h1(long j) {
        for (j2 j2Var : this.a) {
            j2Var.N(j);
        }
    }

    private void h2(boolean z, boolean z2) {
        this.P = z;
        this.Q = (!z || z2) ? -9223372036854775807L : this.q.elapsedRealtime();
    }

    private boolean i0(l1 l1Var) {
        return (l1Var == null || l1Var.r() || l1Var.l() == Long.MIN_VALUE) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean i2() throws x5.x {
        i1 i1Var;
        l1 l1VarY = this.s.y();
        androidx.media3.exoplayer.trackselection.y yVarP = l1VarY.p();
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
            if ((iJ & 2) != 0 && this.W) {
                o1(false);
            }
            this.X -= iH - this.a[i2].h();
            z &= (iJ & 1) != 0;
            i2++;
        }
        if (z) {
            while (i < this.a.length) {
                if (!yVarP.c(i) || this.a[i].x(l1VarY)) {
                    i1Var = this;
                } else {
                    i1Var = this;
                    i1Var.E(l1VarY, i, false, l1VarY.n());
                }
                i++;
                this = i1Var;
            }
        }
        return z;
    }

    private boolean j0(int i, z6.d0.b bVar) {
        if (this.s.x() == null || !this.s.x().h.a.equals(bVar)) {
            return false;
        }
        return this.a[i].v(this.s.x());
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void j1(x5.c cVar, boolean z) {
        this.d.l(cVar);
        androidx.media3.common.audio.g gVar = this.B;
        if (!z) {
            cVar = null;
        }
        gVar.k(cVar);
        b2();
    }

    private void j2(float f2) {
        for (l1 l1VarU = this.s.u(); l1VarU != null; l1VarU = l1VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.r rVar : l1VarU.p().c) {
                if (rVar != null) {
                    rVar.onPlaybackSpeed(f2);
                }
            }
        }
    }

    private boolean k0() {
        l1 l1VarU = this.s.u();
        long j = l1VarU.h.e;
        if (l1VarU.f) {
            return j == -9223372036854775807L || this.K.s < j || !O1();
        }
        return false;
    }

    private void k1(boolean z, z5.l lVar) {
        if (this.U != z) {
            this.U = z;
            if (!z) {
                for (j2 j2Var : this.a) {
                    j2Var.L();
                }
            }
        }
        if (lVar != null) {
            lVar.g();
        }
    }

    public static /* synthetic */ void l(i1 i1Var, f2 f2Var) {
        i1Var.getClass();
        try {
            i1Var.z(f2Var);
        } catch (m e2) {
            z5.v.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException((Throwable) e2);
        }
    }

    private static boolean l0(e2 e2Var, x5.d0.b bVar) {
        z6.d0.b bVar2 = e2Var.b;
        x5.d0 d0Var = e2Var.a;
        return d0Var.q() || d0Var.h(bVar2.a, bVar).f;
    }

    private void l1(x5.y yVar) {
        this.h.n(16);
        this.o.b(yVar);
    }

    public static /* synthetic */ void m(i1 i1Var, c7.t tVar, long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        i1Var.getClass();
        tVar.onVideoFrameAboutToBeRendered(j, j2, aVar, mediaFormat);
        i1Var.onVideoFrameAboutToBeRendered(j, j2, aVar, mediaFormat);
    }

    private void m0() {
        boolean zN1 = N1();
        this.R = zN1;
        if (zN1) {
            l1 l1Var = (l1) com.google.common.base.p.s(this.s.n());
            l1Var.e(new k1.b().f(l1Var.C(this.Z)).g(this.o.c().a).e(this.Q).d());
        }
        W1();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void m1(b bVar) throws Throwable {
        this.L.b(1);
        if (bVar.c != -1) {
            this.Y = new h(new g2(bVar.a, bVar.b), bVar.c, bVar.d);
        }
        a0(this.t.C(bVar.a, bVar.b), false);
    }

    private void n0() {
        this.s.I();
        l1 l1VarW = this.s.w();
        if (l1VarW != null) {
            if ((!l1VarW.e || l1VarW.f) && !l1VarW.a.b()) {
                if (this.f.k(this.w, this.K.a, l1VarW.h.a, l1VarW.f ? l1VarW.a.e() : 0L)) {
                    if (l1VarW.e) {
                        l1VarW.e(new k1.b().f(l1VarW.C(this.Z)).g(this.o.c().a).e(this.Q).d());
                    } else {
                        l1VarW.v(this, l1VarW.h.b);
                    }
                }
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void o0() {
        for (j2 j2Var : this.a) {
            j2Var.D();
        }
    }

    private void o1(boolean z) {
        if (z == this.W) {
            return;
        }
        this.W = z;
        if (z || !this.K.p) {
            return;
        }
        this.h.l(2);
    }

    private void p0() {
        this.L.c(this.K);
        if (this.L.a) {
            this.r.a(this.L);
            this.L = new e(this.K);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void p1(boolean z) throws x5.x {
        this.N = z;
        Q0();
        if (!this.O || this.s.y() == this.s.u()) {
            return;
        }
        a1(true);
        Y(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void q0() throws x5.x {
        i1 i1Var;
        l1 l1VarX = this.s.x();
        if (l1VarX == null) {
            return;
        }
        androidx.media3.exoplayer.trackselection.y yVarP = l1VarX.p();
        int i = 0;
        while (i < this.a.length) {
            if (yVarP.c(i) && this.a[i].s() && !this.a[i].u()) {
                this.a[i].X();
                i1Var = this;
                i1Var.E(l1VarX, i, false, l1VarX.n());
            } else {
                i1Var = this;
            }
            i++;
            this = i1Var;
        }
        i1 i1Var2 = this;
        if (i1Var2.w()) {
            i1Var2.i0 = l1VarX.a.m();
            if (l1VarX.s()) {
                return;
            }
            i1Var2.s.N(l1VarX);
            i1Var2.Y(false);
            i1Var2.m0();
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void r0(int i) throws IOException {
        j2 j2Var = this.a[i];
        try {
            j2Var.G((l1) com.google.common.base.p.s(this.s.u()));
        } catch (IOException | RuntimeException e2) {
            int iM = j2Var.m();
            if (iM != 3 && iM != 5) {
                throw e2;
            }
            androidx.media3.exoplayer.trackselection.y yVarP = this.s.u().p();
            z5.v.d("ExoPlayerImplInternal", "Disabling track due to error: " + androidx.media3.common.a.h(yVarP.c[i].getSelectedFormat()), e2);
            androidx.media3.exoplayer.trackselection.y yVar = new androidx.media3.exoplayer.trackselection.y((f6.i0[]) yVarP.b.clone(), (androidx.media3.exoplayer.trackselection.r[]) yVarP.c.clone(), yVarP.d, yVarP.e);
            yVar.b[i] = null;
            yVar.c[i] = null;
            B(i);
            this.s.u().a(yVar, this.K.s, false);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void r1(boolean z, int i, boolean z2, int i2) {
        this.L.b(z2 ? 1 : 0);
        c2(z, i, i2);
    }

    private void s0(final int i, final boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.z.j(new Runnable() { // from class: androidx.media3.exoplayer.e1
                @Override // java.lang.Runnable
                public final void run() {
                    i1 i1Var = this.a;
                    int i2 = i;
                    i1Var.y.y(i2, i1Var.a[i2].m(), z);
                }
            });
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void t(b bVar, int i) throws Throwable {
        this.L.b(1);
        d2 d2Var = this.t;
        if (i == -1) {
            i = d2Var.r();
        }
        a0(d2Var.f(i, bVar.a, bVar.b), false);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t0(long j, long j2) {
        if (this.p.isEmpty() || this.K.b.b()) {
            return;
        }
        if (this.c0) {
            j--;
            this.c0 = false;
        }
        e2 e2Var = this.K;
        int iB = e2Var.a.b(e2Var.b.a);
        int iMin = Math.min(this.b0, this.p.size());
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
                    f1(dVar2.a);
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
            this.b0 = iMin;
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void t1(x5.y yVar) {
        l1(yVar);
        d0(this.o.c(), true);
    }

    private void u() {
        androidx.media3.exoplayer.trackselection.y yVarP = this.s.u().p();
        for (int i = 0; i < this.a.length; i++) {
            if (yVarP.c(i)) {
                this.a[i].f();
            }
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean u0() {
        m1 m1VarT;
        this.s.K(this.Z);
        boolean z = false;
        if (this.s.T() && (m1VarT = this.s.t(this.Z, this.K)) != null) {
            l1 l1VarH = this.s.h(m1VarT);
            if (!l1VarH.e) {
                l1VarH.v(this, m1VarT.b);
            } else if (l1VarH.f) {
                this.h.d(8, l1VarH.a).a();
            }
            if (this.s.u() == l1VarH) {
                R0(m1VarT.b, true);
            }
            Y(false);
            z = true;
        }
        if (!this.R) {
            m0();
            return z;
        }
        this.R = i0(this.s.n());
        W1();
        return z;
    }

    private void u1(ExoPlayer.c cVar) {
        this.g0 = cVar;
        this.s.V(this.K.a, cVar);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void v() {
        for (j2 j2Var : this.a) {
            j2Var.R(this.G ? this.E : null);
        }
    }

    private void v0() {
        l1 l1VarU;
        boolean z;
        if (this.s.u() == this.s.y() && (l1VarU = this.s.u()) != null) {
            androidx.media3.exoplayer.trackselection.y yVarP = l1VarU.p();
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
            o1(z2);
        }
    }

    private boolean w() {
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

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    private void w0() {
        boolean z;
        boolean z2 = false;
        while (this.M1()) {
            if (z2) {
                this.p0();
            }
            this.j0 = false;
            l1 l1Var = (l1) com.google.common.base.p.s(this.s.b());
            if (this.K.b.a.equals(l1Var.h.a.a)) {
                z6.d0.b bVar = this.K.b;
                if (bVar.b == -1) {
                    z6.d0.b bVar2 = l1Var.h.a;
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
            z6.d0.b bVar3 = m1Var.a;
            long j = m1Var.b;
            i1 i1Var = this;
            i1Var.K = i1Var.e0(bVar3, j, m1Var.c, j, !z, 0);
            i1Var.Q0();
            i1Var.e2();
            if (i1Var.w() && l1Var == i1Var.s.x()) {
                i1Var.o0();
            }
            if (i1Var.K.e == 3) {
                i1Var.S1();
            }
            i1Var.u();
            z2 = true;
            this = i1Var;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void w1(int i) throws x5.x {
        this.S = i;
        int iX = this.s.X(this.K.a, i);
        if ((iX & 1) != 0) {
            a1(true);
        } else if ((iX & 2) != 0) {
            A();
        }
        Y(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void x() throws x5.x {
        O0();
    }

    private void x0(boolean z) {
        if (this.g0.a == -9223372036854775807L) {
            return;
        }
        if (z || !this.K.a.equals(this.h0)) {
            x5.d0 d0Var = this.K.a;
            this.h0 = d0Var;
            this.s.B(d0Var);
        }
        n0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l1 y(m1 m1Var, long j) {
        return new l1(this.b, j, this.d, this.f.d(this.w), this.t, m1Var, this.e, this.g0.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void y0() throws x5.x {
        l1 l1VarX;
        if (this.O || !this.A || this.j0 || w() || (l1VarX = this.s.x()) == null || l1VarX != this.s.y() || l1VarX.k() == null || !l1VarX.k().f || K(l1VarX.k()) > 10000000) {
            return;
        }
        this.s.c();
        q0();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void y1(boolean z) throws Throwable {
        if (!z) {
            if (this.I != null && this.H && !this.h.c(37)) {
                this.J++;
            }
            final int i = this.J;
            if (i > 0) {
                this.z.j(new Runnable() { // from class: androidx.media3.exoplayer.d1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.y.v(i);
                    }
                });
            }
            this.J = 0;
            this.H = false;
            this.h.n(37);
            h hVar = this.I;
            if (hVar != null) {
                b1(hVar);
                this.I = null;
                this.H = false;
            }
        }
        this.G = z;
        v();
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void z(f2 f2Var) {
        if (f2Var.i()) {
            return;
        }
        try {
            f2Var.f().l(f2Var.h(), f2Var.d());
        } finally {
            f2Var.j(true);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void z0() {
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
        if (f0()) {
            if (w() && this.s.x() == this.s.y()) {
                return;
            }
            if (l1VarY.k().f || this.Z >= l1VarY.k().n()) {
                if (!l1VarY.k().f || K(l1VarY.k()) <= 10000000) {
                    androidx.media3.exoplayer.trackselection.y yVarP = l1VarY.p();
                    l1 l1VarD = this.s.d();
                    androidx.media3.exoplayer.trackselection.y yVarP2 = l1VarD.p();
                    x5.d0 d0Var = this.K.a;
                    f2(d0Var, l1VarD.h.a, d0Var, l1VarY.h.a, -9223372036854775807L, false);
                    if (l1VarD.f && ((this.A && this.i0 != -9223372036854775807L) || l1VarD.a.m() != -9223372036854775807L)) {
                        this.i0 = -9223372036854775807L;
                        boolean z = this.A && !this.j0;
                        if (z) {
                            for (int i2 = 0; i2 < this.a.length; i2++) {
                                if (yVarP2.c(i2) && this.a[i2].m() != -2 && !x5.v.a(yVarP2.c[i2].getSelectedFormat().o, yVarP2.c[i2].getSelectedFormat().k) && !this.a[i2].u()) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        if (!z) {
                            h1(l1VarD.n());
                            if (l1VarD.s()) {
                                return;
                            }
                            this.s.N(l1VarD);
                            Y(false);
                            m0();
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

    public void B1(f6.l0 l0Var) {
        this.h.d(5, l0Var).a();
    }

    public void D1(boolean z) {
        this.h.f(12, z ? 1 : 0, 0).a();
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public void k(z6.c0 c0Var) {
        this.h.d(9, c0Var).a();
    }

    public void H(long j) {
        this.e0 = j;
    }

    public void H0() {
        this.h.b(29).a();
    }

    public boolean I1(Object obj, long j) {
        if (!this.M && this.j.getThread().isAlive()) {
            z5.l lVar = new z5.l(this.q);
            this.h.d(30, new Pair(obj, lVar)).a();
            if (j != -9223372036854775807L) {
                return lVar.d(j);
            }
        }
        return true;
    }

    public boolean J0() {
        if (this.M || !this.j.getThread().isAlive()) {
            return true;
        }
        this.M = true;
        z5.l lVar = new z5.l(this.q);
        this.h.d(7, lVar).a();
        return lVar.d(this.v);
    }

    public void K1(float f2) {
        this.h.d(32, Float.valueOf(f2)).a();
    }

    public Looper P() {
        return this.j;
    }

    public void T1() {
        this.h.b(6).a();
    }

    public void Z0(x5.d0 d0Var, int i, long j) {
        this.h.d(3, new h(d0Var, i, j)).a();
    }

    @Override // androidx.media3.exoplayer.trackselection.x.a
    public void b(h2 h2Var) {
        this.h.l(26);
    }

    @Override // androidx.media3.exoplayer.trackselection.x.a
    public void c() {
        this.h.l(10);
    }

    @Override // androidx.media3.exoplayer.d2.d
    public void d() {
        this.h.n(2);
        this.h.l(22);
    }

    @Override // androidx.media3.exoplayer.f2.a
    public void e(f2 f2Var) {
        if (!this.M && this.j.getThread().isAlive()) {
            this.h.d(14, f2Var).a();
        } else {
            z5.v.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            f2Var.j(false);
        }
    }

    public void f(float f2) {
        this.h.l(34);
    }

    public void g(int i) {
        this.h.f(33, i, 0).a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX INFO: Thrown type has an unknown type hierarchy: z5.k0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [androidx.media3.exoplayer.m, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.media3.exoplayer.m, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.media3.exoplayer.m, java.lang.Object, java.lang.Throwable, x5.x] */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        z6.d0.b bVar;
        l1 l1VarY;
        int i2 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    r1(z, i3 >> 4, true, i3 & 15);
                    break;
                case 2:
                    D();
                    break;
                case 3:
                    b1((h) message.obj);
                    break;
                case 4:
                    t1((x5.y) message.obj);
                    break;
                case 5:
                    C1((f6.l0) message.obj);
                    break;
                case 6:
                    U1(false, true);
                    break;
                case 7:
                    K0((z5.l) message.obj);
                    return true;
                case 8:
                    b0((z6.c0) message.obj);
                    break;
                case 9:
                    W((z6.c0) message.obj);
                    break;
                case 10:
                    N0();
                    break;
                case 11:
                    w1(message.arg1);
                    break;
                case 12:
                    E1(message.arg1 != 0);
                    break;
                case 13:
                    k1(message.arg1 != 0, (z5.l) message.obj);
                    break;
                case 14:
                    e1((f2) message.obj);
                    break;
                case 15:
                    g1((f2) message.obj);
                    break;
                case 16:
                    d0((x5.y) message.obj, false);
                    break;
                case 17:
                    m1((b) message.obj);
                    break;
                case 18:
                    t((b) message.obj, message.arg1);
                    break;
                case 19:
                    C0((c) message.obj);
                    break;
                case 20:
                    M0(message.arg1, message.arg2, (z6.d1) message.obj);
                    break;
                case 21:
                    F1((z6.d1) message.obj);
                    break;
                case 22:
                    B0();
                    break;
                case 23:
                    p1(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    x();
                    break;
                case 26:
                    O0();
                    break;
                case 27:
                    Y1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case MapBundleKey.MapLayerType.EMAP_COMPPOI /* 28 */:
                    u1((ExoPlayer.c) message.obj);
                    break;
                case MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE /* 29 */:
                    I0();
                    break;
                case MapBundleKey.MapLayerType.EMAP_STREET_POPUP /* 30 */:
                    Pair pair = (Pair) message.obj;
                    J1(pair.first, (z5.l) pair.second);
                    break;
                case 31:
                    j1((x5.c) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    L1(((Float) message.obj).floatValue());
                    break;
                case 33:
                    U(message.arg1);
                    break;
                case 34:
                    V();
                    break;
                case 35:
                    H1((c7.t) message.obj);
                    break;
                case 36:
                    y1(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.H = false;
                    h hVar = this.I;
                    if (hVar != null) {
                        b1(hVar);
                        this.I = null;
                    }
                    break;
                case 38:
                    A1((f6.k0) message.obj);
                    break;
            }
        } catch (RuntimeException e2) {
            ?? F = m.f(e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            z5.v.d("ExoPlayerImplInternal", "Playback error", (Throwable) F);
            U1(true, false);
            this.K = this.K.f(F);
        } catch (x5.w e3) {
            int i4 = ((x5.w) e3).b;
            if (i4 == 1) {
                i2 = ((x5.w) e3).a ? 3001 : 3003;
            } else if (i4 == 4) {
                i2 = ((x5.w) e3).a ? 3002 : 3004;
            }
            X(e3, i2);
        } catch (m e4) {
            int i5 = e4.j;
            ?? C = e4;
            if (i5 == 1 && (l1VarY = this.s.y()) != null && e4.o == null) {
                C = e4;
                C = e4;
                C = e4.c(l1VarY.h.a);
            }
            C = e4;
            C = e4;
            C = e4;
            if (C.j == 1 && (bVar = C.o) != null && j0(C.l, bVar)) {
                this.j0 = true;
                A();
                l1 l1VarX = this.s.x();
                l1 l1VarU = this.s.u();
                if (this.s.u() != l1VarX) {
                    while (l1VarU != null && l1VarU.k() != l1VarX) {
                        l1VarU = l1VarU.k();
                    }
                }
                this.s.N(l1VarU);
                if (this.K.e != 4) {
                    m0();
                    this.h.l(2);
                }
            } else {
                x5.x xVar = this.d0;
                ?? r0 = C;
                if (xVar != 0) {
                    xVar.addSuppressed(C);
                    r0 = this.d0;
                }
                if (r0.j == 1 && this.s.u() != this.s.y()) {
                    while (this.s.u() != this.s.y()) {
                        this.s.b();
                    }
                    l1 l1Var = (l1) com.google.common.base.p.s(this.s.u());
                    p0();
                    m1 m1Var = l1Var.h;
                    z6.d0.b bVar2 = m1Var.a;
                    long j = m1Var.b;
                    this.K = e0(bVar2, j, m1Var.c, j, true, 0);
                }
                if (r0.p && (this.d0 == null || (i = ((x5.x) r0).a) == 5004 || i == 5003)) {
                    z5.v.i("ExoPlayerImplInternal", "Recoverable renderer error", (Throwable) r0);
                    if (this.d0 == null) {
                        this.d0 = r0;
                    }
                    z5.r rVar = this.h;
                    rVar.g(rVar.d(25, (Object) r0));
                } else {
                    z5.v.d("ExoPlayerImplInternal", "Playback error", (Throwable) r0);
                    U1(true, false);
                    this.K = this.K.f(r0);
                }
            }
        } catch (l6.m.a e5) {
            X(e5, e5.a);
        } catch (z6.b e6) {
            X(e6, 1002);
        } catch (c6.h e10) {
            X(e10, ((c6.h) e10).a);
        } catch (IOException e11) {
            X(e11, 2000);
        }
        p0();
        return true;
    }

    @Override // z6.c0.a
    public void i(z6.c0 c0Var) {
        this.h.d(8, c0Var).a();
    }

    public void i1(x5.c cVar, boolean z) {
        this.h.h(31, z ? 1 : 0, 0, cVar).a();
    }

    public void n1(List<d2.c> list, int i, long j, z6.d1 d1Var) {
        this.h.d(17, new b(list, d1Var, i, j, null)).a();
    }

    @Override // androidx.media3.exoplayer.e.a
    public void onPlaybackParametersChanged(x5.y yVar) {
        this.h.d(16, yVar).a();
    }

    @Override // c7.t
    public void onVideoFrameAboutToBeRendered(long j, long j2, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        if (this.H) {
            this.h.b(37).a();
        }
    }

    public void q1(boolean z, int i, int i2) {
        this.h.f(1, z ? 1 : 0, i | (i2 << 4)).a();
    }

    public void s1(x5.y yVar) {
        this.h.d(4, yVar).a();
    }

    public void v1(int i) {
        this.h.f(11, i, 0).a();
    }

    public void x1(boolean z) {
        this.h.d(36, Boolean.valueOf(z)).a();
    }

    public void z1(f6.k0 k0Var) {
        this.h.d(38, k0Var).a();
    }
}
