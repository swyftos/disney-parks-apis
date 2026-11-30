package com.snap.camerakit.internal;

import java.io.IOException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bc3 implements tg3 {
    public final int a;
    public final /* synthetic */ a84 b;

    public bc3(a84 a84Var, int i) {
        this.b = a84Var;
        this.a = i;
    }

    @Override // com.snap.camerakit.internal.tg3
    public final void a() throws IOException {
        IOException iOException;
        a84 a84Var = this.b;
        m63 m63Var = a84Var.r[this.a];
        dg3 dg3Var = m63Var.i;
        if (dg3Var != null && dg3Var.e() == 1) {
            ln4 ln4VarA = m63Var.i.a();
            ln4VarA.getClass();
            throw ln4VarA;
        }
        o80 o80Var = a84Var.j;
        oa oaVar = a84Var.d;
        int i = a84Var.A;
        oaVar.getClass();
        int i2 = i == 7 ? 6 : 3;
        IOException iOException2 = o80Var.c;
        if (iOException2 != null) {
            throw iOException2;
        }
        jd jdVar = o80Var.b;
        if (jdVar != null && (iOException = jdVar.e) != null && jdVar.f > i2) {
            throw iOException;
        }
    }

    @Override // com.snap.camerakit.internal.tg3
    public final boolean isReady() {
        a84 a84Var = this.b;
        return !a84Var.C && a84Var.G == -9223372036854775807L && a84Var.r[this.a].k(a84Var.J);
    }

    @Override // com.snap.camerakit.internal.tg3
    public final int a(sr4 sr4Var, fs0 fs0Var, int i) {
        int i2;
        boolean z;
        a84 a84Var = this.b;
        int i3 = this.a;
        if (a84Var.C || a84Var.G != -9223372036854775807L) {
            return -3;
        }
        a84Var.h(i3);
        m63 m63Var = a84Var.r[i3];
        boolean z2 = a84Var.J;
        m63Var.getClass();
        boolean z3 = (i & 2) != 0;
        lm2 lm2Var = m63Var.b;
        synchronized (m63Var) {
            try {
                fs0Var.d = false;
                int i4 = m63Var.t;
                i2 = -5;
                if (i4 != m63Var.q) {
                    th4 th4Var = ((qw2) m63Var.c.b(m63Var.r + i4)).a;
                    if (!z3 && th4Var == m63Var.h) {
                        int iL = m63Var.l(m63Var.t);
                        dg3 dg3Var = m63Var.i;
                        if (dg3Var != null && dg3Var.e() != 4 && ((m63Var.n[iL] & 1073741824) != 0 || !m63Var.i.f())) {
                            fs0Var.d = true;
                            i2 = -3;
                            z = true;
                        } else {
                            int i5 = m63Var.n[iL];
                            fs0Var.a = i5;
                            long j = m63Var.o[iL];
                            fs0Var.e = j;
                            z = true;
                            if (j < m63Var.u) {
                                fs0Var.a = i5 | IntCompanionObject.MIN_VALUE;
                            }
                            lm2Var.a = m63Var.m[iL];
                            lm2Var.b = m63Var.l[iL];
                            lm2Var.c = m63Var.p[iL];
                            i2 = -4;
                        }
                    } else {
                        z = true;
                        m63Var.i(th4Var, sr4Var);
                    }
                } else {
                    z = true;
                    if (!z2 && !m63Var.x) {
                        th4 th4Var2 = m63Var.A;
                        if (th4Var2 == null || (!z3 && th4Var2 == m63Var.h)) {
                            i2 = -3;
                        } else {
                            m63Var.i(th4Var2, sr4Var);
                        }
                    } else {
                        fs0Var.a = 4;
                        i2 = -4;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !fs0Var.a(4)) {
            boolean z4 = (i & 1) != 0 ? z : false;
            if ((i & 4) == 0) {
                if (z4) {
                    gc2 gc2Var = m63Var.a;
                    gc2.d(gc2Var.d, fs0Var, m63Var.b, gc2Var.b);
                } else {
                    gc2 gc2Var2 = m63Var.a;
                    gc2Var2.d = gc2.d(gc2Var2.d, fs0Var, m63Var.b, gc2Var2.b);
                }
            }
            if (!z4) {
                m63Var.t++;
            }
        }
        if (i2 == -3) {
            a84Var.l(i3);
        }
        return i2;
    }

    @Override // com.snap.camerakit.internal.tg3
    public final int a(long j) {
        a84 a84Var = this.b;
        int i = this.a;
        int i2 = 0;
        if (a84Var.C || a84Var.G != -9223372036854775807L) {
            return 0;
        }
        a84Var.h(i);
        m63 m63Var = a84Var.r[i];
        boolean z = a84Var.J;
        synchronized (m63Var) {
            int iL = m63Var.l(m63Var.t);
            int i3 = m63Var.t;
            int i4 = m63Var.q;
            if (i3 != i4 && j >= m63Var.o[iL]) {
                if (j <= m63Var.w || !z) {
                    int iD = m63Var.d(j, true, iL, i4 - i3);
                    if (iD != -1) {
                        i2 = iD;
                    }
                } else {
                    i2 = i4 - i3;
                }
            }
        }
        m63Var.p(i2);
        if (i2 == 0) {
            a84Var.l(i);
        }
        return i2;
    }
}
