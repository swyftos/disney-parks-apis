package q8;

import androidx.recyclerview.widget.RecyclerView;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class t implements m {
    private final h6.c0 a;
    private final j7.j0.a b;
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

    private void d(h6.c0 c0Var) {
        byte[] bArrF = c0Var.f();
        int iJ = c0Var.j();
        for (int iG = c0Var.g(); iG < iJ; iG++) {
            byte b = bArrF[iG];
            boolean z = (b & 255) == 255;
            boolean z2 = this.k && (b & 224) == 224;
            this.k = z;
            if (z2) {
                c0Var.f0(iG + 1);
                this.k = false;
                this.a.f()[1] = bArrF[iG];
                this.i = 2;
                this.h = 1;
                return;
            }
        }
        c0Var.f0(iJ);
    }

    private void e(h6.c0 c0Var) {
        int iMin = Math.min(c0Var.a(), this.m - this.i);
        this.f.e(c0Var, iMin);
        int i = this.i + iMin;
        this.i = i;
        if (i < this.m) {
            return;
        }
        com.google.common.base.s.y(this.n != -9223372036854775807L);
        this.f.c(this.n, 1, this.m, 0, null);
        this.n += this.l;
        this.i = 0;
        this.h = 0;
    }

    private void f(h6.c0 c0Var) {
        int iMin = Math.min(c0Var.a(), 4 - this.i);
        c0Var.u(this.a.f(), this.i, iMin);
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
        j7.j0.a aVar = this.b;
        this.m = aVar.c;
        if (!this.j) {
            this.l = (((long) aVar.g) * 1000000) / ((long) aVar.d);
            this.f.d(new androidx.media3.common.a.b().j0(this.g).W(this.e).y0(this.b.b).o0(RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT).T(this.b.e).z0(this.b.d).n0(this.c).w0(this.d).P());
            this.j = true;
        }
        this.a.f0(0);
        this.f.e(this.a, 4);
        this.h = 2;
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) {
        com.google.common.base.s.s(this.f);
        while (c0Var.a() > 0) {
            int i = this.h;
            if (i == 0) {
                d(c0Var);
            } else if (i == 1) {
                f(c0Var);
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                e(c0Var);
            }
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        this.g = dVar.b();
        this.f = sVar.track(dVar.c(), 1);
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
        this.k = false;
        this.n = -9223372036854775807L;
    }

    public t(String str, int i, String str2) {
        this.h = 0;
        h6.c0 c0Var = new h6.c0(4);
        this.a = c0Var;
        c0Var.f()[0] = -1;
        this.b = new j7.j0.a();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
