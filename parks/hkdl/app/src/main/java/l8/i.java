package l8;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import e7.u0;
import java.util.Arrays;
import java.util.Collections;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i implements m {
    private static final byte[] x = {73, 68, 51};
    private final boolean a;
    private final z5.d0 b;
    private final z5.e0 c;
    private final String d;
    private final int e;
    private final String f;
    private String g;
    private u0 h;
    private u0 i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private long s;
    private int t;
    private long u;
    private u0 v;
    private long w;

    public i(boolean z, String str) {
        this(z, null, 0, str);
    }

    private void a() {
        com.google.common.base.p.s(this.h);
        t0.i(this.v);
        t0.i(this.i);
    }

    private void g(z5.e0 e0Var) {
        if (e0Var.a() == 0) {
            return;
        }
        this.b.a[0] = e0Var.f()[e0Var.g()];
        this.b.p(2);
        int iH = this.b.h(4);
        int i = this.p;
        if (i != -1 && iH != i) {
            q();
            return;
        }
        if (!this.n) {
            this.n = true;
            this.o = this.q;
            this.p = iH;
        }
        t();
    }

    private boolean h(z5.e0 e0Var, int i) {
        e0Var.f0(i + 1);
        if (!w(e0Var, this.b.a, 1)) {
            return false;
        }
        this.b.p(4);
        int iH = this.b.h(1);
        int i2 = this.o;
        if (i2 != -1 && iH != i2) {
            return false;
        }
        if (this.p != -1) {
            if (!w(e0Var, this.b.a, 1)) {
                return true;
            }
            this.b.p(2);
            if (this.b.h(4) != this.p) {
                return false;
            }
            e0Var.f0(i + 2);
        }
        if (!w(e0Var, this.b.a, 4)) {
            return true;
        }
        this.b.p(14);
        int iH2 = this.b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrF = e0Var.f();
        int iJ = e0Var.j();
        int i3 = i + iH2;
        if (i3 >= iJ) {
            return true;
        }
        byte b = bArrF[i3];
        if (b == -1) {
            int i4 = i3 + 1;
            if (i4 == iJ) {
                return true;
            }
            return l((byte) -1, bArrF[i4]) && ((bArrF[i4] & 8) >> 3) == iH;
        }
        if (b != 73) {
            return false;
        }
        int i5 = i3 + 1;
        if (i5 == iJ) {
            return true;
        }
        if (bArrF[i5] != 68) {
            return false;
        }
        int i10 = i3 + 2;
        return i10 == iJ || bArrF[i10] == 51;
    }

    private boolean i(z5.e0 e0Var, byte[] bArr, int i) {
        int iMin = Math.min(e0Var.a(), i - this.k);
        e0Var.u(bArr, this.k, iMin);
        int i2 = this.k + iMin;
        this.k = i2;
        return i2 == i;
    }

    private void j(z5.e0 e0Var) {
        byte[] bArrF = e0Var.f();
        int iG = e0Var.g();
        int iJ = e0Var.j();
        while (iG < iJ) {
            int i = iG + 1;
            byte b = bArrF[iG];
            int i2 = b & 255;
            if (this.l == 512 && l((byte) -1, (byte) i2) && (this.n || h(e0Var, iG - 1))) {
                this.q = (b & 8) >> 3;
                this.m = (b & 1) == 0;
                if (this.n) {
                    t();
                } else {
                    r();
                }
                e0Var.f0(i);
                return;
            }
            int i3 = this.l;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.l = 768;
            } else if (i4 == 511) {
                this.l = 512;
            } else if (i4 == 836) {
                this.l = BmLocated.HALF_TOP;
            } else if (i4 == 1075) {
                u();
                e0Var.f0(i);
                return;
            } else if (i3 != 256) {
                this.l = 256;
            }
            iG = i;
        }
        e0Var.f0(iG);
    }

    private boolean l(byte b, byte b2) {
        return m(((b & 255) << 8) | (b2 & 255));
    }

    public static boolean m(int i) {
        return (i & 65526) == 65520;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void n() throws x5.w {
        this.b.p(0);
        if (this.r) {
            this.b.r(10);
        } else {
            int i = 2;
            int iH = this.b.h(2) + 1;
            if (iH != 2) {
                z5.v.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i = iH;
            }
            this.b.r(5);
            byte[] bArrB = e7.a.b(i, this.p, this.b.h(3));
            e7.a.b bVarF = e7.a.f(bArrB);
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(this.g).W(this.f).y0("audio/mp4a-latm").U(bVarF.c).T(bVarF.b).z0(bVarF.a).k0(Collections.singletonList(bArrB)).n0(this.d).w0(this.e).P();
            this.s = 1024000000 / ((long) aVarP.H);
            this.h.g(aVarP);
            this.r = true;
        }
        this.b.r(4);
        int iH2 = this.b.h(13);
        int i2 = iH2 - 7;
        if (this.m) {
            i2 = iH2 - 9;
        }
        v(this.h, this.s, 0, i2);
    }

    private void o() {
        this.i.a(this.c, 10);
        this.c.f0(6);
        v(this.i, 0L, 10, this.c.P() + 10);
    }

    private void p(z5.e0 e0Var) {
        int iMin = Math.min(e0Var.a(), this.t - this.k);
        this.v.a(e0Var, iMin);
        int i = this.k + iMin;
        this.k = i;
        if (i == this.t) {
            com.google.common.base.p.y(this.u != -9223372036854775807L);
            this.v.b(this.u, 1, this.t, 0, null);
            this.u += this.w;
            s();
        }
    }

    private void q() {
        this.n = false;
        s();
    }

    private void r() {
        this.j = 1;
        this.k = 0;
    }

    private void s() {
        this.j = 0;
        this.k = 0;
        this.l = 256;
    }

    private void t() {
        this.j = 3;
        this.k = 0;
    }

    private void u() {
        this.j = 2;
        this.k = x.length;
        this.t = 0;
        this.c.f0(0);
    }

    private void v(u0 u0Var, long j, int i, int i2) {
        this.j = 4;
        this.k = i;
        this.v = u0Var;
        this.w = j;
        this.t = i2;
    }

    private boolean w(z5.e0 e0Var, byte[] bArr, int i) {
        if (e0Var.a() < i) {
            return false;
        }
        e0Var.u(bArr, 0, i);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // l8.m
    public void b(z5.e0 e0Var) throws x5.w {
        a();
        while (e0Var.a() > 0) {
            int i = this.j;
            if (i == 0) {
                j(e0Var);
            } else if (i == 1) {
                g(e0Var);
            } else if (i != 2) {
                if (i == 3) {
                    if (i(e0Var, this.b.a, this.m ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    p(e0Var);
                }
            } else if (i(e0Var, this.c.f(), 10)) {
                o();
            }
        }
    }

    @Override // l8.m
    public void c() {
        this.u = -9223372036854775807L;
        q();
    }

    @Override // l8.m
    public void d(long j, int i) {
        this.u = j;
    }

    @Override // l8.m
    public void e(e7.s sVar, l0.d dVar) {
        dVar.a();
        this.g = dVar.b();
        u0 u0VarD = sVar.d(dVar.c(), 1);
        this.h = u0VarD;
        this.v = u0VarD;
        if (!this.a) {
            this.i = new e7.o();
            return;
        }
        dVar.a();
        u0 u0VarD2 = sVar.d(dVar.c(), 5);
        this.i = u0VarD2;
        u0VarD2.g(new androidx.media3.common.a.b().j0(dVar.b()).W(this.f).y0("application/id3").P());
    }

    @Override // l8.m
    public void f(boolean z) {
    }

    public long k() {
        return this.s;
    }

    public i(boolean z, String str, int i, String str2) {
        this.b = new z5.d0(new byte[7]);
        this.c = new z5.e0(Arrays.copyOf(x, 10));
        this.o = -1;
        this.p = -1;
        this.s = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
        s();
    }
}
