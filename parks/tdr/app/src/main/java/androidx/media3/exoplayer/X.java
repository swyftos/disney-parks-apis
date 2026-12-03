package androidx.media3.exoplayer;

import N0.C0574a;
import S0.InterfaceC0590a;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaPeriodQueue.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class X {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0590a f10251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final N0.i f10252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final U.a f10253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private U f10257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private U f10258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private U f10259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object f10261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f10262n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ExoPlayer.c f10263o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K0.E.b f10249a = new K0.E.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K0.E.c f10250b = new K0.E.c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<U> f10264p = new ArrayList();

    public X(InterfaceC0590a interfaceC0590a, N0.i iVar, U.a aVar, ExoPlayer.c cVar) {
        this.f10251c = interfaceC0590a;
        this.f10252d = iVar;
        this.f10253e = aVar;
        this.f10263o = cVar;
    }

    private boolean A(K0.E e5, androidx.media3.exoplayer.source.r.b bVar) {
        if (y(bVar)) {
            return e5.n(e5.h(bVar.f11312a, this.f10249a).f1572c, this.f10250b).f1607o == e5.b(bVar.f11312a);
        }
        return false;
    }

    private static boolean C(K0.E.b bVar) {
        int iC = bVar.c();
        if (iC != 0 && ((iC != 1 || !bVar.q(0)) && bVar.r(bVar.o()))) {
            long jI = 0;
            if (bVar.e(0L) == -1) {
                if (bVar.f1573d == 0) {
                    return true;
                }
                int i5 = iC - (bVar.q(iC + (-1)) ? 2 : 1);
                for (int i6 = 0; i6 <= i5; i6++) {
                    jI += bVar.i(i6);
                }
                if (bVar.f1573d <= jI) {
                    return true;
                }
            }
        }
        return false;
    }

    private void D() {
        final v5.t.a aVarS = v5.t.s();
        for (U uK = this.f10257i; uK != null; uK = uK.k()) {
            aVarS.h(uK.f10227f.f10237a);
        }
        U u4 = this.f10258j;
        final androidx.media3.exoplayer.source.r.b bVar = u4 == null ? null : u4.f10227f.f10237a;
        this.f10252d.h(new Runnable() { // from class: androidx.media3.exoplayer.W
            @Override // java.lang.Runnable
            public final void run() {
                this.f10246a.f10251c.C(aVarS.k(), bVar);
            }
        });
    }

    private void F(List<U> list) {
        for (int i5 = 0; i5 < this.f10264p.size(); i5++) {
            this.f10264p.get(i5).u();
        }
        this.f10264p = list;
    }

    private U I(V v4) {
        for (int i5 = 0; i5 < this.f10264p.size(); i5++) {
            if (this.f10264p.get(i5).d(v4)) {
                return this.f10264p.remove(i5);
            }
        }
        return null;
    }

    private static androidx.media3.exoplayer.source.r.b J(K0.E e5, Object obj, long j5, long j6, K0.E.c cVar, K0.E.b bVar) {
        e5.h(obj, bVar);
        e5.n(bVar.f1572c, cVar);
        for (int iB = e5.b(obj); C(bVar) && iB <= cVar.f1607o; iB++) {
            e5.g(iB, bVar, true);
            obj = C0574a.e(bVar.f1571b);
        }
        e5.h(obj, bVar);
        int iE = bVar.e(j5);
        return iE == -1 ? new androidx.media3.exoplayer.source.r.b(obj, j6, bVar.d(j5)) : new androidx.media3.exoplayer.source.r.b(obj, iE, bVar.k(iE), j6);
    }

    private long L(K0.E e5, Object obj) {
        int iB;
        int i5 = e5.h(obj, this.f10249a).f1572c;
        Object obj2 = this.f10261m;
        if (obj2 != null && (iB = e5.b(obj2)) != -1 && e5.f(iB, this.f10249a).f1572c == i5) {
            return this.f10262n;
        }
        for (U uK = this.f10257i; uK != null; uK = uK.k()) {
            if (uK.f10223b.equals(obj)) {
                return uK.f10227f.f10237a.f11315d;
            }
        }
        for (U uK2 = this.f10257i; uK2 != null; uK2 = uK2.k()) {
            int iB2 = e5.b(uK2.f10223b);
            if (iB2 != -1 && e5.f(iB2, this.f10249a).f1572c == i5) {
                return uK2.f10227f.f10237a.f11315d;
            }
        }
        long jM = M(obj);
        if (jM != -1) {
            return jM;
        }
        long j5 = this.f10254f;
        this.f10254f = 1 + j5;
        if (this.f10257i == null) {
            this.f10261m = obj;
            this.f10262n = j5;
        }
        return j5;
    }

    private long M(Object obj) {
        for (int i5 = 0; i5 < this.f10264p.size(); i5++) {
            U u4 = this.f10264p.get(i5);
            if (u4.f10223b.equals(obj)) {
                return u4.f10227f.f10237a.f11315d;
            }
        }
        return -1L;
    }

    private boolean O(K0.E e5) {
        K0.E e6;
        U uK = this.f10257i;
        if (uK == null) {
            return true;
        }
        int iB = e5.b(uK.f10223b);
        while (true) {
            e6 = e5;
            iB = e6.d(iB, this.f10249a, this.f10250b, this.f10255g, this.f10256h);
            while (((U) C0574a.e(uK)).k() != null && !uK.f10227f.f10243g) {
                uK = uK.k();
            }
            U uK2 = uK.k();
            if (iB == -1 || uK2 == null || e6.b(uK2.f10223b) != iB) {
                break;
            }
            uK = uK2;
            e5 = e6;
        }
        boolean zH = H(uK);
        uK.f10227f = v(e6, uK.f10227f);
        return !zH;
    }

    static boolean d(long j5, long j6) {
        return j5 == -9223372036854775807L || j5 == j6;
    }

    private boolean e(V v4, V v5) {
        return v4.f10238b == v5.f10238b && v4.f10237a.equals(v5.f10237a);
    }

    private Pair<Object, Long> h(K0.E e5, Object obj, long j5) {
        int iE = e5.e(e5.h(obj, this.f10249a).f1572c, this.f10255g, this.f10256h);
        if (iE != -1) {
            return e5.k(this.f10250b, this.f10249a, iE, -9223372036854775807L, j5);
        }
        return null;
    }

    private V i(m0 m0Var) {
        return n(m0Var.f10778a, m0Var.f10779b, m0Var.f10780c, m0Var.f10796s);
    }

    private V j(K0.E e5, U u4, long j5) {
        Object obj;
        long j6;
        V v4 = u4.f10227f;
        int iD = e5.d(e5.b(v4.f10237a.f11312a), this.f10249a, this.f10250b, this.f10255g, this.f10256h);
        if (iD == -1) {
            return null;
        }
        int i5 = e5.g(iD, this.f10249a, true).f1572c;
        Object objE = C0574a.e(this.f10249a.f1571b);
        long j7 = v4.f10237a.f11315d;
        long j8 = 0;
        if (e5.n(i5, this.f10250b).f1606n == iD) {
            Pair<Object, Long> pairK = e5.k(this.f10250b, this.f10249a, i5, -9223372036854775807L, Math.max(0L, j5));
            if (pairK == null) {
                return null;
            }
            Object obj2 = pairK.first;
            long jLongValue = ((Long) pairK.second).longValue();
            U uK = u4.k();
            if (uK == null || !uK.f10223b.equals(obj2)) {
                long jM = M(obj2);
                if (jM == -1) {
                    jM = this.f10254f;
                    this.f10254f = 1 + jM;
                }
                j7 = jM;
            } else {
                j7 = uK.f10227f.f10237a.f11315d;
            }
            obj = obj2;
            j6 = jLongValue;
            j8 = -9223372036854775807L;
        } else {
            obj = objE;
            j6 = 0;
        }
        androidx.media3.exoplayer.source.r.b bVarJ = J(e5, obj, j6, j7, this.f10250b, this.f10249a);
        if (j8 != -9223372036854775807L && v4.f10239c != -9223372036854775807L) {
            boolean zW = w(v4.f10237a.f11312a, e5);
            if (bVarJ.b() && zW) {
                j8 = v4.f10239c;
            } else if (zW) {
                j6 = v4.f10239c;
            }
        }
        return n(e5, bVarJ, j8, j6);
    }

    private V k(K0.E e5, U u4, long j5) {
        V v4 = u4.f10227f;
        long jM = (u4.m() + v4.f10241e) - j5;
        return v4.f10243g ? j(e5, u4, jM) : l(e5, u4, jM);
    }

    private V l(K0.E e5, U u4, long j5) {
        V v4 = u4.f10227f;
        androidx.media3.exoplayer.source.r.b bVar = v4.f10237a;
        e5.h(bVar.f11312a, this.f10249a);
        if (!bVar.b()) {
            int i5 = bVar.f11316e;
            if (i5 != -1 && this.f10249a.q(i5)) {
                return j(e5, u4, j5);
            }
            int iK = this.f10249a.k(bVar.f11316e);
            boolean z4 = this.f10249a.r(bVar.f11316e) && this.f10249a.h(bVar.f11316e, iK) == 3;
            if (iK == this.f10249a.a(bVar.f11316e) || z4) {
                return p(e5, bVar.f11312a, r(e5, bVar.f11312a, bVar.f11316e), v4.f10241e, bVar.f11315d);
            }
            return o(e5, bVar.f11312a, bVar.f11316e, iK, v4.f10241e, bVar.f11315d);
        }
        int i6 = bVar.f11313b;
        int iA = this.f10249a.a(i6);
        if (iA == -1) {
            return null;
        }
        int iL = this.f10249a.l(i6, bVar.f11314c);
        if (iL < iA) {
            return o(e5, bVar.f11312a, i6, iL, v4.f10239c, bVar.f11315d);
        }
        long jLongValue = v4.f10239c;
        if (jLongValue == -9223372036854775807L) {
            K0.E.c cVar = this.f10250b;
            K0.E.b bVar2 = this.f10249a;
            Pair<Object, Long> pairK = e5.k(cVar, bVar2, bVar2.f1572c, -9223372036854775807L, Math.max(0L, j5));
            if (pairK == null) {
                return null;
            }
            jLongValue = ((Long) pairK.second).longValue();
        }
        return p(e5, bVar.f11312a, Math.max(r(e5, bVar.f11312a, bVar.f11313b), jLongValue), v4.f10239c, bVar.f11315d);
    }

    private V n(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, long j5, long j6) {
        e5.h(bVar.f11312a, this.f10249a);
        return bVar.b() ? o(e5, bVar.f11312a, bVar.f11313b, bVar.f11314c, j5, bVar.f11315d) : p(e5, bVar.f11312a, j6, j5, bVar.f11315d);
    }

    private V o(K0.E e5, Object obj, int i5, int i6, long j5, long j6) {
        androidx.media3.exoplayer.source.r.b bVar = new androidx.media3.exoplayer.source.r.b(obj, i5, i6, j6);
        long jB = e5.h(bVar.f11312a, this.f10249a).b(bVar.f11313b, bVar.f11314c);
        long jG = i6 == this.f10249a.k(i5) ? this.f10249a.g() : 0L;
        boolean zR = this.f10249a.r(bVar.f11313b);
        if (jB != -9223372036854775807L && jG >= jB) {
            jG = Math.max(0L, jB - 1);
        }
        return new V(bVar, jG, j5, -9223372036854775807L, jB, zR, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    private V p(K0.E e5, Object obj, long j5, long j6, long j7) {
        boolean z4;
        long j8;
        long jF;
        long j9;
        long jMax;
        e5.h(obj, this.f10249a);
        int iD = this.f10249a.d(j5);
        boolean z5 = iD != -1 && this.f10249a.q(iD);
        if (iD == -1) {
            if (this.f10249a.c() > 0) {
                K0.E.b bVar = this.f10249a;
                if (bVar.r(bVar.o())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
        } else if (this.f10249a.r(iD)) {
            long jF2 = this.f10249a.f(iD);
            K0.E.b bVar2 = this.f10249a;
            if (jF2 == bVar2.f1573d && bVar2.p(iD)) {
                z4 = true;
                iD = -1;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        androidx.media3.exoplayer.source.r.b bVar3 = new androidx.media3.exoplayer.source.r.b(obj, j7, iD);
        boolean zY = y(bVar3);
        boolean zA = A(e5, bVar3);
        boolean z6 = z(e5, bVar3, zY);
        boolean z7 = (iD == -1 || !this.f10249a.r(iD) || z5) ? false : true;
        if (iD == -1 || z5) {
            if (z4) {
                jF = this.f10249a.f1573d;
            } else {
                j8 = -9223372036854775807L;
            }
            if (j8 != -9223372036854775807L || j8 == Long.MIN_VALUE) {
                j9 = this.f10249a.f1573d;
            } else {
                j9 = j8;
            }
            if (j9 != -9223372036854775807L || j5 < j9) {
                jMax = j5;
            } else {
                jMax = Math.max(0L, j9 - ((long) ((z6 || !z4) ? 1 : 0)));
            }
            return new V(bVar3, jMax, j6, j8, j9, z7, zY, zA, z6);
        }
        jF = this.f10249a.f(iD);
        j8 = jF;
        if (j8 != -9223372036854775807L) {
            j9 = this.f10249a.f1573d;
        } else {
            j9 = this.f10249a.f1573d;
        }
        if (j9 != -9223372036854775807L) {
            jMax = j5;
        } else {
            jMax = j5;
        }
        return new V(bVar3, jMax, j6, j8, j9, z7, zY, zA, z6);
    }

    private V q(K0.E e5, Object obj, long j5, long j6) {
        androidx.media3.exoplayer.source.r.b bVarJ = J(e5, obj, j5, j6, this.f10250b, this.f10249a);
        return bVarJ.b() ? o(e5, bVarJ.f11312a, bVarJ.f11313b, bVarJ.f11314c, j5, bVarJ.f11315d) : p(e5, bVarJ.f11312a, j5, -9223372036854775807L, bVarJ.f11315d);
    }

    private long r(K0.E e5, Object obj, int i5) {
        e5.h(obj, this.f10249a);
        long jF = this.f10249a.f(i5);
        return jF == Long.MIN_VALUE ? this.f10249a.f1573d : jF + this.f10249a.i(i5);
    }

    private boolean w(Object obj, K0.E e5) {
        int iC = e5.h(obj, this.f10249a).c();
        int iO = this.f10249a.o();
        if (iC <= 0 || !this.f10249a.r(iO)) {
            return false;
        }
        return iC > 1 || this.f10249a.f(iO) != Long.MIN_VALUE;
    }

    private boolean y(androidx.media3.exoplayer.source.r.b bVar) {
        return !bVar.b() && bVar.f11316e == -1;
    }

    private boolean z(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, boolean z4) {
        int iB = e5.b(bVar.f11312a);
        return !e5.n(e5.f(iB, this.f10249a).f1572c, this.f10250b).f1601i && e5.r(iB, this.f10249a, this.f10250b, this.f10255g, this.f10256h) && z4;
    }

    public boolean B(androidx.media3.exoplayer.source.q qVar) {
        U u4 = this.f10259k;
        return u4 != null && u4.f10222a == qVar;
    }

    public void E(long j5) {
        U u4 = this.f10259k;
        if (u4 != null) {
            u4.t(j5);
        }
    }

    public void G() {
        if (this.f10264p.isEmpty()) {
            return;
        }
        F(new ArrayList());
    }

    public boolean H(U u4) {
        C0574a.i(u4);
        boolean z4 = false;
        if (u4.equals(this.f10259k)) {
            return false;
        }
        this.f10259k = u4;
        while (u4.k() != null) {
            u4 = (U) C0574a.e(u4.k());
            if (u4 == this.f10258j) {
                this.f10258j = this.f10257i;
                z4 = true;
            }
            u4.u();
            this.f10260l--;
        }
        ((U) C0574a.e(this.f10259k)).x(null);
        D();
        return z4;
    }

    public androidx.media3.exoplayer.source.r.b K(K0.E e5, Object obj, long j5) {
        long jL = L(e5, obj);
        e5.h(obj, this.f10249a);
        e5.n(this.f10249a.f1572c, this.f10250b);
        boolean z4 = false;
        for (int iB = e5.b(obj); iB >= this.f10250b.f1606n; iB--) {
            e5.g(iB, this.f10249a, true);
            boolean z5 = this.f10249a.c() > 0;
            z4 |= z5;
            K0.E.b bVar = this.f10249a;
            if (bVar.e(bVar.f1573d) != -1) {
                obj = C0574a.e(this.f10249a.f1571b);
            }
            if (z4 && (!z5 || this.f10249a.f1573d != 0)) {
                break;
            }
        }
        return J(e5, obj, j5, jL, this.f10250b, this.f10249a);
    }

    public boolean N() {
        U u4 = this.f10259k;
        if (u4 != null) {
            return !u4.f10227f.f10245i && u4.r() && this.f10259k.f10227f.f10241e != -9223372036854775807L && this.f10260l < 100;
        }
        return true;
    }

    public void P(K0.E e5, ExoPlayer.c cVar) {
        this.f10263o = cVar;
        x(e5);
    }

    public boolean Q(K0.E e5, long j5, long j6) {
        V v4;
        U uK = this.f10257i;
        U u4 = null;
        while (uK != null) {
            V v5 = uK.f10227f;
            if (u4 == null) {
                v4 = v(e5, v5);
            } else {
                V vK = k(e5, u4, j5);
                if (vK == null) {
                    return !H(u4);
                }
                if (!e(v5, vK)) {
                    return !H(u4);
                }
                v4 = vK;
            }
            uK.f10227f = v4.a(v5.f10239c);
            if (!d(v5.f10241e, v4.f10241e)) {
                uK.B();
                long j7 = v4.f10241e;
                return (H(uK) || (uK == this.f10258j && !uK.f10227f.f10242f && ((j6 > Long.MIN_VALUE ? 1 : (j6 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j6 > ((j7 > (-9223372036854775807L) ? 1 : (j7 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : uK.A(j7)) ? 1 : (j6 == ((j7 > (-9223372036854775807L) ? 1 : (j7 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : uK.A(j7)) ? 0 : -1)) >= 0))) ? false : true;
            }
            u4 = uK;
            uK = uK.k();
        }
        return true;
    }

    public boolean R(K0.E e5, int i5) {
        this.f10255g = i5;
        return O(e5);
    }

    public boolean S(K0.E e5, boolean z4) {
        this.f10256h = z4;
        return O(e5);
    }

    public U b() {
        U u4 = this.f10257i;
        if (u4 == null) {
            return null;
        }
        if (u4 == this.f10258j) {
            this.f10258j = u4.k();
        }
        this.f10257i.u();
        int i5 = this.f10260l - 1;
        this.f10260l = i5;
        if (i5 == 0) {
            this.f10259k = null;
            U u5 = this.f10257i;
            this.f10261m = u5.f10223b;
            this.f10262n = u5.f10227f.f10237a.f11315d;
        }
        this.f10257i = this.f10257i.k();
        D();
        return this.f10257i;
    }

    public U c() {
        this.f10258j = ((U) C0574a.i(this.f10258j)).k();
        D();
        return (U) C0574a.i(this.f10258j);
    }

    public void f() {
        if (this.f10260l == 0) {
            return;
        }
        U uK = (U) C0574a.i(this.f10257i);
        this.f10261m = uK.f10223b;
        this.f10262n = uK.f10227f.f10237a.f11315d;
        while (uK != null) {
            uK.u();
            uK = uK.k();
        }
        this.f10257i = null;
        this.f10259k = null;
        this.f10258j = null;
        this.f10260l = 0;
        D();
    }

    public U g(V v4) {
        U u4 = this.f10259k;
        long jM = u4 == null ? 1000000000000L : (u4.m() + this.f10259k.f10227f.f10241e) - v4.f10238b;
        U uI = I(v4);
        if (uI == null) {
            uI = this.f10253e.a(v4, jM);
        } else {
            uI.f10227f = v4;
            uI.y(jM);
        }
        U u5 = this.f10259k;
        if (u5 != null) {
            u5.x(uI);
        } else {
            this.f10257i = uI;
            this.f10258j = uI;
        }
        this.f10261m = null;
        this.f10259k = uI;
        this.f10260l++;
        D();
        return uI;
    }

    public U m() {
        return this.f10259k;
    }

    public V s(long j5, m0 m0Var) {
        U u4 = this.f10259k;
        return u4 == null ? i(m0Var) : k(m0Var.f10778a, u4, j5);
    }

    public U t() {
        return this.f10257i;
    }

    public U u() {
        return this.f10258j;
    }

    public V v(K0.E e5, V v4) {
        long j5;
        boolean zR;
        int i5;
        androidx.media3.exoplayer.source.r.b bVar = v4.f10237a;
        boolean zY = y(bVar);
        boolean zA = A(e5, bVar);
        boolean z4 = z(e5, bVar, zY);
        e5.h(v4.f10237a.f11312a, this.f10249a);
        long jF = (bVar.b() || (i5 = bVar.f11316e) == -1) ? -9223372036854775807L : this.f10249a.f(i5);
        if (bVar.b()) {
            j5 = this.f10249a.b(bVar.f11313b, bVar.f11314c);
        } else {
            j5 = (jF == -9223372036854775807L || jF == Long.MIN_VALUE) ? this.f10249a.j() : jF;
        }
        if (bVar.b()) {
            zR = this.f10249a.r(bVar.f11313b);
        } else {
            int i6 = bVar.f11316e;
            zR = i6 != -1 && this.f10249a.r(i6);
        }
        return new V(bVar, v4.f10238b, v4.f10239c, jF, j5, zR, zY, zA, z4);
    }

    public void x(K0.E e5) {
        U u4;
        X x4;
        if (this.f10263o.f10114a == -9223372036854775807L || (u4 = this.f10259k) == null) {
            G();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> pairH = h(e5, u4.f10227f.f10237a.f11312a, 0L);
        if (pairH == null || e5.n(e5.h(pairH.first, this.f10249a).f1572c, this.f10250b).f()) {
            x4 = this;
        } else {
            long jM = M(pairH.first);
            if (jM == -1) {
                jM = this.f10254f;
                this.f10254f = 1 + jM;
            }
            x4 = this;
            V vQ = x4.q(e5, pairH.first, ((Long) pairH.second).longValue(), jM);
            U uI = x4.I(vQ);
            if (uI == null) {
                uI = x4.f10253e.a(vQ, (u4.m() + u4.f10227f.f10241e) - vQ.f10238b);
            }
            arrayList.add(uI);
        }
        x4.F(arrayList);
    }
}
