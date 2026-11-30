package l8;

import e7.u0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t implements m {
    private final z5.e0 a;
    private final e7.j0.a b;
    private final String c;
    private final int d;
    private final String e;
    private u0 f;
    private String g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private long l;
    private int m;
    private long n;

    public t(String str) {
        this(null, 0, str);
    }

    private void a(z5.e0 e0Var) {
        byte[] bArrF = e0Var.f();
        int iJ = e0Var.j();
        for (int iG = e0Var.g(); iG < iJ; iG++) {
            byte b = bArrF[iG];
            boolean z = (b & 255) == 255;
            boolean z2 = this.k && (b & 224) == 224;
            this.k = z;
            if (z2) {
                e0Var.f0(iG + 1);
                this.k = false;
                this.a.f()[1] = bArrF[iG];
                this.i = 2;
                this.h = 1;
                return;
            }
        }
        e0Var.f0(iJ);
    }

    private void g(z5.e0 e0Var) {
        int iMin = Math.min(e0Var.a(), this.m - this.i);
        this.f.a(e0Var, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < this.m) {
            return;
        }
        com.google.common.base.p.y(this.n != -9223372036854775807L);
        this.f.b(this.n, 1, this.m, 0, null);
        this.n += this.l;
        this.i = 0;
        this.h = 0;
    }

    private void h(z5.e0 e0Var) {
        int iMin = Math.min(e0Var.a(), 4 - this.i);
        e0Var.u(this.a.f(), this.i, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < 4) {
            return;
        }
        this.a.f0(0);
        if (!this.b.a(this.a.z())) {
            this.i = 0;
            this.h = 1;
            return;
        }
        e7.j0.a aVar = this.b;
        this.m = aVar.c;
        if (!this.j) {
            this.l = (((long) aVar.g) * 1000000) / ((long) aVar.d);
            this.f.g(new androidx.media3.common.a.b().j0(this.g).W(this.e).y0(this.b.b).o0(4096).T(this.b.e).z0(this.b.d).n0(this.c).w0(this.d).P());
            this.j = true;
        }
        this.a.f0(0);
        this.f.a(this.a, 4);
        this.h = 2;
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        com.google.common.base.p.s(this.f);
        while (e0Var.a() > 0) {
            int i = this.h;
            if (i == 0) {
                a(e0Var);
            } else if (i == 1) {
                h(e0Var);
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                g(e0Var);
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.h = 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.n = j;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.g = dVar.b();
        this.f = sVar.d(dVar.c(), 1);
    }

    @Override // l8.m
    public void f(boolean z) {
    }

    public t(String str, int i, String str2) {
        this.h = 0;
        z5.e0 e0Var = new z5.e0(4);
        this.a = e0Var;
        e0Var.f()[0] = -1;
        this.b = new e7.j0.a();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
