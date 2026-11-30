package q8;

import j7.u0;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class s implements m {
    private final String a;
    private final int b;
    private final String c;
    private final h6.c0 d;
    private final h6.b0 e;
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
        h6.c0 c0Var = new h6.c0(1024);
        this.d = c0Var;
        this.e = new h6.b0(c0Var.f());
        this.m = -9223372036854775807L;
    }

    private static long d(h6.b0 b0Var) {
        return b0Var.h((b0Var.h(2) + 1) * 8);
    }

    private void e(h6.b0 b0Var) throws e6.w {
        if (!b0Var.g()) {
            this.n = true;
            j(b0Var);
        } else if (!this.n) {
            return;
        }
        if (this.o != 0) {
            throw e6.w.a(null, null);
        }
        if (this.p != 0) {
            throw e6.w.a(null, null);
        }
        i(b0Var, h(b0Var));
        if (this.r) {
            b0Var.r((int) this.s);
        }
    }

    private int f(h6.b0 b0Var) throws e6.w {
        int iB = b0Var.b();
        j7.a.b bVarE = j7.a.e(b0Var, true);
        this.w = bVarE.c;
        this.t = bVarE.a;
        this.v = bVarE.b;
        return iB - b0Var.b();
    }

    private void g(h6.b0 b0Var) {
        int iH = b0Var.h(3);
        this.q = iH;
        if (iH == 0) {
            b0Var.r(8);
            return;
        }
        if (iH == 1) {
            b0Var.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            b0Var.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            b0Var.r(1);
        }
    }

    private int h(h6.b0 b0Var) throws e6.w {
        int iH;
        if (this.q != 0) {
            throw e6.w.a(null, null);
        }
        int i = 0;
        do {
            iH = b0Var.h(8);
            i += iH;
        } while (iH == 255);
        return i;
    }

    private void i(h6.b0 b0Var, int i) {
        int iE = b0Var.e();
        if ((iE & 7) == 0) {
            this.d.f0(iE >> 3);
        } else {
            b0Var.i(this.d.f(), 0, i * 8);
            this.d.f0(0);
        }
        this.f.e(this.d, i);
        com.google.common.base.s.y(this.m != -9223372036854775807L);
        this.f.c(this.m, 1, i, 0, null);
        this.m += this.u;
    }

    private void j(h6.b0 b0Var) throws e6.w {
        boolean zG;
        int iH = b0Var.h(1);
        int iH2 = iH == 1 ? b0Var.h(1) : 0;
        this.o = iH2;
        if (iH2 != 0) {
            throw e6.w.a(null, null);
        }
        if (iH == 1) {
            d(b0Var);
        }
        if (!b0Var.g()) {
            throw e6.w.a(null, null);
        }
        this.p = b0Var.h(6);
        int iH3 = b0Var.h(4);
        int iH4 = b0Var.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw e6.w.a(null, null);
        }
        if (iH == 0) {
            int iE = b0Var.e();
            int iF = f(b0Var);
            b0Var.p(iE);
            byte[] bArr = new byte[(iF + 7) / 8];
            b0Var.i(bArr, 0, iF);
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(this.g).W(this.c).y0("audio/mp4a-latm").U(this.w).T(this.v).z0(this.t).k0(Collections.singletonList(bArr)).n0(this.a).w0(this.b).P();
            if (!aVarP.equals(this.h)) {
                this.h = aVarP;
                this.u = 1024000000 / ((long) aVarP.H);
                this.f.d(aVarP);
            }
        } else {
            b0Var.r(((int) d(b0Var)) - f(b0Var));
        }
        g(b0Var);
        boolean zG2 = b0Var.g();
        this.r = zG2;
        this.s = 0L;
        if (zG2) {
            if (iH == 1) {
                this.s = d(b0Var);
            } else {
                do {
                    zG = b0Var.g();
                    this.s = (this.s << 8) + ((long) b0Var.h(8));
                } while (zG);
            }
        }
        if (b0Var.g()) {
            b0Var.r(8);
        }
    }

    private void k(int i) {
        this.d.b0(i);
        this.e.n(this.d.f());
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) throws e6.w {
        com.google.common.base.s.s(this.f);
        while (c0Var.a() > 0) {
            int i = this.i;
            if (i != 0) {
                if (i == 1) {
                    int iQ = c0Var.Q();
                    if ((iQ & 224) == 224) {
                        this.l = iQ;
                        this.i = 2;
                    } else if (iQ != 86) {
                        this.i = 0;
                    }
                } else if (i == 2) {
                    int iQ2 = ((this.l & (-225)) << 8) | c0Var.Q();
                    this.k = iQ2;
                    if (iQ2 > this.d.f().length) {
                        k(this.k);
                    }
                    this.j = 0;
                    this.i = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(c0Var.a(), this.k - this.j);
                    c0Var.u(this.e.a, this.j, iMin);
                    int i2 = this.j + iMin;
                    this.j = i2;
                    if (i2 == this.k) {
                        this.e.p(0);
                        e(this.e);
                        this.i = 0;
                    }
                }
            } else if (c0Var.Q() == 86) {
                this.i = 1;
            }
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        this.f = sVar.track(dVar.c(), 1);
        this.g = dVar.b();
    }

    @Override // q8.m
    public void c(boolean z) {
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        this.m = j;
    }

    @Override // q8.m
    public void seek() {
        this.i = 0;
        this.m = -9223372036854775807L;
        this.n = false;
    }
}
