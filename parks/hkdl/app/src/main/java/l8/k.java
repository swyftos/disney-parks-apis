package l8;

import e7.u0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k implements m {
    private final z5.e0 a;
    private final String c;
    private final int d;
    private final String e;
    private String f;
    private u0 g;
    private int i;
    private int j;
    private long k;
    private androidx.media3.common.a l;
    private int m;
    private int n;
    private int h = 0;
    private long q = -9223372036854775807L;
    private final AtomicInteger b = new AtomicInteger();
    private int o = -1;
    private int p = -1;

    public k(String str, int i, int i2, String str2) {
        this.a = new z5.e0(new byte[i2]);
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    private boolean a(z5.e0 e0Var, byte[] bArr, int i) {
        int iMin = Math.min(e0Var.a(), i - this.i);
        e0Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    private void g() {
        byte[] bArrF = this.a.f();
        if (this.l == null) {
            androidx.media3.common.a aVarI = e7.p.i(bArrF, this.f, this.c, this.d, this.e, null);
            this.l = aVarI;
            this.g.g(aVarI);
        }
        this.m = e7.p.b(bArrF);
        this.k = com.google.common.primitives.g.e(t0.j1(e7.p.h(bArrF), this.l.H));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void h() throws x5.w {
        e7.p.b bVarJ = e7.p.j(this.a.f());
        k(bVarJ);
        this.m = bVarJ.d;
        long j = bVarJ.e;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.k = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void i() throws x5.w {
        e7.p.b bVarL = e7.p.l(this.a.f(), this.b);
        if (this.n == 3) {
            k(bVarL);
        }
        this.m = bVarL.d;
        long j = bVarL.e;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.k = j;
    }

    private boolean j(z5.e0 e0Var) {
        while (e0Var.a() > 0) {
            int i = this.j << 8;
            this.j = i;
            int iQ = i | e0Var.Q();
            this.j = iQ;
            int iC = e7.p.c(iQ);
            this.n = iC;
            if (iC != 0) {
                byte[] bArrF = this.a.f();
                int i2 = this.j;
                bArrF[0] = (byte) ((i2 >> 24) & 255);
                bArrF[1] = (byte) ((i2 >> 16) & 255);
                bArrF[2] = (byte) ((i2 >> 8) & 255);
                bArrF[3] = (byte) (i2 & 255);
                this.i = 4;
                this.j = 0;
                return true;
            }
        }
        return false;
    }

    private void k(e7.p.b bVar) {
        int i;
        int i2 = bVar.b;
        if (i2 == -2147483647 || (i = bVar.c) == -1) {
            return;
        }
        androidx.media3.common.a aVar = this.l;
        if (aVar != null && i == aVar.G && i2 == aVar.H && Objects.equals(bVar.a, aVar.o)) {
            return;
        }
        androidx.media3.common.a aVar2 = this.l;
        androidx.media3.common.a aVarP = (aVar2 == null ? new androidx.media3.common.a.b() : aVar2.b()).j0(this.f).W(this.e).y0(bVar.a).T(bVar.c).z0(bVar.b).n0(this.c).w0(this.d).P();
        this.l = aVarP;
        this.g.g(aVarP);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // l8.m
    public void b(z5.e0 e0Var) throws x5.w {
        com.google.common.base.p.s(this.g);
        while (e0Var.a() > 0) {
            switch (this.h) {
                case 0:
                    if (j(e0Var)) {
                        int i = this.n;
                        if (i == 3 || i == 4) {
                            this.h = 4;
                        } else if (i != 1) {
                            this.h = 2;
                        } else {
                            this.h = 1;
                        }
                    }
                    break;
                case 1:
                    if (a(e0Var, this.a.f(), 18)) {
                        g();
                        this.a.f0(0);
                        this.g.a(this.a, 18);
                        this.h = 6;
                    }
                    break;
                case 2:
                    if (a(e0Var, this.a.f(), 7)) {
                        this.o = e7.p.k(this.a.f());
                        this.h = 3;
                    }
                    break;
                case 3:
                    if (a(e0Var, this.a.f(), this.o)) {
                        h();
                        this.a.f0(0);
                        this.g.a(this.a, this.o);
                        this.h = 6;
                    }
                    break;
                case 4:
                    if (a(e0Var, this.a.f(), 6)) {
                        int iM = e7.p.m(this.a.f());
                        this.p = iM;
                        int i2 = this.i;
                        if (i2 > iM) {
                            int i3 = i2 - iM;
                            this.i = i2 - i3;
                            e0Var.f0(e0Var.g() - i3);
                        }
                        this.h = 5;
                    }
                    break;
                case 5:
                    if (a(e0Var, this.a.f(), this.p)) {
                        i();
                        this.a.f0(0);
                        this.g.a(this.a, this.p);
                        this.h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(e0Var.a(), this.m - this.i);
                    this.g.a(e0Var, iMin);
                    int i4 = this.i + iMin;
                    this.i = i4;
                    if (i4 == this.m) {
                        com.google.common.base.p.y(this.q != -9223372036854775807L);
                        this.g.b(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.q += this.k;
                        this.h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.q = -9223372036854775807L;
        this.b.set(0);
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.q = j;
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
