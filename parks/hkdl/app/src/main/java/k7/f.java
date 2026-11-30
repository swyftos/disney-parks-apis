package k7;

import a6.g;
import e7.u0;
import x5.w;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f extends e {
    private final e0 b;
    private final e0 c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;

    public f(u0 u0Var) {
        super(u0Var);
        this.b = new e0(g.a);
        this.c = new e0(4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [k7.e$a] */
    @Override // k7.e
    protected boolean b(e0 e0Var) throws w {
        int iQ = e0Var.Q();
        int i = (iQ >> 4) & 15;
        int i2 = iQ & 15;
        if (i2 == 7) {
            this.g = i;
            return i != 5;
        }
        throw new e.a("Video format not supported: " + i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // k7.e
    protected boolean c(e0 e0Var, long j) throws w {
        int iQ = e0Var.Q();
        long jA = j + (((long) e0Var.A()) * 1000);
        if (iQ == 0 && !this.e) {
            e0 e0Var2 = new e0(new byte[e0Var.a()]);
            e0Var.u(e0Var2.f(), 0, e0Var.a());
            e7.d dVarB = e7.d.b(e0Var2);
            this.d = dVarB.b;
            this.a.g(new androidx.media3.common.a.b().W("video/x-flv").y0("video/avc").U(dVarB.l).F0(dVarB.c).h0(dVarB.d).u0(dVarB.k).k0(dVarB.a).P());
            this.e = true;
            return false;
        }
        if (iQ != 1 || !this.e) {
            return false;
        }
        int i = this.g == 1 ? 1 : 0;
        if (!this.f && i == 0) {
            return false;
        }
        byte[] bArrF = this.c.f();
        bArrF[0] = 0;
        bArrF[1] = 0;
        bArrF[2] = 0;
        int i2 = 4 - this.d;
        int i3 = 0;
        while (e0Var.a() > 0) {
            e0Var.u(this.c.f(), i2, this.d);
            this.c.f0(0);
            int iU = this.c.U();
            this.b.f0(0);
            this.a.a(this.b, 4);
            this.a.a(e0Var, iU);
            i3 = i3 + 4 + iU;
        }
        this.a.b(jA, i, i3, 0, null);
        this.f = true;
        return true;
    }
}
