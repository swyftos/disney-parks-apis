package androidx.media3.exoplayer;

import M0.C1466a;
import R0.InterfaceC1691a;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: MediaPeriodQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1691a f19603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final M0.i f19604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final U.a f19605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f19606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private U f19609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private U f19610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private U f19611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f19613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f19614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ExoPlayer.c f19615o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J0.E.b f19601a = new J0.E.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final J0.E.c f19602b = new J0.E.c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<U> f19616p = new ArrayList();

    public X(InterfaceC1691a interfaceC1691a, M0.i iVar, U.a aVar, ExoPlayer.c cVar) {
        this.f19603c = interfaceC1691a;
        this.f19604d = iVar;
        this.f19605e = aVar;
        this.f19615o = cVar;
    }

    private boolean A(J0.E e10, androidx.media3.exoplayer.source.r.b bVar) {
        if (y(bVar)) {
            return e10.n(e10.h(bVar.f20664a, this.f19601a).f3127c, this.f19602b).f3162o == e10.b(bVar.f20664a);
        }
        return false;
    }

    private static boolean C(J0.E.b bVar) {
        int iC = bVar.c();
        if (iC != 0 && ((iC != 1 || !bVar.q(0)) && bVar.r(bVar.o()))) {
            long jI = 0;
            if (bVar.e(0L) == -1) {
                if (bVar.f3128d == 0) {
                    return true;
                }
                int i10 = iC - (bVar.q(iC + (-1)) ? 2 : 1);
                for (int i11 = 0; i11 <= i10; i11++) {
                    jI += bVar.i(i11);
                }
                if (bVar.f3128d <= jI) {
                    return true;
                }
            }
        }
        return false;
    }

    private void D() {
        final AbstractC5173t.a aVarS = AbstractC5173t.s();
        for (U uK = this.f19609i; uK != null; uK = uK.k()) {
            aVarS.a(uK.f19579f.f19589a);
        }
        U u10 = this.f19610j;
        final androidx.media3.exoplayer.source.r.b bVar = u10 == null ? null : u10.f19579f.f19589a;
        this.f19604d.h(new Runnable() { // from class: androidx.media3.exoplayer.W
            @Override // java.lang.Runnable
            public final void run() {
                this.f19598a.f19603c.B(aVarS.k(), bVar);
            }
        });
    }

    private void F(List<U> list) {
        for (int i10 = 0; i10 < this.f19616p.size(); i10++) {
            this.f19616p.get(i10).u();
        }
        this.f19616p = list;
    }

    private U I(V v10) {
        for (int i10 = 0; i10 < this.f19616p.size(); i10++) {
            if (this.f19616p.get(i10).d(v10)) {
                return this.f19616p.remove(i10);
            }
        }
        return null;
    }

    private static androidx.media3.exoplayer.source.r.b J(J0.E e10, Object obj, long j10, long j11, J0.E.c cVar, J0.E.b bVar) {
        e10.h(obj, bVar);
        e10.n(bVar.f3127c, cVar);
        for (int iB = e10.b(obj); C(bVar) && iB <= cVar.f3162o; iB++) {
            e10.g(iB, bVar, true);
            obj = C1466a.e(bVar.f3126b);
        }
        e10.h(obj, bVar);
        int iE = bVar.e(j10);
        return iE == -1 ? new androidx.media3.exoplayer.source.r.b(obj, j11, bVar.d(j10)) : new androidx.media3.exoplayer.source.r.b(obj, iE, bVar.k(iE), j11);
    }

    private long L(J0.E e10, Object obj) {
        int iB;
        int i10 = e10.h(obj, this.f19601a).f3127c;
        Object obj2 = this.f19613m;
        if (obj2 != null && (iB = e10.b(obj2)) != -1 && e10.f(iB, this.f19601a).f3127c == i10) {
            return this.f19614n;
        }
        for (U uK = this.f19609i; uK != null; uK = uK.k()) {
            if (uK.f19575b.equals(obj)) {
                return uK.f19579f.f19589a.f20667d;
            }
        }
        for (U uK2 = this.f19609i; uK2 != null; uK2 = uK2.k()) {
            int iB2 = e10.b(uK2.f19575b);
            if (iB2 != -1 && e10.f(iB2, this.f19601a).f3127c == i10) {
                return uK2.f19579f.f19589a.f20667d;
            }
        }
        long jM = M(obj);
        if (jM != -1) {
            return jM;
        }
        long j10 = this.f19606f;
        this.f19606f = 1 + j10;
        if (this.f19609i == null) {
            this.f19613m = obj;
            this.f19614n = j10;
        }
        return j10;
    }

    private long M(Object obj) {
        for (int i10 = 0; i10 < this.f19616p.size(); i10++) {
            U u10 = this.f19616p.get(i10);
            if (u10.f19575b.equals(obj)) {
                return u10.f19579f.f19589a.f20667d;
            }
        }
        return -1L;
    }

    private boolean O(J0.E e10) {
        J0.E e11;
        U uK = this.f19609i;
        if (uK == null) {
            return true;
        }
        int iB = e10.b(uK.f19575b);
        while (true) {
            e11 = e10;
            iB = e11.d(iB, this.f19601a, this.f19602b, this.f19607g, this.f19608h);
            while (((U) C1466a.e(uK)).k() != null && !uK.f19579f.f19595g) {
                uK = uK.k();
            }
            U uK2 = uK.k();
            if (iB == -1 || uK2 == null || e11.b(uK2.f19575b) != iB) {
                break;
            }
            uK = uK2;
            e10 = e11;
        }
        boolean zH = H(uK);
        uK.f19579f = v(e11, uK.f19579f);
        return !zH;
    }

    static boolean d(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean e(V v10, V v11) {
        return v10.f19590b == v11.f19590b && v10.f19589a.equals(v11.f19589a);
    }

    private Pair<Object, Long> h(J0.E e10, Object obj, long j10) {
        int iE = e10.e(e10.h(obj, this.f19601a).f3127c, this.f19607g, this.f19608h);
        if (iE != -1) {
            return e10.k(this.f19602b, this.f19601a, iE, -9223372036854775807L, j10);
        }
        return null;
    }

    private V i(m0 m0Var) {
        return n(m0Var.f20130a, m0Var.f20131b, m0Var.f20132c, m0Var.f20148s);
    }

    private V j(J0.E e10, U u10, long j10) {
        Object obj;
        long j11;
        V v10 = u10.f19579f;
        int iD = e10.d(e10.b(v10.f19589a.f20664a), this.f19601a, this.f19602b, this.f19607g, this.f19608h);
        if (iD == -1) {
            return null;
        }
        int i10 = e10.g(iD, this.f19601a, true).f3127c;
        Object objE = C1466a.e(this.f19601a.f3126b);
        long j12 = v10.f19589a.f20667d;
        long j13 = 0;
        if (e10.n(i10, this.f19602b).f3161n == iD) {
            Pair<Object, Long> pairK = e10.k(this.f19602b, this.f19601a, i10, -9223372036854775807L, Math.max(0L, j10));
            if (pairK == null) {
                return null;
            }
            Object obj2 = pairK.first;
            long jLongValue = ((Long) pairK.second).longValue();
            U uK = u10.k();
            if (uK == null || !uK.f19575b.equals(obj2)) {
                long jM = M(obj2);
                if (jM == -1) {
                    jM = this.f19606f;
                    this.f19606f = 1 + jM;
                }
                j12 = jM;
            } else {
                j12 = uK.f19579f.f19589a.f20667d;
            }
            obj = obj2;
            j11 = jLongValue;
            j13 = -9223372036854775807L;
        } else {
            obj = objE;
            j11 = 0;
        }
        androidx.media3.exoplayer.source.r.b bVarJ = J(e10, obj, j11, j12, this.f19602b, this.f19601a);
        if (j13 != -9223372036854775807L && v10.f19591c != -9223372036854775807L) {
            boolean zW = w(v10.f19589a.f20664a, e10);
            if (bVarJ.b() && zW) {
                j13 = v10.f19591c;
            } else if (zW) {
                j11 = v10.f19591c;
            }
        }
        return n(e10, bVarJ, j13, j11);
    }

    private V k(J0.E e10, U u10, long j10) {
        V v10 = u10.f19579f;
        long jM = (u10.m() + v10.f19593e) - j10;
        return v10.f19595g ? j(e10, u10, jM) : l(e10, u10, jM);
    }

    private V l(J0.E e10, U u10, long j10) {
        V v10 = u10.f19579f;
        androidx.media3.exoplayer.source.r.b bVar = v10.f19589a;
        e10.h(bVar.f20664a, this.f19601a);
        if (!bVar.b()) {
            int i10 = bVar.f20668e;
            if (i10 != -1 && this.f19601a.q(i10)) {
                return j(e10, u10, j10);
            }
            int iK = this.f19601a.k(bVar.f20668e);
            boolean z10 = this.f19601a.r(bVar.f20668e) && this.f19601a.h(bVar.f20668e, iK) == 3;
            if (iK == this.f19601a.a(bVar.f20668e) || z10) {
                return p(e10, bVar.f20664a, r(e10, bVar.f20664a, bVar.f20668e), v10.f19593e, bVar.f20667d);
            }
            return o(e10, bVar.f20664a, bVar.f20668e, iK, v10.f19593e, bVar.f20667d);
        }
        int i11 = bVar.f20665b;
        int iA = this.f19601a.a(i11);
        if (iA == -1) {
            return null;
        }
        int iL = this.f19601a.l(i11, bVar.f20666c);
        if (iL < iA) {
            return o(e10, bVar.f20664a, i11, iL, v10.f19591c, bVar.f20667d);
        }
        long jLongValue = v10.f19591c;
        if (jLongValue == -9223372036854775807L) {
            J0.E.c cVar = this.f19602b;
            J0.E.b bVar2 = this.f19601a;
            Pair<Object, Long> pairK = e10.k(cVar, bVar2, bVar2.f3127c, -9223372036854775807L, Math.max(0L, j10));
            if (pairK == null) {
                return null;
            }
            jLongValue = ((Long) pairK.second).longValue();
        }
        return p(e10, bVar.f20664a, Math.max(r(e10, bVar.f20664a, bVar.f20665b), jLongValue), v10.f19591c, bVar.f20667d);
    }

    private V n(J0.E e10, androidx.media3.exoplayer.source.r.b bVar, long j10, long j11) {
        e10.h(bVar.f20664a, this.f19601a);
        return bVar.b() ? o(e10, bVar.f20664a, bVar.f20665b, bVar.f20666c, j10, bVar.f20667d) : p(e10, bVar.f20664a, j11, j10, bVar.f20667d);
    }

    private V o(J0.E e10, Object obj, int i10, int i11, long j10, long j11) {
        androidx.media3.exoplayer.source.r.b bVar = new androidx.media3.exoplayer.source.r.b(obj, i10, i11, j11);
        long jB = e10.h(bVar.f20664a, this.f19601a).b(bVar.f20665b, bVar.f20666c);
        long jG = i11 == this.f19601a.k(i10) ? this.f19601a.g() : 0L;
        boolean zR = this.f19601a.r(bVar.f20665b);
        if (jB != -9223372036854775807L && jG >= jB) {
            jG = Math.max(0L, jB - 1);
        }
        return new V(bVar, jG, j10, -9223372036854775807L, jB, zR, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    private V p(J0.E e10, Object obj, long j10, long j11, long j12) {
        boolean z10;
        long j13;
        long jF;
        long j14;
        long jMax;
        e10.h(obj, this.f19601a);
        int iD = this.f19601a.d(j10);
        boolean z11 = iD != -1 && this.f19601a.q(iD);
        if (iD == -1) {
            if (this.f19601a.c() > 0) {
                J0.E.b bVar = this.f19601a;
                if (bVar.r(bVar.o())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else if (this.f19601a.r(iD)) {
            long jF2 = this.f19601a.f(iD);
            J0.E.b bVar2 = this.f19601a;
            if (jF2 == bVar2.f3128d && bVar2.p(iD)) {
                z10 = true;
                iD = -1;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        androidx.media3.exoplayer.source.r.b bVar3 = new androidx.media3.exoplayer.source.r.b(obj, j12, iD);
        boolean zY = y(bVar3);
        boolean zA = A(e10, bVar3);
        boolean z12 = z(e10, bVar3, zY);
        boolean z13 = (iD == -1 || !this.f19601a.r(iD) || z11) ? false : true;
        if (iD == -1 || z11) {
            if (z10) {
                jF = this.f19601a.f3128d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.f19601a.f3128d;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L || j10 < j14) {
                jMax = j10;
            } else {
                jMax = Math.max(0L, j14 - ((long) ((z12 || !z10) ? 1 : 0)));
            }
            return new V(bVar3, jMax, j11, j13, j14, z13, zY, zA, z12);
        }
        jF = this.f19601a.f(iD);
        j13 = jF;
        if (j13 != -9223372036854775807L) {
            j14 = this.f19601a.f3128d;
        } else {
            j14 = this.f19601a.f3128d;
        }
        if (j14 != -9223372036854775807L) {
            jMax = j10;
        } else {
            jMax = j10;
        }
        return new V(bVar3, jMax, j11, j13, j14, z13, zY, zA, z12);
    }

    private V q(J0.E e10, Object obj, long j10, long j11) {
        androidx.media3.exoplayer.source.r.b bVarJ = J(e10, obj, j10, j11, this.f19602b, this.f19601a);
        return bVarJ.b() ? o(e10, bVarJ.f20664a, bVarJ.f20665b, bVarJ.f20666c, j10, bVarJ.f20667d) : p(e10, bVarJ.f20664a, j10, -9223372036854775807L, bVarJ.f20667d);
    }

    private long r(J0.E e10, Object obj, int i10) {
        e10.h(obj, this.f19601a);
        long jF = this.f19601a.f(i10);
        return jF == Long.MIN_VALUE ? this.f19601a.f3128d : jF + this.f19601a.i(i10);
    }

    private boolean w(Object obj, J0.E e10) {
        int iC = e10.h(obj, this.f19601a).c();
        int iO = this.f19601a.o();
        if (iC <= 0 || !this.f19601a.r(iO)) {
            return false;
        }
        return iC > 1 || this.f19601a.f(iO) != Long.MIN_VALUE;
    }

    private boolean y(androidx.media3.exoplayer.source.r.b bVar) {
        return !bVar.b() && bVar.f20668e == -1;
    }

    private boolean z(J0.E e10, androidx.media3.exoplayer.source.r.b bVar, boolean z10) {
        int iB = e10.b(bVar.f20664a);
        return !e10.n(e10.f(iB, this.f19601a).f3127c, this.f19602b).f3156i && e10.r(iB, this.f19601a, this.f19602b, this.f19607g, this.f19608h) && z10;
    }

    public boolean B(androidx.media3.exoplayer.source.q qVar) {
        U u10 = this.f19611k;
        return u10 != null && u10.f19574a == qVar;
    }

    public void E(long j10) {
        U u10 = this.f19611k;
        if (u10 != null) {
            u10.t(j10);
        }
    }

    public void G() {
        if (this.f19616p.isEmpty()) {
            return;
        }
        F(new ArrayList());
    }

    public boolean H(U u10) {
        C1466a.i(u10);
        boolean z10 = false;
        if (u10.equals(this.f19611k)) {
            return false;
        }
        this.f19611k = u10;
        while (u10.k() != null) {
            u10 = (U) C1466a.e(u10.k());
            if (u10 == this.f19610j) {
                this.f19610j = this.f19609i;
                z10 = true;
            }
            u10.u();
            this.f19612l--;
        }
        ((U) C1466a.e(this.f19611k)).x(null);
        D();
        return z10;
    }

    public androidx.media3.exoplayer.source.r.b K(J0.E e10, Object obj, long j10) {
        long jL = L(e10, obj);
        e10.h(obj, this.f19601a);
        e10.n(this.f19601a.f3127c, this.f19602b);
        boolean z10 = false;
        for (int iB = e10.b(obj); iB >= this.f19602b.f3161n; iB--) {
            e10.g(iB, this.f19601a, true);
            boolean z11 = this.f19601a.c() > 0;
            z10 |= z11;
            J0.E.b bVar = this.f19601a;
            if (bVar.e(bVar.f3128d) != -1) {
                obj = C1466a.e(this.f19601a.f3126b);
            }
            if (z10 && (!z11 || this.f19601a.f3128d != 0)) {
                break;
            }
        }
        return J(e10, obj, j10, jL, this.f19602b, this.f19601a);
    }

    public boolean N() {
        U u10 = this.f19611k;
        if (u10 != null) {
            return !u10.f19579f.f19597i && u10.r() && this.f19611k.f19579f.f19593e != -9223372036854775807L && this.f19612l < 100;
        }
        return true;
    }

    public void P(J0.E e10, ExoPlayer.c cVar) {
        this.f19615o = cVar;
        x(e10);
    }

    public boolean Q(J0.E e10, long j10, long j11) {
        V v10;
        U uK = this.f19609i;
        U u10 = null;
        while (uK != null) {
            V v11 = uK.f19579f;
            if (u10 == null) {
                v10 = v(e10, v11);
            } else {
                V vK = k(e10, u10, j10);
                if (vK == null) {
                    return !H(u10);
                }
                if (!e(v11, vK)) {
                    return !H(u10);
                }
                v10 = vK;
            }
            uK.f19579f = v10.a(v11.f19591c);
            if (!d(v11.f19593e, v10.f19593e)) {
                uK.B();
                long j12 = v10.f19593e;
                return (H(uK) || (uK == this.f19610j && !uK.f19579f.f19594f && ((j11 > Long.MIN_VALUE ? 1 : (j11 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j11 > ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : uK.A(j12)) ? 1 : (j11 == ((j12 > (-9223372036854775807L) ? 1 : (j12 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : uK.A(j12)) ? 0 : -1)) >= 0))) ? false : true;
            }
            u10 = uK;
            uK = uK.k();
        }
        return true;
    }

    public boolean R(J0.E e10, int i10) {
        this.f19607g = i10;
        return O(e10);
    }

    public boolean S(J0.E e10, boolean z10) {
        this.f19608h = z10;
        return O(e10);
    }

    public U b() {
        U u10 = this.f19609i;
        if (u10 == null) {
            return null;
        }
        if (u10 == this.f19610j) {
            this.f19610j = u10.k();
        }
        this.f19609i.u();
        int i10 = this.f19612l - 1;
        this.f19612l = i10;
        if (i10 == 0) {
            this.f19611k = null;
            U u11 = this.f19609i;
            this.f19613m = u11.f19575b;
            this.f19614n = u11.f19579f.f19589a.f20667d;
        }
        this.f19609i = this.f19609i.k();
        D();
        return this.f19609i;
    }

    public U c() {
        this.f19610j = ((U) C1466a.i(this.f19610j)).k();
        D();
        return (U) C1466a.i(this.f19610j);
    }

    public void f() {
        if (this.f19612l == 0) {
            return;
        }
        U uK = (U) C1466a.i(this.f19609i);
        this.f19613m = uK.f19575b;
        this.f19614n = uK.f19579f.f19589a.f20667d;
        while (uK != null) {
            uK.u();
            uK = uK.k();
        }
        this.f19609i = null;
        this.f19611k = null;
        this.f19610j = null;
        this.f19612l = 0;
        D();
    }

    public U g(V v10) {
        U u10 = this.f19611k;
        long jM = u10 == null ? 1000000000000L : (u10.m() + this.f19611k.f19579f.f19593e) - v10.f19590b;
        U uI = I(v10);
        if (uI == null) {
            uI = this.f19605e.a(v10, jM);
        } else {
            uI.f19579f = v10;
            uI.y(jM);
        }
        U u11 = this.f19611k;
        if (u11 != null) {
            u11.x(uI);
        } else {
            this.f19609i = uI;
            this.f19610j = uI;
        }
        this.f19613m = null;
        this.f19611k = uI;
        this.f19612l++;
        D();
        return uI;
    }

    public U m() {
        return this.f19611k;
    }

    public V s(long j10, m0 m0Var) {
        U u10 = this.f19611k;
        return u10 == null ? i(m0Var) : k(m0Var.f20130a, u10, j10);
    }

    public U t() {
        return this.f19609i;
    }

    public U u() {
        return this.f19610j;
    }

    public V v(J0.E e10, V v10) {
        long j10;
        boolean zR;
        int i10;
        androidx.media3.exoplayer.source.r.b bVar = v10.f19589a;
        boolean zY = y(bVar);
        boolean zA = A(e10, bVar);
        boolean z10 = z(e10, bVar, zY);
        e10.h(v10.f19589a.f20664a, this.f19601a);
        long jF = (bVar.b() || (i10 = bVar.f20668e) == -1) ? -9223372036854775807L : this.f19601a.f(i10);
        if (bVar.b()) {
            j10 = this.f19601a.b(bVar.f20665b, bVar.f20666c);
        } else {
            j10 = (jF == -9223372036854775807L || jF == Long.MIN_VALUE) ? this.f19601a.j() : jF;
        }
        if (bVar.b()) {
            zR = this.f19601a.r(bVar.f20665b);
        } else {
            int i11 = bVar.f20668e;
            zR = i11 != -1 && this.f19601a.r(i11);
        }
        return new V(bVar, v10.f19590b, v10.f19591c, jF, j10, zR, zY, zA, z10);
    }

    public void x(J0.E e10) {
        U u10;
        X x10;
        if (this.f19615o.f19466a == -9223372036854775807L || (u10 = this.f19611k) == null) {
            G();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> pairH = h(e10, u10.f19579f.f19589a.f20664a, 0L);
        if (pairH == null || e10.n(e10.h(pairH.first, this.f19601a).f3127c, this.f19602b).f()) {
            x10 = this;
        } else {
            long jM = M(pairH.first);
            if (jM == -1) {
                jM = this.f19606f;
                this.f19606f = 1 + jM;
            }
            x10 = this;
            V vQ = x10.q(e10, pairH.first, ((Long) pairH.second).longValue(), jM);
            U uI = x10.I(vQ);
            if (uI == null) {
                uI = x10.f19605e.a(vQ, (u10.m() + u10.f19579f.f19593e) - vQ.f19590b);
            }
            arrayList.add(uI);
        }
        x10.F(arrayList);
    }
}
