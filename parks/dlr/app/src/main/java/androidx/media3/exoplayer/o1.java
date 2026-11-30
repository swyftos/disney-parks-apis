package androidx.media3.exoplayer;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class o1 {
    private final m6.a c;
    private final h6.p d;
    private final l1.a e;
    private long f;
    private int g;
    private boolean h;
    private ExoPlayer.c i;
    private l1 j;
    private l1 k;
    private l1 l;
    private l1 m;
    private l1 n;
    private int o;
    private Object p;
    private long q;
    private final e6.d0.b a = new e6.d0.b();
    private final e6.d0.c b = new e6.d0.c();
    private List<l1> r = new ArrayList();

    public o1(m6.a aVar, h6.p pVar, l1.a aVar2, ExoPlayer.c cVar) {
        this.c = aVar;
        this.d = pVar;
        this.e = aVar2;
        this.i = cVar;
    }

    private boolean A(Object obj, e6.d0 d0Var) {
        int iC = d0Var.h(obj, this.a).c();
        int iP = this.a.p();
        if (iC <= 0 || !this.a.s(iP)) {
            return false;
        }
        return iC > 1 || this.a.f(iP) != Long.MIN_VALUE;
    }

    private boolean C(b7.d0.b bVar) {
        return !bVar.b() && bVar.e == -1;
    }

    private boolean D(e6.d0 d0Var, b7.d0.b bVar, boolean z) {
        int iB = d0Var.b(bVar.a);
        return !d0Var.n(d0Var.f(iB, this.a).c, this.b).i && d0Var.r(iB, this.a, this.b, this.g, this.h) && z;
    }

    private boolean E(e6.d0 d0Var, b7.d0.b bVar) {
        if (C(bVar)) {
            return d0Var.n(d0Var.h(bVar.a, this.a).c, this.b).o == d0Var.b(bVar.a);
        }
        return false;
    }

    private static boolean H(e6.d0.b bVar) {
        int iC = bVar.c();
        if (iC != 0 && ((iC != 1 || !bVar.r(0)) && bVar.s(bVar.p()))) {
            long jI = 0;
            if (bVar.e(0L) == -1) {
                if (bVar.d == 0) {
                    return true;
                }
                int i = iC - (bVar.r(iC + (-1)) ? 2 : 1);
                for (int i2 = 0; i2 <= i; i2++) {
                    jI += bVar.i(i2);
                }
                if (bVar.d <= jI) {
                    return true;
                }
            }
        }
        return false;
    }

    private void J() {
        final com.google.common.collect.v0.a aVarM = com.google.common.collect.v0.m();
        for (l1 l1VarK = this.j; l1VarK != null; l1VarK = l1VarK.k()) {
            aVarM.i(l1VarK.h.a);
        }
        l1 l1Var = this.k;
        final b7.d0.b bVar = l1Var == null ? null : l1Var.h.a;
        this.d.post(new Runnable() { // from class: androidx.media3.exoplayer.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.l(aVarM.m(), bVar);
            }
        });
    }

    private void L(List<l1> list) {
        for (int i = 0; i < this.r.size(); i++) {
            this.r.get(i).x();
        }
        this.r = list;
        this.n = null;
        I();
    }

    private l1 O(m1 m1Var) {
        for (int i = 0; i < this.r.size(); i++) {
            if (this.r.get(i).d(m1Var)) {
                return this.r.remove(i);
            }
        }
        return null;
    }

    private static b7.d0.b P(e6.d0 d0Var, Object obj, long j, long j2, e6.d0.c cVar, e6.d0.b bVar) {
        d0Var.h(obj, bVar);
        d0Var.n(bVar.c, cVar);
        for (int iB = d0Var.b(obj); H(bVar) && iB <= cVar.o; iB++) {
            d0Var.g(iB, bVar, true);
            obj = com.google.common.base.s.s(bVar.b);
        }
        d0Var.h(obj, bVar);
        int iE = bVar.e(j);
        return iE == -1 ? new b7.d0.b(obj, j2, bVar.d(j)) : new b7.d0.b(obj, iE, bVar.l(iE), j2);
    }

    private long R(e6.d0 d0Var, Object obj) {
        int iB;
        int i = d0Var.h(obj, this.a).c;
        Object obj2 = this.p;
        if (obj2 != null && (iB = d0Var.b(obj2)) != -1 && d0Var.f(iB, this.a).c == i) {
            return this.q;
        }
        for (l1 l1VarK = this.j; l1VarK != null; l1VarK = l1VarK.k()) {
            if (l1VarK.b.equals(obj)) {
                return l1VarK.h.a.d;
            }
        }
        for (l1 l1VarK2 = this.j; l1VarK2 != null; l1VarK2 = l1VarK2.k()) {
            int iB2 = d0Var.b(l1VarK2.b);
            if (iB2 != -1 && d0Var.f(iB2, this.a).c == i) {
                return l1VarK2.h.a.d;
            }
        }
        long jS = S(obj);
        if (jS != -1) {
            return jS;
        }
        long j = this.f;
        this.f = 1 + j;
        if (this.j == null) {
            this.p = obj;
            this.q = j;
        }
        return j;
    }

    private long S(Object obj) {
        for (int i = 0; i < this.r.size(); i++) {
            l1 l1Var = this.r.get(i);
            if (l1Var.b.equals(obj)) {
                return l1Var.h.a.d;
            }
        }
        return -1L;
    }

    private int U(e6.d0 d0Var) {
        e6.d0 d0Var2;
        l1 l1VarK = this.j;
        if (l1VarK == null) {
            return 0;
        }
        int iB = d0Var.b(l1VarK.b);
        while (true) {
            d0Var2 = d0Var;
            iB = d0Var2.d(iB, this.a, this.b, this.g, this.h);
            while (((l1) com.google.common.base.s.s(l1VarK)).k() != null && !l1VarK.h.h) {
                l1VarK = l1VarK.k();
            }
            l1 l1VarK2 = l1VarK.k();
            if (iB == -1 || l1VarK2 == null || d0Var2.b(l1VarK2.b) != iB) {
                break;
            }
            l1VarK = l1VarK2;
            d0Var = d0Var2;
        }
        int iN = N(l1VarK);
        l1VarK.h = z(d0Var2, l1VarK.h);
        return iN;
    }

    static boolean e(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    private boolean f(m1 m1Var, m1 m1Var2) {
        return m1Var.b == m1Var2.b && m1Var.a.equals(m1Var2.a);
    }

    private Pair<Object, Long> i(e6.d0 d0Var, Object obj, long j) {
        int iE = d0Var.e(d0Var.h(obj, this.a).c, this.g, this.h);
        if (iE != -1) {
            return d0Var.k(this.b, this.a, iE, -9223372036854775807L, j);
        }
        return null;
    }

    private m1 j(e2 e2Var) {
        return o(e2Var.a, e2Var.b, e2Var.c, e2Var.s);
    }

    private m1 k(e6.d0 d0Var, l1 l1Var, long j) {
        Object obj;
        long j2;
        m1 m1Var = l1Var.h;
        int iD = d0Var.d(d0Var.b(m1Var.a.a), this.a, this.b, this.g, this.h);
        if (iD == -1) {
            return null;
        }
        int i = d0Var.g(iD, this.a, true).c;
        Object objS = com.google.common.base.s.s(this.a.b);
        long j3 = m1Var.a.d;
        long j4 = 0;
        if (d0Var.n(i, this.b).n == iD) {
            Pair<Object, Long> pairK = d0Var.k(this.b, this.a, i, -9223372036854775807L, Math.max(0L, j));
            if (pairK == null) {
                return null;
            }
            Object obj2 = pairK.first;
            long jLongValue = ((Long) pairK.second).longValue();
            l1 l1VarK = l1Var.k();
            if (l1VarK == null || !l1VarK.b.equals(obj2)) {
                long jS = S(obj2);
                if (jS == -1) {
                    jS = this.f;
                    this.f = 1 + jS;
                }
                j3 = jS;
            } else {
                j3 = l1VarK.h.a.d;
            }
            obj = obj2;
            j2 = jLongValue;
            j4 = -9223372036854775807L;
        } else {
            obj = objS;
            j2 = 0;
        }
        b7.d0.b bVarP = P(d0Var, obj, j2, j3, this.b, this.a);
        if (j4 != -9223372036854775807L && m1Var.c != -9223372036854775807L) {
            boolean zA = A(m1Var.a.a, d0Var);
            if (bVarP.b() && zA) {
                j4 = m1Var.c;
            } else if (zA) {
                j2 = m1Var.c;
            }
        }
        return o(d0Var, bVarP, j4, j2);
    }

    private m1 l(e6.d0 d0Var, l1 l1Var, long j) {
        m1 m1Var = l1Var.h;
        long jM = (l1Var.m() + m1Var.e) - j;
        return m1Var.h ? k(d0Var, l1Var, jM) : m(d0Var, l1Var, jM);
    }

    private m1 m(e6.d0 d0Var, l1 l1Var, long j) {
        m1 m1Var = l1Var.h;
        b7.d0.b bVar = m1Var.a;
        d0Var.h(bVar.a, this.a);
        boolean z = m1Var.g;
        if (!bVar.b()) {
            int i = bVar.e;
            if (i != -1 && this.a.r(i)) {
                return k(d0Var, l1Var, j);
            }
            int iL = this.a.l(bVar.e);
            boolean z2 = this.a.s(bVar.e) && this.a.h(bVar.e, iL) == 3;
            if (iL == this.a.a(bVar.e) || z2) {
                return q(d0Var, bVar.a, s(d0Var, bVar.a, bVar.e), m1Var.e, bVar.d, false);
            }
            return p(d0Var, bVar.a, bVar.e, iL, m1Var.e, bVar.d, z);
        }
        int i2 = bVar.b;
        int iA = this.a.a(i2);
        if (iA == -1) {
            return null;
        }
        int iM = this.a.m(i2, bVar.c);
        if (iM < iA) {
            return p(d0Var, bVar.a, i2, iM, m1Var.c, bVar.d, z);
        }
        long jLongValue = m1Var.c;
        if (jLongValue == -9223372036854775807L) {
            e6.d0.c cVar = this.b;
            e6.d0.b bVar2 = this.a;
            Pair<Object, Long> pairK = d0Var.k(cVar, bVar2, bVar2.c, -9223372036854775807L, Math.max(0L, j));
            if (pairK == null) {
                return null;
            }
            jLongValue = ((Long) pairK.second).longValue();
        }
        return q(d0Var, bVar.a, Math.max(s(d0Var, bVar.a, bVar.b), jLongValue), m1Var.c, bVar.d, z);
    }

    private m1 o(e6.d0 d0Var, b7.d0.b bVar, long j, long j2) {
        d0Var.h(bVar.a, this.a);
        return bVar.b() ? p(d0Var, bVar.a, bVar.b, bVar.c, j, bVar.d, false) : q(d0Var, bVar.a, j2, j, bVar.d, false);
    }

    private m1 p(e6.d0 d0Var, Object obj, int i, int i2, long j, long j2, boolean z) {
        b7.d0.b bVar = new b7.d0.b(obj, i, i2, j2);
        long jB = d0Var.h(bVar.a, this.a).b(bVar.b, bVar.c);
        long jG = i2 == this.a.l(i) ? this.a.g() : 0L;
        boolean zS = this.a.s(bVar.b);
        if (jB != -9223372036854775807L && jG >= jB) {
            jG = Math.max(0L, jB - 1);
        }
        return new m1(bVar, jG, j, -9223372036854775807L, jB, z, zS, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    private m1 q(e6.d0 d0Var, Object obj, long j, long j2, long j3, boolean z) {
        boolean z2;
        long j4;
        long jF;
        long j5;
        long jMax;
        d0Var.h(obj, this.a);
        int iD = this.a.d(j);
        int i = 1;
        if (iD == -1) {
            if (this.a.c() > 0) {
                e6.d0.b bVar = this.a;
                if (bVar.s(bVar.p())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        } else if (this.a.s(iD)) {
            long jF2 = this.a.f(iD);
            e6.d0.b bVar2 = this.a;
            if (jF2 == bVar2.d && bVar2.q(iD)) {
                z2 = true;
                iD = -1;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        b7.d0.b bVar3 = new b7.d0.b(obj, j3, iD);
        boolean zC = C(bVar3);
        boolean zE = E(d0Var, bVar3);
        boolean zD = D(d0Var, bVar3, zC);
        boolean z3 = (iD == -1 || !this.a.s(iD) || this.a.r(iD)) ? false : true;
        boolean z4 = iD != -1 && this.a.r(iD) && this.a.s(iD);
        if (iD == -1 || z4) {
            if (z2) {
                jF = this.a.d;
            } else {
                j4 = -9223372036854775807L;
            }
            if (j4 != -9223372036854775807L || j4 == Long.MIN_VALUE) {
                j5 = this.a.d;
            } else {
                j5 = j4;
            }
            if (j5 != -9223372036854775807L || j < j5) {
                jMax = j;
            } else {
                if (!zD && z2) {
                    i = 0;
                }
                jMax = Math.max(0L, j5 - ((long) i));
            }
            return new m1(bVar3, jMax, j2, j4, j5, z, z3, zC, zE, zD);
        }
        jF = this.a.f(iD);
        j4 = jF;
        if (j4 != -9223372036854775807L) {
            j5 = this.a.d;
        } else {
            j5 = this.a.d;
        }
        if (j5 != -9223372036854775807L) {
            jMax = j;
        } else {
            jMax = j;
        }
        return new m1(bVar3, jMax, j2, j4, j5, z, z3, zC, zE, zD);
    }

    private m1 r(e6.d0 d0Var, Object obj, long j, long j2) {
        b7.d0.b bVarP = P(d0Var, obj, j, j2, this.b, this.a);
        return bVarP.b() ? p(d0Var, bVarP.a, bVarP.b, bVarP.c, j, bVarP.d, false) : q(d0Var, bVarP.a, j, -9223372036854775807L, bVarP.d, false);
    }

    private long s(e6.d0 d0Var, Object obj, int i) {
        d0Var.h(obj, this.a);
        long jF = this.a.f(i);
        return jF == Long.MIN_VALUE ? this.a.d : jF + this.a.i(i);
    }

    public void B(e6.d0 d0Var) {
        l1 l1Var;
        o1 o1Var;
        if (this.i.a == -9223372036854775807L || (l1Var = this.m) == null) {
            M();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair<Object, Long> pairI = i(d0Var, l1Var.h.a.a, 0L);
        if (pairI == null || d0Var.n(d0Var.h(pairI.first, this.a).c, this.b).f()) {
            o1Var = this;
        } else {
            long jS = S(pairI.first);
            if (jS == -1) {
                jS = this.f;
                this.f = 1 + jS;
            }
            o1Var = this;
            m1 m1VarR = o1Var.r(d0Var, pairI.first, ((Long) pairI.second).longValue(), jS);
            l1 l1VarO = o1Var.O(m1VarR);
            if (l1VarO == null) {
                l1VarO = o1Var.e.a(m1VarR, (l1Var.m() + l1Var.h.e) - m1VarR.b);
            }
            arrayList.add(l1VarO);
        }
        o1Var.L(arrayList);
    }

    public boolean F(b7.c0 c0Var) {
        l1 l1Var = this.m;
        return l1Var != null && l1Var.a == c0Var;
    }

    public boolean G(b7.c0 c0Var) {
        l1 l1Var = this.n;
        return l1Var != null && l1Var.a == c0Var;
    }

    public void I() {
        l1 l1Var = this.n;
        if (l1Var == null || l1Var.t()) {
            this.n = null;
            for (int i = 0; i < this.r.size(); i++) {
                l1 l1Var2 = this.r.get(i);
                if (!l1Var2.t()) {
                    this.n = l1Var2;
                    return;
                }
            }
        }
    }

    public void K(long j) {
        l1 l1Var = this.m;
        if (l1Var != null) {
            l1Var.w(j);
        }
    }

    public void M() {
        if (this.r.isEmpty()) {
            return;
        }
        L(new ArrayList());
    }

    public int N(l1 l1Var) {
        com.google.common.base.s.s(l1Var);
        int i = 0;
        if (l1Var.equals(this.m)) {
            return 0;
        }
        this.m = l1Var;
        while (l1Var.k() != null) {
            l1Var = (l1) com.google.common.base.s.s(l1Var.k());
            if (l1Var == this.k) {
                l1 l1Var2 = this.j;
                this.k = l1Var2;
                this.l = l1Var2;
                i = 3;
            }
            if (l1Var == this.l) {
                this.l = this.k;
                i |= 2;
            }
            l1Var.x();
            this.o--;
        }
        ((l1) com.google.common.base.s.s(this.m)).A(null);
        J();
        return i;
    }

    public b7.d0.b Q(e6.d0 d0Var, Object obj, long j) {
        long jR = R(d0Var, obj);
        d0Var.h(obj, this.a);
        d0Var.n(this.a.c, this.b);
        boolean z = false;
        for (int iB = d0Var.b(obj); iB >= this.b.n; iB--) {
            d0Var.g(iB, this.a, true);
            boolean z2 = this.a.c() > 0;
            z |= z2;
            e6.d0.b bVar = this.a;
            if (bVar.e(bVar.d) != -1) {
                obj = com.google.common.base.s.s(this.a.b);
            }
            if (z && (!z2 || this.a.d != 0)) {
                break;
            }
        }
        return P(d0Var, obj, j, jR, this.b, this.a);
    }

    public boolean T() {
        l1 l1Var = this.m;
        if (l1Var != null) {
            return !l1Var.h.j && l1Var.s() && this.m.h.e != -9223372036854775807L && this.o < 100;
        }
        return true;
    }

    public void V(e6.d0 d0Var, ExoPlayer.c cVar) {
        this.i = cVar;
        B(d0Var);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    public int W(e6.d0 d0Var, long j, long j2, long j3) {
        m1 m1VarZ;
        boolean z;
        l1 l1VarK = this.j;
        l1 l1Var = null;
        while (l1VarK != null) {
            m1 m1Var = l1VarK.h;
            if (l1Var == null) {
                m1VarZ = z(d0Var, m1Var);
            } else {
                m1 m1VarL = l(d0Var, l1Var, j);
                if (m1VarL == null || !f(m1Var, m1VarL)) {
                    return N(l1Var);
                }
                m1VarZ = m1VarL;
            }
            l1VarK.h = m1VarZ.a(m1Var.c);
            if (m1Var.e != m1VarZ.e) {
                l1VarK.E();
                long j4 = m1VarZ.e;
                long jD = j4 == -9223372036854775807L ? Long.MAX_VALUE : l1VarK.D(j4);
                boolean z2 = l1VarK == this.k && !l1VarK.h.g && (j2 == Long.MIN_VALUE || j2 >= jD);
                boolean z3 = l1VarK == this.l && (j3 == Long.MIN_VALUE || j3 >= jD);
                int iN = N(l1VarK);
                if (iN != 0) {
                    return iN;
                }
                long j5 = m1Var.e;
                if (j5 == -9223372036854775807L && m1Var.d == Long.MIN_VALUE) {
                    long j10 = m1VarZ.d;
                    if (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                int i = (!z2 || (j5 == -9223372036854775807L && !z)) ? 0 : 1;
                return z3 ? i | 2 : i;
            }
            l1Var = l1VarK;
            l1VarK = l1VarK.k();
        }
        return 0;
    }

    public int X(e6.d0 d0Var, int i) {
        this.g = i;
        return U(d0Var);
    }

    public int Y(e6.d0 d0Var, boolean z) {
        this.h = z;
        return U(d0Var);
    }

    public l1 b() {
        l1 l1Var = this.j;
        if (l1Var == null) {
            return null;
        }
        if (l1Var == this.k) {
            this.k = l1Var.k();
        }
        l1 l1Var2 = this.j;
        if (l1Var2 == this.l) {
            this.l = l1Var2.k();
        }
        this.j.x();
        int i = this.o - 1;
        this.o = i;
        if (i == 0) {
            this.m = null;
            l1 l1Var3 = this.j;
            this.p = l1Var3.b;
            this.q = l1Var3.h.a.d;
        }
        this.j = this.j.k();
        J();
        return this.j;
    }

    public l1 c() {
        this.l = ((l1) com.google.common.base.s.s(this.l)).k();
        J();
        return (l1) com.google.common.base.s.s(this.l);
    }

    public l1 d() {
        l1 l1Var = this.l;
        l1 l1Var2 = this.k;
        if (l1Var == l1Var2) {
            this.l = ((l1) com.google.common.base.s.s(l1Var2)).k();
        }
        this.k = ((l1) com.google.common.base.s.s(this.k)).k();
        J();
        return (l1) com.google.common.base.s.s(this.k);
    }

    public void g() {
        if (this.o == 0) {
            return;
        }
        l1 l1VarK = (l1) com.google.common.base.s.s(this.j);
        this.p = l1VarK.b;
        this.q = l1VarK.h.a.d;
        while (l1VarK != null) {
            l1VarK.x();
            l1VarK = l1VarK.k();
        }
        this.j = null;
        this.m = null;
        this.k = null;
        this.l = null;
        this.o = 0;
        J();
    }

    public l1 h(m1 m1Var) {
        l1 l1Var = this.m;
        long jM = l1Var == null ? 1000000000000L : (l1Var.m() + this.m.h.e) - m1Var.b;
        l1 l1VarO = O(m1Var);
        if (l1VarO == null) {
            l1VarO = this.e.a(m1Var, jM);
        } else {
            l1VarO.h = m1Var;
            l1VarO.B(jM);
        }
        l1 l1Var2 = this.m;
        if (l1Var2 != null) {
            l1Var2.A(l1VarO);
        } else {
            this.j = l1VarO;
            this.k = l1VarO;
            this.l = l1VarO;
        }
        this.p = null;
        this.m = l1VarO;
        this.o++;
        J();
        return l1VarO;
    }

    public l1 n() {
        return this.m;
    }

    public m1 t(long j, e2 e2Var) {
        l1 l1Var = this.m;
        return l1Var == null ? j(e2Var) : l(e2Var.a, l1Var, j);
    }

    public l1 u() {
        return this.j;
    }

    public l1 v(b7.c0 c0Var) {
        for (int i = 0; i < this.r.size(); i++) {
            l1 l1Var = this.r.get(i);
            if (l1Var.a == c0Var) {
                return l1Var;
            }
        }
        return null;
    }

    public l1 w() {
        return this.n;
    }

    public l1 x() {
        return this.l;
    }

    public l1 y() {
        return this.k;
    }

    public m1 z(e6.d0 d0Var, m1 m1Var) {
        long jK;
        boolean zS;
        int i;
        b7.d0.b bVar = m1Var.a;
        boolean zC = C(bVar);
        boolean zE = E(d0Var, bVar);
        boolean zD = D(d0Var, bVar, zC);
        d0Var.h(m1Var.a.a, this.a);
        long jF = (bVar.b() || (i = bVar.e) == -1) ? -9223372036854775807L : this.a.f(i);
        if (bVar.b()) {
            jK = this.a.b(bVar.b, bVar.c);
        } else {
            jK = (jF == -9223372036854775807L || jF == Long.MIN_VALUE) ? this.a.k() : jF;
        }
        if (bVar.b()) {
            zS = this.a.s(bVar.b);
        } else {
            int i2 = bVar.e;
            zS = i2 != -1 && this.a.s(i2);
        }
        return new m1(bVar, m1Var.b, m1Var.c, jF, jK, m1Var.f, zS, zC, zE, zD);
    }
}
