package com.snap.camerakit.internal;

import android.os.Handler;
import android.util.Pair;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t33 {
    public final dy1 a = new dy1();
    public final di2 b = new di2();
    public final rf4 c;
    public final Handler d;
    public long e;
    public int f;
    public boolean g;
    public m92 h;
    public m92 i;
    public m92 j;
    public int k;
    public Object l;
    public long m;

    public t33(Handler handler, rf4 rf4Var) {
        this.c = rf4Var;
        this.d = handler;
    }

    public static i6 b(ps2 ps2Var, Object obj, long j, long j2, dy1 dy1Var) {
        ps2Var.i(obj, dy1Var);
        h91 h91Var = dy1Var.g;
        long j3 = dy1Var.d;
        int i = h91Var.a - 1;
        while (i >= 0 && j != Long.MIN_VALUE) {
            long j4 = h91Var.a(i).a;
            if (j4 != Long.MIN_VALUE) {
                if (j >= j4) {
                    break;
                }
                i--;
            } else {
                if (j3 != -9223372036854775807L && j >= j3) {
                    break;
                }
                i--;
            }
        }
        if (i < 0) {
            i = -1;
            break;
        }
        kz0 kz0VarA = h91Var.a(i);
        if (kz0VarA.b != -1) {
            int i2 = 0;
            while (true) {
                if (i2 >= kz0VarA.b) {
                    i = -1;
                    break;
                }
                int i3 = kz0VarA.d[i2];
                if (i3 == 0 || i3 == 1) {
                    break;
                }
                i2++;
            }
        }
        if (i == -1) {
            return new i6(obj, j2, dy1Var.b(j));
        }
        return new i6(obj, i, dy1Var.a(i), j2);
    }

    public final i6 a(ps2 ps2Var, Object obj, long j) {
        long j2;
        int iD;
        int i = ps2Var.i(obj, this.a).c;
        Object obj2 = this.l;
        if (obj2 == null || (iD = ps2Var.d(obj2)) == -1 || ps2Var.h(iD, this.a, false).c != i) {
            for (m92 m92Var = this.h; m92Var != null; m92Var = m92Var.l) {
                if (m92Var.b.equals(obj)) {
                    j2 = m92Var.f.a.d;
                }
            }
            for (m92 m92Var2 = this.h; m92Var2 != null; m92Var2 = m92Var2.l) {
                int iD2 = ps2Var.d(m92Var2.b);
                if (iD2 != -1 && ps2Var.h(iD2, this.a, false).c == i) {
                    j2 = m92Var2.f.a.d;
                }
            }
            j2 = this.e;
            this.e = 1 + j2;
            if (this.h == null) {
                this.l = obj;
                this.m = j2;
            }
        } else {
            j2 = this.m;
        }
        return b(ps2Var, obj, j, j2, this.a);
    }

    public final m92 c() {
        m92 m92Var = this.h;
        if (m92Var == null) {
            return null;
        }
        if (m92Var == this.i) {
            this.i = m92Var.l;
        }
        m92Var.c();
        int i = this.k - 1;
        this.k = i;
        if (i == 0) {
            this.j = null;
            m92 m92Var2 = this.h;
            this.l = m92Var2.b;
            this.m = m92Var2.f.a.d;
        }
        this.h = this.h.l;
        n();
        return this.h;
    }

    public final vt2 d(ps2 ps2Var, m92 m92Var, long j) {
        ps2 ps2Var2;
        Object obj;
        long j2;
        long j3;
        vt2 vt2Var = m92Var.f;
        long j4 = (m92Var.o + vt2Var.e) - j;
        if (vt2Var.g) {
            long j5 = 0;
            int iC = ps2Var.c(ps2Var.d(vt2Var.a.a), this.a, this.b, this.f, this.g);
            if (iC == -1) {
                return null;
            }
            int i = ps2Var.h(iC, this.a, true).c;
            Object obj2 = this.a.b;
            long j6 = vt2Var.a.d;
            if (ps2Var.j(i, this.b, 0L).m == iC) {
                Pair pairG = ps2Var.g(this.b, this.a, i, -9223372036854775807L, Math.max(0L, j4));
                if (pairG == null) {
                    return null;
                }
                Object obj3 = pairG.first;
                long jLongValue = ((Long) pairG.second).longValue();
                m92 m92Var2 = m92Var.l;
                if (m92Var2 == null || !m92Var2.b.equals(obj3)) {
                    j3 = this.e;
                    this.e = 1 + j3;
                } else {
                    j3 = m92Var2.f.a.d;
                }
                j6 = j3;
                obj = obj3;
                j2 = jLongValue;
                j5 = -9223372036854775807L;
            } else {
                obj = obj2;
                j2 = 0;
            }
            i6 i6VarB = b(ps2Var, obj, j2, j6, this.a);
            ps2Var.i(i6VarB.a, this.a);
            if (i6VarB.a()) {
                return f(ps2Var, i6VarB.a, i6VarB.b, i6VarB.c, j5, i6VarB.d);
            }
            return g(ps2Var, i6VarB.a, j2, j5, i6VarB.d);
        }
        i6 i6Var = vt2Var.a;
        ps2Var.i(i6Var.a, this.a);
        if (!i6Var.a()) {
            int iA = this.a.a(i6Var.e);
            if (iA != this.a.g.a(i6Var.e).b) {
                return f(ps2Var, i6Var.a, i6Var.e, iA, vt2Var.e, i6Var.d);
            }
            Object obj4 = i6Var.a;
            int i2 = i6Var.e;
            ps2Var.i(obj4, this.a);
            long j7 = this.a.g.a(i2).a;
            return g(ps2Var, i6Var.a, j7 == Long.MIN_VALUE ? this.a.d : this.a.g.a(i2).f + j7, vt2Var.e, i6Var.d);
        }
        int i3 = i6Var.b;
        int i4 = this.a.g.a(i3).b;
        if (i4 == -1) {
            return null;
        }
        int iA2 = this.a.g.a(i3).a(i6Var.c);
        if (iA2 < i4) {
            return f(ps2Var, i6Var.a, i3, iA2, vt2Var.c, i6Var.d);
        }
        long jLongValue2 = vt2Var.c;
        if (jLongValue2 == -9223372036854775807L) {
            di2 di2Var = this.b;
            dy1 dy1Var = this.a;
            ps2Var2 = ps2Var;
            Pair pairG2 = ps2Var2.g(di2Var, dy1Var, dy1Var.c, -9223372036854775807L, Math.max(0L, j4));
            if (pairG2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairG2.second).longValue();
        } else {
            ps2Var2 = ps2Var;
        }
        Object obj5 = i6Var.a;
        int i5 = i6Var.b;
        ps2Var2.i(obj5, this.a);
        long j8 = this.a.g.a(i5).a;
        return g(ps2Var2, i6Var.a, Math.max(j8 == Long.MIN_VALUE ? this.a.d : this.a.g.a(i5).f + j8, jLongValue2), vt2Var.c, i6Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    public final vt2 e(ps2 ps2Var, vt2 vt2Var) {
        boolean z;
        long jC;
        boolean z2;
        int i;
        i6 i6Var = vt2Var.a;
        boolean z3 = false;
        boolean z4 = !i6Var.a() && i6Var.e == -1;
        if (i6Var.a() || i6Var.e != -1) {
            z = false;
        } else {
            if (ps2Var.j(ps2Var.i(i6Var.a, this.a).c, this.b, 0L).n == ps2Var.d(i6Var.a)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean zL = l(ps2Var, i6Var, z4);
        ps2Var.i(vt2Var.a.a, this.a);
        long j = (i6Var.a() || (i = i6Var.e) == -1) ? -9223372036854775807L : this.a.g.a(i).a;
        if (i6Var.a()) {
            jC = this.a.c(i6Var.b, i6Var.c);
        } else {
            jC = (j == -9223372036854775807L || j == Long.MIN_VALUE) ? this.a.d : j;
        }
        if (!i6Var.a()) {
            int i2 = i6Var.e;
            if (i2 != -1 && this.a.g.a(i2).g) {
                z2 = true;
            }
            return new vt2(i6Var, vt2Var.b, vt2Var.c, j, jC, z2, z4, z, zL);
        }
        z3 = this.a.g.a(i6Var.b).g;
        z2 = z3;
        return new vt2(i6Var, vt2Var.b, vt2Var.c, j, jC, z2, z4, z, zL);
    }

    public final vt2 f(ps2 ps2Var, Object obj, int i, int i2, long j, long j2) {
        i6 i6Var = new i6(obj, i, i2, j2);
        long jC = ps2Var.i(obj, this.a).c(i, i2);
        long jMax = i2 == this.a.a(i) ? this.a.g.b : 0L;
        boolean z = this.a.g.a(i).g;
        if (jC != -9223372036854775807L && jMax >= jC) {
            jMax = Math.max(0L, jC - 1);
        }
        return new vt2(i6Var, jMax, j, -9223372036854775807L, jC, z, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004b  */
    public final vt2 g(ps2 ps2Var, Object obj, long j, long j2, long j3) {
        boolean z;
        ps2Var.i(obj, this.a);
        int iB = this.a.b(j);
        i6 i6Var = new i6(obj, j3, iB);
        boolean z2 = !i6Var.a() && iB == -1;
        if (i6Var.a() || iB != -1) {
            z = false;
        } else {
            if (ps2Var.j(ps2Var.i(obj, this.a).c, this.b, 0L).n == ps2Var.d(obj)) {
                z = true;
            } else {
                z = false;
            }
        }
        boolean zL = l(ps2Var, i6Var, z2);
        boolean z3 = iB != -1 && this.a.g.a(iB).g;
        long j4 = iB != -1 ? this.a.g.a(iB).a : -9223372036854775807L;
        long j5 = (j4 == -9223372036854775807L || j4 == Long.MIN_VALUE) ? this.a.d : j4;
        return new vt2(i6Var, (j5 == -9223372036854775807L || j < j5) ? j : Math.max(0L, j5 - 1), j2, j4, j5, z3, z2, z, zL);
    }

    public final void h(na2 na2Var, i6 i6Var) {
        rf4 rf4Var = this.c;
        if5 if5VarF = na2Var.f();
        n34 n34Var = rf4Var.d;
        zx zxVar = rf4Var.g;
        zxVar.getClass();
        n34Var.getClass();
        n34Var.b = u43.g(if5VarF);
        if (!if5VarF.isEmpty()) {
            gt0.c(0, if5VarF.d);
            n34Var.e = (i6) if5VarF.c[0];
            i6Var.getClass();
            n34Var.f = i6Var;
        }
        if (n34Var.d == null) {
            n34Var.d = n34.a(zxVar, n34Var.b, n34Var.e, n34Var.a);
        }
        n34Var.b(zxVar.h());
    }

    public final boolean i(m92 m92Var) {
        if (m92Var == null) {
            throw new IllegalStateException();
        }
        int i = 0;
        if (m92Var.equals(this.j)) {
            return false;
        }
        this.j = m92Var;
        boolean z = false;
        while (true) {
            m92Var = m92Var.l;
            if (m92Var == null) {
                break;
            }
            if (m92Var == this.i) {
                this.i = this.h;
                z = true;
            }
            m92Var.c();
            this.k--;
        }
        m92 m92Var2 = this.j;
        if (m92Var2.l != null) {
            m92Var2.b();
            m92Var2.l = null;
            while (true) {
                so5 so5Var = m92Var2.n;
                if (i >= so5Var.a) {
                    break;
                }
                so5Var.a(i);
                ji0 ji0Var = m92Var2.n.c[i];
                i++;
            }
        }
        n();
        return z;
    }

    public final boolean j(ps2 ps2Var) {
        ps2 ps2Var2;
        m92 m92Var;
        m92 m92Var2 = this.h;
        if (m92Var2 == null) {
            return true;
        }
        int iD = ps2Var.d(m92Var2.b);
        while (true) {
            ps2Var2 = ps2Var;
            iD = ps2Var2.c(iD, this.a, this.b, this.f, this.g);
            while (true) {
                m92Var = m92Var2.l;
                if (m92Var == null || m92Var2.f.g) {
                    break;
                }
                m92Var2 = m92Var;
            }
            if (iD == -1 || m92Var == null || ps2Var2.d(m92Var.b) != iD) {
                break;
            }
            m92Var2 = m92Var;
            ps2Var = ps2Var2;
        }
        boolean zI = i(m92Var2);
        m92Var2.f = e(ps2Var2, m92Var2.f);
        return !zI;
    }

    public final boolean k(ps2 ps2Var, long j, long j2) {
        vt2 vt2VarE;
        m92 m92Var = this.h;
        m92 m92Var2 = null;
        while (m92Var != null) {
            vt2 vt2Var = m92Var.f;
            if (m92Var2 == null) {
                vt2VarE = e(ps2Var, vt2Var);
            } else {
                vt2 vt2VarD = d(ps2Var, m92Var2, j);
                if (vt2VarD == null) {
                    return !i(m92Var2);
                }
                if (vt2Var.b != vt2VarD.b || !vt2Var.a.equals(vt2VarD.a)) {
                    return !i(m92Var2);
                }
                vt2VarE = vt2VarD;
            }
            long j3 = vt2Var.c;
            vt2 vt2Var2 = j3 == vt2VarE.c ? vt2VarE : new vt2(vt2VarE.a, vt2VarE.b, j3, vt2VarE.d, vt2VarE.e, vt2VarE.f, vt2VarE.g, vt2VarE.h, vt2VarE.i);
            m92Var.f = vt2Var2;
            long j4 = vt2Var.e;
            long j5 = vt2VarE.e;
            if (j4 != -9223372036854775807L && j4 != j5) {
                Object obj = m92Var.a;
                if (obj instanceof k26) {
                    long j6 = vt2Var2.d;
                    if (j6 == -9223372036854775807L) {
                        j6 = Long.MIN_VALUE;
                    }
                    ((k26) obj).e = j6;
                }
                boolean z = m92Var == this.i && !vt2Var2.f && (j2 == Long.MIN_VALUE || j2 >= ((j5 > (-9223372036854775807L) ? 1 : (j5 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LongCompanionObject.MAX_VALUE : m92Var.o + j5));
                if (i(m92Var) || z) {
                    return false;
                }
                return r4;
            }
            m92Var2 = m92Var;
            m92Var = m92Var.l;
        }
        return true;
    }

    public final boolean l(ps2 ps2Var, i6 i6Var, boolean z) {
        int iD = ps2Var.d(i6Var.a);
        return !ps2Var.j(ps2Var.h(iD, this.a, false).c, this.b, 0L).g && ps2Var.c(iD, this.a, this.b, this.f, this.g) == -1 && z;
    }

    public final void m() {
        if (this.k == 0) {
            return;
        }
        m92 m92Var = this.h;
        if (m92Var == null) {
            throw new IllegalStateException();
        }
        this.l = m92Var.b;
        this.m = m92Var.f.a.d;
        while (m92Var != null) {
            m92Var.c();
            m92Var = m92Var.l;
        }
        this.h = null;
        this.j = null;
        this.i = null;
        this.k = 0;
        n();
    }

    public final void n() {
        if (this.c != null) {
            mk2 mk2Var = u43.b;
            final na2 na2Var = new na2();
            for (m92 m92Var = this.h; m92Var != null; m92Var = m92Var.l) {
                na2Var.d(m92Var.f.a);
            }
            m92 m92Var2 = this.i;
            final i6 i6Var = m92Var2 == null ? null : m92Var2.f.a;
            this.d.post(new Runnable() { // from class: com.snap.camerakit.internal.s33
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h(na2Var, i6Var);
                }
            });
        }
    }
}
