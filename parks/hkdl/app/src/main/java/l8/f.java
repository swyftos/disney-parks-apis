package l8;

import e7.u0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements m {
    private final z5.d0 a;
    private final z5.e0 b;
    private final String c;
    private final int d;
    private final String e;
    private String f;
    private u0 g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private long l;
    private androidx.media3.common.a m;
    private int n;
    private long o;

    public f(String str) {
        this(null, 0, str);
    }

    private boolean a(z5.e0 e0Var, byte[] bArr, int i) {
        int iMin = Math.min(e0Var.a(), i - this.i);
        e0Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    private void g() {
        this.a.p(0);
        e7.c.C0158c c0158cG = e7.c.g(this.a);
        androidx.media3.common.a aVar = this.m;
        if (aVar == null || c0158cG.c != aVar.G || c0158cG.b != aVar.H || !"audio/ac4".equals(aVar.o)) {
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(this.f).W(this.e).y0("audio/ac4").T(c0158cG.c).z0(c0158cG.b).n0(this.c).w0(this.d).P();
            this.m = aVarP;
            this.g.g(aVarP);
        }
        this.n = c0158cG.d;
        this.l = (((long) c0158cG.e) * 1000000) / ((long) this.m.H);
    }

    private boolean h(z5.e0 e0Var) {
        while (true) {
            if (e0Var.a() <= 0) {
                return false;
            }
            if (this.j) {
                int iQ = e0Var.Q();
                this.j = iQ == 172;
                if (iQ == 64 || iQ == 65) {
                    this.k = iQ == 65;
                    return true;
                }
            } else {
                this.j = e0Var.Q() == 172;
            }
        }
    }

    @Override // l8.m
    public void b(z5.e0 e0Var) {
        com.google.common.base.p.s(this.g);
        while (e0Var.a() > 0) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(e0Var.a(), this.n - this.i);
                        this.g.a(e0Var, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.n) {
                            com.google.common.base.p.y(this.o != -9223372036854775807L);
                            this.g.b(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.h = 0;
                        }
                    }
                } else if (a(e0Var, this.b.f(), 16)) {
                    g();
                    this.b.f0(0);
                    this.g.a(this.b, 16);
                    this.h = 2;
                }
            } else if (h(e0Var)) {
                this.h = 1;
                this.b.f()[0] = -84;
                this.b.f()[1] = (byte) (this.k ? 65 : 64);
                this.i = 2;
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.o = j;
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

    public f(String str, int i, String str2) {
        z5.d0 d0Var = new z5.d0(new byte[16]);
        this.a = d0Var;
        this.b = new z5.e0(d0Var.a);
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
