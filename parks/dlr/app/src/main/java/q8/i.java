package q8;

import androidx.security.crypto.MasterKey;
import h6.q0;
import j7.u0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class i implements m {
    private static final byte[] x = {73, 68, 51};
    private final boolean a;
    private final h6.b0 b;
    private final h6.c0 c;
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

    private void d() {
        com.google.common.base.s.s(this.h);
        q0.i(this.v);
        q0.i(this.i);
    }

    private void e(h6.c0 c0Var) {
        if (c0Var.a() == 0) {
            return;
        }
        this.b.a[0] = c0Var.f()[c0Var.g()];
        this.b.p(2);
        int iH = this.b.h(4);
        int i = this.p;
        if (i != -1 && iH != i) {
            o();
            return;
        }
        if (!this.n) {
            this.n = true;
            this.o = this.q;
            this.p = iH;
        }
        r();
    }

    private boolean f(h6.c0 c0Var, int i) {
        c0Var.f0(i + 1);
        if (!u(c0Var, this.b.a, 1)) {
            return false;
        }
        this.b.p(4);
        int iH = this.b.h(1);
        int i2 = this.o;
        if (i2 != -1 && iH != i2) {
            return false;
        }
        if (this.p != -1) {
            if (!u(c0Var, this.b.a, 1)) {
                return true;
            }
            this.b.p(2);
            if (this.b.h(4) != this.p) {
                return false;
            }
            c0Var.f0(i + 2);
        }
        if (!u(c0Var, this.b.a, 4)) {
            return true;
        }
        this.b.p(14);
        int iH2 = this.b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrF = c0Var.f();
        int iJ = c0Var.j();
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
            return j((byte) -1, bArrF[i4]) && ((bArrF[i4] & 8) >> 3) == iH;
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

    private boolean g(h6.c0 c0Var, byte[] bArr, int i) {
        int iMin = Math.min(c0Var.a(), i - this.k);
        c0Var.u(bArr, this.k, iMin);
        int i2 = this.k + iMin;
        this.k = i2;
        return i2 == i;
    }

    private void h(h6.c0 c0Var) {
        byte[] bArrF = c0Var.f();
        int iG = c0Var.g();
        int iJ = c0Var.j();
        while (iG < iJ) {
            int i = iG + 1;
            byte b = bArrF[iG];
            int i2 = b & 255;
            if (this.l == 512 && j((byte) -1, (byte) i2) && (this.n || f(c0Var, iG - 1))) {
                this.q = (b & 8) >> 3;
                this.m = (b & 1) == 0;
                if (this.n) {
                    r();
                } else {
                    p();
                }
                c0Var.f0(i);
                return;
            }
            int i3 = this.l;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.l = 768;
            } else if (i4 == 511) {
                this.l = 512;
            } else if (i4 == 836) {
                this.l = 1024;
            } else if (i4 == 1075) {
                s();
                c0Var.f0(i);
                return;
            } else if (i3 != 256) {
                this.l = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            }
            iG = i;
        }
        c0Var.f0(iG);
    }

    private boolean j(byte b, byte b2) {
        return k(((b & 255) << 8) | (b2 & 255));
    }

    public static boolean k(int i) {
        return (i & 65526) == 65520;
    }

    private void l() throws e6.w {
        this.b.p(0);
        if (this.r) {
            this.b.r(10);
        } else {
            int i = 2;
            int iH = this.b.h(2) + 1;
            if (iH != 2) {
                h6.t.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i = iH;
            }
            this.b.r(5);
            byte[] bArrB = j7.a.b(i, this.p, this.b.h(3));
            j7.a.b bVarF = j7.a.f(bArrB);
            androidx.media3.common.a aVarP = new androidx.media3.common.a.b().j0(this.g).W(this.f).y0("audio/mp4a-latm").U(bVarF.c).T(bVarF.b).z0(bVarF.a).k0(Collections.singletonList(bArrB)).n0(this.d).w0(this.e).P();
            this.s = 1024000000 / ((long) aVarP.H);
            this.h.d(aVarP);
            this.r = true;
        }
        this.b.r(4);
        int iH2 = this.b.h(13);
        int i2 = iH2 - 7;
        if (this.m) {
            i2 = iH2 - 9;
        }
        t(this.h, this.s, 0, i2);
    }

    private void m() {
        this.i.e(this.c, 10);
        this.c.f0(6);
        t(this.i, 0L, 10, this.c.P() + 10);
    }

    private void n(h6.c0 c0Var) {
        int iMin = Math.min(c0Var.a(), this.t - this.k);
        this.v.e(c0Var, iMin);
        int i = this.k + iMin;
        this.k = i;
        if (i == this.t) {
            com.google.common.base.s.y(this.u != -9223372036854775807L);
            this.v.c(this.u, 1, this.t, 0, null);
            this.u += this.w;
            q();
        }
    }

    private void o() {
        this.n = false;
        q();
    }

    private void p() {
        this.j = 1;
        this.k = 0;
    }

    private void q() {
        this.j = 0;
        this.k = 0;
        this.l = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
    }

    private void r() {
        this.j = 3;
        this.k = 0;
    }

    private void s() {
        this.j = 2;
        this.k = x.length;
        this.t = 0;
        this.c.f0(0);
    }

    private void t(u0 u0Var, long j, int i, int i2) {
        this.j = 4;
        this.k = i;
        this.v = u0Var;
        this.w = j;
        this.t = i2;
    }

    private boolean u(h6.c0 c0Var, byte[] bArr, int i) {
        if (c0Var.a() < i) {
            return false;
        }
        c0Var.u(bArr, 0, i);
        return true;
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) throws e6.w {
        d();
        while (c0Var.a() > 0) {
            int i = this.j;
            if (i == 0) {
                h(c0Var);
            } else if (i == 1) {
                e(c0Var);
            } else if (i != 2) {
                if (i == 3) {
                    if (g(c0Var, this.b.a, this.m ? 7 : 5)) {
                        l();
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    n(c0Var);
                }
            } else if (g(c0Var, this.c.f(), 10)) {
                m();
            }
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        this.g = dVar.b();
        u0 u0VarTrack = sVar.track(dVar.c(), 1);
        this.h = u0VarTrack;
        this.v = u0VarTrack;
        if (!this.a) {
            this.i = new j7.o();
            return;
        }
        dVar.a();
        u0 u0VarTrack2 = sVar.track(dVar.c(), 5);
        this.i = u0VarTrack2;
        u0VarTrack2.d(new androidx.media3.common.a.b().j0(dVar.b()).W(this.f).y0("application/id3").P());
    }

    @Override // q8.m
    public void c(boolean z) {
    }

    public long i() {
        return this.s;
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        this.u = j;
    }

    @Override // q8.m
    public void seek() {
        this.u = -9223372036854775807L;
        o();
    }

    public i(boolean z, String str, int i, String str2) {
        this.b = new h6.b0(new byte[7]);
        this.c = new h6.c0(Arrays.copyOf(x, 10));
        this.o = -1;
        this.p = -1;
        this.s = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
        q();
    }
}
