package q8;

import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f implements m {
    private final h6.b0 a;
    private final h6.c0 b;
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

    private boolean d(h6.c0 c0Var, byte[] bArr, int i) {
        int iMin = Math.min(c0Var.a(), i - this.i);
        c0Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    private void e() {
        this.a.p(0);
        j7.c.C0238c c0238cG = j7.c.g(this.a);
        androidx.media3.common.a aVar = this.m;
        if (aVar == null || c0238cG.c != aVar.G || c0238cG.b != aVar.H || !"audio/ac4".equals(aVar.o)) {
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(this.f).W(this.e).y0("audio/ac4").T(c0238cG.c).z0(c0238cG.b).n0(this.c).w0(this.d).P();
            this.m = aVarP;
            this.g.d(aVarP);
        }
        this.n = c0238cG.d;
        this.l = (((long) c0238cG.e) * 1000000) / ((long) this.m.H);
    }

    private boolean f(h6.c0 c0Var) {
        while (true) {
            if (c0Var.a() <= 0) {
                return false;
            }
            if (this.j) {
                int iQ = c0Var.Q();
                this.j = iQ == 172;
                if (iQ == 64 || iQ == 65) {
                    this.k = iQ == 65;
                    return true;
                }
            } else {
                this.j = c0Var.Q() == 172;
            }
        }
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) {
        com.google.common.base.s.s(this.g);
        while (c0Var.a() > 0) {
            int i = this.h;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(c0Var.a(), this.n - this.i);
                        this.g.e(c0Var, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.n) {
                            com.google.common.base.s.y(this.o != -9223372036854775807L);
                            this.g.c(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.h = 0;
                        }
                    }
                } else if (d(c0Var, this.b.f(), 16)) {
                    e();
                    this.b.f0(0);
                    this.g.e(this.b, 16);
                    this.h = 2;
                }
            } else if (f(c0Var)) {
                this.h = 1;
                this.b.f()[0] = -84;
                this.b.f()[1] = (byte) (this.k ? 65 : 64);
                this.i = 2;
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
        this.o = j;
    }

    @Override // q8.m
    public void seek() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.o = -9223372036854775807L;
    }

    public f(String str, int i, String str2) {
        h6.b0 b0Var = new h6.b0(new byte[16]);
        this.a = b0Var;
        this.b = new h6.c0(b0Var.a);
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
