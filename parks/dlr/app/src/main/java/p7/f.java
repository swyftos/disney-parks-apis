package p7;

import e6.w;
import h6.c0;
import i6.g;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class f extends e {
    private final c0 b;
    private final c0 c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;

    public f(u0 u0Var) {
        super(u0Var);
        this.b = new c0(g.a);
        this.c = new c0(4);
    }

    @Override // p7.e
    protected boolean b(c0 c0Var) throws e.a {
        int iQ = c0Var.Q();
        int i = (iQ >> 4) & 15;
        int i2 = iQ & 15;
        if (i2 == 7) {
            this.g = i;
            return i != 5;
        }
        throw new e.a("Video format not supported: " + i2);
    }

    @Override // p7.e
    protected boolean c(c0 c0Var, long j) throws w {
        int iQ = c0Var.Q();
        long jA = j + (((long) c0Var.A()) * 1000);
        if (iQ == 0 && !this.e) {
            c0 c0Var2 = new c0(new byte[c0Var.a()]);
            c0Var.u(c0Var2.f(), 0, c0Var.a());
            j7.d dVarB = j7.d.b(c0Var2);
            this.d = dVarB.b;
            this.a.d(new androidx.media3.common.a.b().W("video/x-flv").y0("video/avc").U(dVarB.l).F0(dVarB.c).h0(dVarB.d).u0(dVarB.k).k0(dVarB.a).P());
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
        while (c0Var.a() > 0) {
            c0Var.u(this.c.f(), i2, this.d);
            this.c.f0(0);
            int iU = this.c.U();
            this.b.f0(0);
            this.a.e(this.b, 4);
            this.a.e(c0Var, iU);
            i3 = i3 + 4 + iU;
        }
        this.a.c(jA, i, i3, 0, null);
        this.f = true;
        return true;
    }
}
