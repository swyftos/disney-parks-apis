package q8;

import com.google.common.collect.v0;
import h6.q0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class u implements m {
    private final String a;
    private String f;
    private u0 g;
    private boolean j;
    private int l;
    private int m;
    private int o;
    private int p;
    private int t;
    private boolean v;
    private int e = 0;
    private final h6.c0 b = new h6.c0(new byte[15], 2);
    private final h6.b0 c = new h6.b0();
    private final h6.c0 d = new h6.c0();
    private v.b q = new v.b();
    private int r = -2147483647;
    private int s = -1;
    private long u = -1;
    private boolean k = true;
    private boolean n = true;
    private double h = -9.223372036854776E18d;
    private double i = -9.223372036854776E18d;

    public u(String str) {
        this.a = str;
    }

    private void d(h6.c0 c0Var, h6.c0 c0Var2, boolean z) {
        int iG = c0Var.g();
        int iMin = Math.min(c0Var.a(), c0Var2.a());
        c0Var.u(c0Var2.f(), c0Var2.g(), iMin);
        c0Var2.g0(iMin);
        if (z) {
            c0Var.f0(iG);
        }
    }

    private void e() {
        int i;
        if (this.v) {
            this.k = false;
            i = 1;
        } else {
            i = 0;
        }
        double d = (((double) (this.s - this.t)) * 1000000.0d) / ((double) this.r);
        long jRound = Math.round(this.h);
        if (this.j) {
            this.j = false;
            this.h = this.i;
        } else {
            this.h += d;
        }
        this.g.c(jRound, i, this.p, 0, null);
        this.v = false;
        this.t = 0;
        this.p = 0;
    }

    private void f(h6.b0 b0Var) throws e6.w {
        v.c cVarH = v.h(b0Var);
        this.r = cVarH.b;
        this.s = cVarH.c;
        long j = this.u;
        long j2 = this.q.b;
        if (j != j2) {
            this.u = j2;
            String str = "mhm1";
            if (cVarH.a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarH.a));
            }
            byte[] bArr = cVarH.d;
            this.g.d(new androidx.media3.common.a.b().j0(this.f).W(this.a).y0("audio/mhm1").z0(this.r).U(str).k0((bArr == null || bArr.length <= 0) ? null : v0.A(q0.f, bArr)).P());
        }
        this.v = true;
    }

    private boolean g() throws e6.w {
        int iJ = this.b.j();
        this.c.o(this.b.f(), iJ);
        boolean zG = v.g(this.c, this.q);
        if (zG) {
            this.o = 0;
            this.p += this.q.c + iJ;
        }
        return zG;
    }

    private boolean h(int i) {
        return i == 1 || i == 17;
    }

    private boolean i(h6.c0 c0Var) {
        int i = this.l;
        if ((i & 2) == 0) {
            c0Var.f0(c0Var.j());
            return false;
        }
        if ((i & 4) != 0) {
            return true;
        }
        while (c0Var.a() > 0) {
            int i2 = this.m << 8;
            this.m = i2;
            int iQ = i2 | c0Var.Q();
            this.m = iQ;
            if (v.e(iQ)) {
                c0Var.f0(c0Var.g() - 3);
                this.m = 0;
                return true;
            }
        }
        return false;
    }

    private void j(h6.c0 c0Var) {
        int iMin = Math.min(c0Var.a(), this.q.c - this.o);
        this.g.e(c0Var, iMin);
        this.o += iMin;
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) throws e6.w {
        com.google.common.base.s.s(this.g);
        while (c0Var.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i == 1) {
                    d(c0Var, this.b, false);
                    if (this.b.a() != 0) {
                        this.n = false;
                    } else if (g()) {
                        this.b.f0(0);
                        u0 u0Var = this.g;
                        h6.c0 c0Var2 = this.b;
                        u0Var.e(c0Var2, c0Var2.j());
                        this.b.b0(2);
                        this.d.b0(this.q.c);
                        this.n = true;
                        this.e = 2;
                    } else if (this.b.j() < 15) {
                        h6.c0 c0Var3 = this.b;
                        c0Var3.e0(c0Var3.j() + 1);
                        this.n = false;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    if (h(this.q.a)) {
                        d(c0Var, this.d, true);
                    }
                    j(c0Var);
                    int i2 = this.o;
                    v.b bVar = this.q;
                    if (i2 == bVar.c) {
                        int i3 = bVar.a;
                        if (i3 == 1) {
                            f(new h6.b0(this.d.f()));
                        } else if (i3 == 17) {
                            this.t = v.f(new h6.b0(this.d.f()));
                        } else if (i3 == 2) {
                            e();
                        }
                        this.e = 1;
                    }
                }
            } else if (i(c0Var)) {
                this.e = 1;
            }
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        this.f = dVar.b();
        this.g = sVar.track(dVar.c(), 1);
    }

    @Override // q8.m
    public void c(boolean z) {
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        this.l = i;
        if (!this.k && (this.p != 0 || !this.n)) {
            this.j = true;
        }
        if (j != -9223372036854775807L) {
            if (this.j) {
                this.i = j;
            } else {
                this.h = j;
            }
        }
    }

    @Override // q8.m
    public void seek() {
        this.e = 0;
        this.m = 0;
        this.b.b0(2);
        this.o = 0;
        this.p = 0;
        this.r = -2147483647;
        this.s = -1;
        this.t = 0;
        this.u = -1L;
        this.v = false;
        this.j = false;
        this.n = true;
        this.k = true;
        this.h = -9.223372036854776E18d;
        this.i = -9.223372036854776E18d;
    }
}
