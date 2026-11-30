package l8;

import e7.u0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
    private final z5.e0 b = new z5.e0(new byte[15], 2);
    private final z5.d0 c = new z5.d0();
    private final z5.e0 d = new z5.e0();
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

    private void a(z5.e0 e0Var, z5.e0 e0Var2, boolean z) {
        int iG = e0Var.g();
        int iMin = Math.min(e0Var.a(), e0Var2.a());
        e0Var.u(e0Var2.f(), e0Var2.g(), iMin);
        e0Var2.g0(iMin);
        if (z) {
            e0Var.f0(iG);
        }
    }

    private void g() {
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
        this.g.b(jRound, i, this.p, 0, null);
        this.v = false;
        this.t = 0;
        this.p = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void h(z5.d0 d0Var) throws x5.w {
        v.c cVarH = v.h(d0Var);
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
            this.g.g(new androidx.media3.common.a.b().j0(this.f).W(this.a).y0("audio/mhm1").z0(this.r).U(str).k0((bArr == null || bArr.length <= 0) ? null : com.google.common.collect.j0.z(t0.f, bArr)).P());
        }
        this.v = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private boolean i() throws x5.w {
        int iJ = this.b.j();
        this.c.o(this.b.f(), iJ);
        boolean zG = v.g(this.c, this.q);
        if (zG) {
            this.o = 0;
            this.p += this.q.c + iJ;
        }
        return zG;
    }

    private boolean j(int i) {
        return i == 1 || i == 17;
    }

    private boolean k(z5.e0 e0Var) {
        int i = this.l;
        if ((i & 2) == 0) {
            e0Var.f0(e0Var.j());
            return false;
        }
        if ((i & 4) != 0) {
            return true;
        }
        while (e0Var.a() > 0) {
            int i2 = this.m << 8;
            this.m = i2;
            int iQ = i2 | e0Var.Q();
            this.m = iQ;
            if (v.e(iQ)) {
                e0Var.f0(e0Var.g() - 3);
                this.m = 0;
                return true;
            }
        }
        return false;
    }

    private void l(z5.e0 e0Var) {
        int iMin = Math.min(e0Var.a(), this.q.c - this.o);
        this.g.a(e0Var, iMin);
        this.o += iMin;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // l8.m
    public void b(z5.e0 e0Var) throws x5.w {
        com.google.common.base.p.s(this.g);
        while (e0Var.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i == 1) {
                    a(e0Var, this.b, false);
                    if (this.b.a() != 0) {
                        this.n = false;
                    } else if (i()) {
                        this.b.f0(0);
                        u0 u0Var = this.g;
                        z5.e0 e0Var2 = this.b;
                        u0Var.a(e0Var2, e0Var2.j());
                        this.b.b0(2);
                        this.d.b0(this.q.c);
                        this.n = true;
                        this.e = 2;
                    } else if (this.b.j() < 15) {
                        z5.e0 e0Var3 = this.b;
                        e0Var3.e0(e0Var3.j() + 1);
                        this.n = false;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.q.a)) {
                        a(e0Var, this.d, true);
                    }
                    l(e0Var);
                    int i2 = this.o;
                    v.b bVar = this.q;
                    if (i2 == bVar.c) {
                        int i3 = bVar.a;
                        if (i3 == 1) {
                            h(new z5.d0(this.d.f()));
                        } else if (i3 == 17) {
                            this.t = v.f(new z5.d0(this.d.f()));
                        } else if (i3 == 2) {
                            g();
                        }
                        this.e = 1;
                    }
                }
            } else if (k(e0Var)) {
                this.e = 1;
            }
        }
    }

    @Override // l8.m
    public void c() {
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

    @Override // l8.m
    public void d(long j, int i) {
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

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.f = dVar.b();
        this.g = sVar.d(dVar.c(), 1);
    }

    @Override // l8.m
    public void f(boolean z) {
    }
}
