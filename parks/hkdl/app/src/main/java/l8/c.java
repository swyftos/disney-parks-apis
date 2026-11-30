package l8;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import e7.u0;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements m {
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
    private long k;
    private androidx.media3.common.a l;
    private int m;
    private long n;

    public c(String str) {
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
        e7.b.C0157b c0157bF = e7.b.f(this.a);
        androidx.media3.common.a aVar = this.l;
        if (aVar == null || c0157bF.d != aVar.G || c0157bF.c != aVar.H || !Objects.equals(c0157bF.a, aVar.o)) {
            androidx.media3.common.a.b bVarT0 = new androidx.media3.common.a.b().j0(this.f).W(this.e).y0(c0157bF.a).T(c0157bF.d).z0(c0157bF.c).n0(this.c).w0(this.d).t0(c0157bF.g);
            if ("audio/ac3".equals(c0157bF.a)) {
                bVarT0.S(c0157bF.g);
            }
            androidx.media3.common.a aVarP = bVarT0.P();
            this.l = aVarP;
            this.g.g(aVarP);
        }
        this.m = c0157bF.e;
        this.k = (((long) c0157bF.f) * 1000000) / ((long) this.l.H);
    }

    private boolean h(z5.e0 e0Var) {
        while (true) {
            if (e0Var.a() <= 0) {
                return false;
            }
            if (this.j) {
                int iQ = e0Var.Q();
                if (iQ == 119) {
                    this.j = false;
                    return true;
                }
                this.j = iQ == 11;
            } else {
                this.j = e0Var.Q() == 11;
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
                        int iMin = Math.min(e0Var.a(), this.m - this.i);
                        this.g.a(e0Var, iMin);
                        int i2 = this.i + iMin;
                        this.i = i2;
                        if (i2 == this.m) {
                            com.google.common.base.p.y(this.n != -9223372036854775807L);
                            this.g.b(this.n, 1, this.m, 0, null);
                            this.n += this.k;
                            this.h = 0;
                        }
                    }
                } else if (a(e0Var, this.b.f(), BmTrackAnimation.TRACK_MOVE_FORWARD)) {
                    g();
                    this.b.f0(0);
                    this.g.a(this.b, BmTrackAnimation.TRACK_MOVE_FORWARD);
                    this.h = 2;
                }
            } else if (h(e0Var)) {
                this.h = 1;
                this.b.f()[0] = 11;
                this.b.f()[1] = 119;
                this.i = 2;
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.n = -9223372036854775807L;
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.n = j;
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

    public c(String str, int i, String str2) {
        z5.d0 d0Var = new z5.d0(new byte[BmTrackAnimation.TRACK_MOVE_FORWARD]);
        this.a = d0Var;
        this.b = new z5.e0(d0Var.a);
        this.h = 0;
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
