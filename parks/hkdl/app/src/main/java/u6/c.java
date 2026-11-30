package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.d0;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 c;
    private int d;
    private long f;
    private long g;
    private final d0 b = new d0();
    private long e = -9223372036854775807L;

    public c(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private void e() {
        if (this.d > 0) {
            f();
        }
    }

    private void f() {
        ((u0) t0.i(this.c)).b(this.f, 1, this.d, 0, null);
        this.d = 0;
    }

    private void g(e0 e0Var, boolean z, int i, long j) {
        int iA = e0Var.a();
        ((u0) p.s(this.c)).a(e0Var, iA);
        this.d += iA;
        this.f = j;
        if (z && i == 3) {
            f();
        }
    }

    private void h(e0 e0Var, int i, long j) {
        this.b.n(e0Var.f());
        this.b.s(2);
        long j2 = j;
        for (int i2 = 0; i2 < i; i2++) {
            e7.b.C0157b c0157bF = e7.b.f(this.b);
            ((u0) p.s(this.c)).a(e0Var, c0157bF.e);
            ((u0) t0.i(this.c)).b(j2, 1, c0157bF.e, 0, null);
            j2 += ((long) (c0157bF.f / c0157bF.c)) * 1000000;
            this.b.s(c0157bF.e);
        }
    }

    private void i(e0 e0Var, long j) {
        int iA = e0Var.a();
        ((u0) p.s(this.c)).a(e0Var, iA);
        ((u0) t0.i(this.c)).b(j, 1, iA, 0, null);
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.e = j;
        this.g = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        p.y(this.e == -9223372036854775807L);
        this.e = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        int iQ = e0Var.Q() & 3;
        int iQ2 = e0Var.Q() & 255;
        long jA = m.a(this.g, j, this.e, this.a.b);
        if (iQ == 0) {
            e();
            if (iQ2 == 1) {
                i(e0Var, jA);
                return;
            } else {
                h(e0Var, iQ2, jA);
                return;
            }
        }
        if (iQ == 1 || iQ == 2) {
            e();
        } else if (iQ != 3) {
            throw new IllegalArgumentException(String.valueOf(iQ));
        }
        g(e0Var, z, iQ, jA);
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 1);
        this.c = u0VarD;
        u0VarD.g(this.a.c);
    }
}
