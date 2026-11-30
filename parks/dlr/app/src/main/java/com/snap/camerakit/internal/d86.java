package com.snap.camerakit.internal;

import android.util.Pair;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d86 extends ms3 {
    public final ln j;
    public final boolean k;
    public final di2 l;
    public final dy1 m;
    public eo5 n;
    public ge5 o;
    public boolean p;
    public boolean q;
    public boolean r;

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    public d86(ln lnVar, boolean z) {
        boolean z2;
        this.j = lnVar;
        if (z) {
            lnVar.getClass();
            if (lnVar instanceof p13) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        this.k = z2;
        this.l = new di2();
        this.m = new dy1();
        ps2 ps2VarJ = lnVar.j();
        if (ps2VarJ == null) {
            this.n = new eo5(new jy5(lnVar.l()), di2.p, eo5.e);
        } else {
            this.n = new eo5(ps2VarJ, null, null);
            this.r = true;
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public final void e(kz1 kz1Var) {
        ge5 ge5Var = (ge5) kz1Var;
        if (ge5Var.e != null) {
            ln lnVar = ge5Var.d;
            lnVar.getClass();
            lnVar.e(ge5Var.e);
        }
        if (kz1Var == this.o) {
            this.o = null;
        }
    }

    @Override // com.snap.camerakit.internal.ln
    public final void f(il4 il4Var) {
        this.i = il4Var;
        this.h = up3.i(null);
        if (this.k) {
            return;
        }
        this.p = true;
        p(this.j);
    }

    @Override // com.snap.camerakit.internal.ln
    public final jv4 l() {
        return this.j.l();
    }

    @Override // com.snap.camerakit.internal.ms3, com.snap.camerakit.internal.ln
    public final void m() {
    }

    @Override // com.snap.camerakit.internal.ms3, com.snap.camerakit.internal.ln
    public final void n() {
        this.q = false;
        this.p = false;
        super.n();
    }

    @Override // com.snap.camerakit.internal.ms3
    public final i6 o(i6 i6Var) {
        Object obj = i6Var.a;
        Object obj2 = this.n.d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = eo5.e;
        }
        return i6Var.b(obj);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1 A[LOOP:0: B:34:0x00db->B:36:0x00e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:43:0x0111  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // com.snap.camerakit.internal.ms3
    public final void r(Object obj, ps2 ps2Var) {
        long j;
        eo5 eo5Var;
        i6 i6VarB;
        eo5 eo5Var2;
        eo5 eo5Var3;
        Iterator it;
        ge5 ge5Var;
        long j2;
        long j3;
        kz1 kz1VarA;
        if (this.q) {
            eo5 eo5Var4 = this.n;
            this.n = new eo5(ps2Var, eo5Var4.c, eo5Var4.d);
            ge5 ge5Var2 = this.o;
            if (ge5Var2 != null) {
                s(ge5Var2.g);
            }
        } else {
            if (!ps2Var.o()) {
                ps2Var.j(0, this.l, 0L);
                di2 di2Var = this.l;
                long j4 = di2Var.k;
                Object obj2 = di2Var.a;
                ge5 ge5Var3 = this.o;
                if (ge5Var3 != null) {
                    long j5 = ge5Var3.b;
                    eo5 eo5Var5 = this.n;
                    Object obj3 = ge5Var3.a.a;
                    eo5Var5.h(eo5Var5.d(obj3), this.m, true);
                    long j6 = this.m.e + j5;
                    if (j6 != this.n.j(0, this.l, 0L).k) {
                        j = j6;
                    } else {
                        j = j4;
                    }
                } else {
                    j = j4;
                }
                Pair pairF = ps2Var.f(this.l, this.m, 0, j);
                Object obj4 = pairF.first;
                long jLongValue = ((Long) pairF.second).longValue();
                if (this.r) {
                    eo5 eo5Var6 = this.n;
                    eo5Var = new eo5(ps2Var, eo5Var6.c, eo5Var6.d);
                } else {
                    eo5Var = new eo5(ps2Var, obj2, obj4);
                }
                this.n = eo5Var;
                ge5 ge5Var4 = this.o;
                if (ge5Var4 != null) {
                    s(jLongValue);
                    i6 i6Var = ge5Var4.a;
                    Object obj5 = i6Var.a;
                    if (this.n.d != null && obj5.equals(eo5.e)) {
                        obj5 = this.n.d;
                    }
                    i6VarB = i6Var.b(obj5);
                }
                this.r = true;
                this.q = true;
                eo5Var3 = this.n;
                this.f = eo5Var3;
                it = this.a.iterator();
                while (it.hasNext()) {
                    ((kg) it.next()).a(this, eo5Var3);
                }
                if (i6VarB != null) {
                    ge5Var = this.o;
                    ge5Var.getClass();
                    j2 = ge5Var.b;
                    j3 = ge5Var.g;
                    if (j3 != -9223372036854775807L) {
                        j2 = j3;
                    }
                    ln lnVar = ge5Var.d;
                    lnVar.getClass();
                    kz1VarA = lnVar.a(i6VarB, ge5Var.c, j2);
                    ge5Var.e = kz1VarA;
                    if (ge5Var.f != null) {
                        kz1VarA.d(ge5Var, j2);
                    }
                }
            }
            if (this.r) {
                eo5 eo5Var7 = this.n;
                eo5Var2 = new eo5(ps2Var, eo5Var7.c, eo5Var7.d);
            } else {
                eo5Var2 = new eo5(ps2Var, di2.p, eo5.e);
            }
            this.n = eo5Var2;
        }
        i6VarB = null;
        this.r = true;
        this.q = true;
        eo5Var3 = this.n;
        this.f = eo5Var3;
        it = this.a.iterator();
        while (it.hasNext()) {
            ((kg) it.next()).a(this, eo5Var3);
        }
        if (i6VarB != null) {
            ge5Var = this.o;
            ge5Var.getClass();
            j2 = ge5Var.b;
            j3 = ge5Var.g;
            if (j3 != -9223372036854775807L) {
                j2 = j3;
            }
            ln lnVar2 = ge5Var.d;
            lnVar2.getClass();
            kz1VarA = lnVar2.a(i6VarB, ge5Var.c, j2);
            ge5Var.e = kz1VarA;
            if (ge5Var.f != null) {
                kz1VarA.d(ge5Var, j2);
            }
        }
    }

    public final void s(long j) {
        ge5 ge5Var = this.o;
        int iD = this.n.d(ge5Var.a.a);
        if (iD == -1) {
            return;
        }
        long j2 = this.n.h(iD, this.m, false).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        ge5Var.g = j;
    }

    @Override // com.snap.camerakit.internal.ln
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final ge5 a(i6 i6Var, si3 si3Var, long j) {
        ge5 ge5Var = new ge5(i6Var, si3Var, j);
        ln lnVar = this.j;
        if (ge5Var.d != null) {
            throw new IllegalStateException();
        }
        ge5Var.d = lnVar;
        if (this.q) {
            Object obj = i6Var.a;
            if (this.n.d != null && obj.equals(eo5.e)) {
                obj = this.n.d;
            }
            i6 i6VarB = i6Var.b(obj);
            long j2 = ge5Var.g;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            ln lnVar2 = ge5Var.d;
            lnVar2.getClass();
            kz1 kz1VarA = lnVar2.a(i6VarB, si3Var, j);
            ge5Var.e = kz1VarA;
            if (ge5Var.f != null) {
                kz1VarA.d(ge5Var, j);
                return ge5Var;
            }
        } else {
            this.o = ge5Var;
            if (!this.p) {
                this.p = true;
                p(lnVar);
            }
        }
        return ge5Var;
    }
}
