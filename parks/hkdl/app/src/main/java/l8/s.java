package l8;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import e7.u0;
import java.util.Collections;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class s implements m {
    private final String a;
    private final int b;
    private final String c;
    private final z5.e0 d;
    private final z5.d0 e;
    private u0 f;
    private String g;
    private androidx.media3.common.a h;
    private int i;
    private int j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private long s;
    private int t;
    private long u;
    private int v;
    private String w;

    public s(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
        z5.e0 e0Var = new z5.e0(BmLocated.HALF_TOP);
        this.d = e0Var;
        this.e = new z5.d0(e0Var.f());
        this.m = -9223372036854775807L;
    }

    private static long a(z5.d0 d0Var) {
        return d0Var.h((d0Var.h(2) + 1) * 8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void g(z5.d0 d0Var) throws x5.w {
        if (!d0Var.g()) {
            this.n = true;
            l(d0Var);
        } else if (!this.n) {
            return;
        }
        if (this.o != 0) {
            throw x5.w.a((String) null, (Throwable) null);
        }
        if (this.p != 0) {
            throw x5.w.a((String) null, (Throwable) null);
        }
        k(d0Var, j(d0Var));
        if (this.r) {
            d0Var.r((int) this.s);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int h(z5.d0 d0Var) throws x5.w {
        int iB = d0Var.b();
        e7.a.b bVarE = e7.a.e(d0Var, true);
        this.w = bVarE.c;
        this.t = bVarE.a;
        this.v = bVarE.b;
        return iB - d0Var.b();
    }

    private void i(z5.d0 d0Var) {
        int iH = d0Var.h(3);
        this.q = iH;
        if (iH == 0) {
            d0Var.r(8);
            return;
        }
        if (iH == 1) {
            d0Var.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            d0Var.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            d0Var.r(1);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int j(z5.d0 d0Var) throws x5.w {
        int iH;
        if (this.q != 0) {
            throw x5.w.a((String) null, (Throwable) null);
        }
        int i = 0;
        do {
            iH = d0Var.h(8);
            i += iH;
        } while (iH == 255);
        return i;
    }

    private void k(z5.d0 d0Var, int i) {
        int iE = d0Var.e();
        if ((iE & 7) == 0) {
            this.d.f0(iE >> 3);
        } else {
            d0Var.i(this.d.f(), 0, i * 8);
            this.d.f0(0);
        }
        this.f.a(this.d, i);
        com.google.common.base.p.y(this.m != -9223372036854775807L);
        this.f.b(this.m, 1, i, 0, null);
        this.m += this.u;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void l(z5.d0 d0Var) throws x5.w {
        boolean zG;
        int iH = d0Var.h(1);
        int iH2 = iH == 1 ? d0Var.h(1) : 0;
        this.o = iH2;
        if (iH2 != 0) {
            throw x5.w.a((String) null, (Throwable) null);
        }
        if (iH == 1) {
            a(d0Var);
        }
        if (!d0Var.g()) {
            throw x5.w.a((String) null, (Throwable) null);
        }
        this.p = d0Var.h(6);
        int iH3 = d0Var.h(4);
        int iH4 = d0Var.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw x5.w.a((String) null, (Throwable) null);
        }
        if (iH == 0) {
            int iE = d0Var.e();
            int iH5 = h(d0Var);
            d0Var.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            d0Var.i(bArr, 0, iH5);
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(this.g).W(this.c).y0("audio/mp4a-latm").U(this.w).T(this.v).z0(this.t).k0(Collections.singletonList(bArr)).n0(this.a).w0(this.b).P();
            if (!aVarP.equals(this.h)) {
                this.h = aVarP;
                this.u = 1024000000 / ((long) aVarP.H);
                this.f.g(aVarP);
            }
        } else {
            d0Var.r(((int) a(d0Var)) - h(d0Var));
        }
        i(d0Var);
        boolean zG2 = d0Var.g();
        this.r = zG2;
        this.s = 0L;
        if (zG2) {
            if (iH == 1) {
                this.s = a(d0Var);
            } else {
                do {
                    zG = d0Var.g();
                    this.s = (this.s << 8) + ((long) d0Var.h(8));
                } while (zG);
            }
        }
        if (d0Var.g()) {
            d0Var.r(8);
        }
    }

    private void m(int i) {
        this.d.b0(i);
        this.e.n(this.d.f());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // l8.m
    public void b(z5.e0 e0Var) throws x5.w {
        com.google.common.base.p.s(this.f);
        while (e0Var.a() > 0) {
            int i = this.i;
            if (i != 0) {
                if (i == 1) {
                    int iQ = e0Var.Q();
                    if ((iQ & 224) == 224) {
                        this.l = iQ;
                        this.i = 2;
                    } else if (iQ != 86) {
                        this.i = 0;
                    }
                } else if (i == 2) {
                    int iQ2 = ((this.l & (-225)) << 8) | e0Var.Q();
                    this.k = iQ2;
                    if (iQ2 > this.d.f().length) {
                        m(this.k);
                    }
                    this.j = 0;
                    this.i = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(e0Var.a(), this.k - this.j);
                    e0Var.u(this.e.a, this.j, iMin);
                    int i2 = this.j + iMin;
                    this.j = i2;
                    if (i2 == this.k) {
                        this.e.p(0);
                        g(this.e);
                        this.i = 0;
                    }
                }
            } else if (e0Var.Q() == 86) {
                this.i = 1;
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.i = 0;
        this.m = -9223372036854775807L;
        this.n = false;
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.m = j;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.f = sVar.d(dVar.c(), 1);
        this.g = dVar.b();
    }

    @Override // l8.m
    public void f(boolean z) {
    }
}
