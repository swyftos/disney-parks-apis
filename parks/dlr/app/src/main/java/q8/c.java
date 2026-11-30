package q8;

import j7.u0;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements m {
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
    private long k;
    private androidx.media3.common.a l;
    private int m;
    private long n;

    public c(String str) {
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
        j7.b.C0237b c0237bF = j7.b.f(this.a);
        androidx.media3.common.a aVar = this.l;
        if (aVar == null || c0237bF.d != aVar.G || c0237bF.c != aVar.H || !Objects.equals(c0237bF.a, aVar.o)) {
            androidx.media3.common.a.b bVarT0 = new androidx.media3.common.a.b().j0(this.f).W(this.e).y0(c0237bF.a).T(c0237bF.d).z0(c0237bF.c).n0(this.c).w0(this.d).t0(c0237bF.g);
            if ("audio/ac3".equals(c0237bF.a)) {
                bVarT0.S(c0237bF.g);
            }
            androidx.media3.common.a aVarP = bVarT0.P();
            this.l = aVarP;
            this.g.d(aVarP);
        }
        this.m = c0237bF.e;
        this.k = (((long) c0237bF.f) * 1000000) / ((long) this.l.H);
    }

    private boolean f(h6.c0 c0Var) {
        while (true) {
            if (c0Var.a() <= 0) {
                return false;
            }
            if (this.j) {
                int iQ = c0Var.Q();
                if (iQ == 119) {
                    this.j = false;
                    return true;
                }
                this.j = iQ == 11;
            } else {
                this.j = c0Var.Q() == 11;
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
                        int iMin = Math.min(c0Var.a(), this.m - this.i);
                        this.g.e(c0Var, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.m) {
                            com.google.common.base.s.y(this.n != -9223372036854775807L);
                            this.g.c(this.n, 1, this.m, 0, null);
                            this.n += this.k;
                            this.h = 0;
                        }
                    }
                } else if (d(c0Var, this.b.f(), 128)) {
                    e();
                    this.b.f0(0);
                    this.g.e(this.b, 128);
                    this.h = 2;
                }
            } else if (f(c0Var)) {
                this.h = 1;
                this.b.f()[0] = 11;
                this.b.f()[1] = 119;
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
        this.n = j;
    }

    @Override // q8.m
    public void seek() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.n = -9223372036854775807L;
    }

    public c(String str, int i, String str2) {
        h6.b0 b0Var = new h6.b0(new byte[128]);
        this.a = b0Var;
        this.b = new h6.c0(b0Var.a);
        this.h = 0;
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
