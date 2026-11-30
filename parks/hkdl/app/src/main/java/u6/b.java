package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.d0;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private final d0 b = new d0();
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private long g;
    private u0 h;
    private long i;

    public b(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
        this.c = hVar.b;
        String str = (String) p.s((String) hVar.d.get("mode"));
        if (com.google.common.base.c.a(str, "AAC-hbr")) {
            this.d = 13;
            this.e = 3;
        } else {
            if (!com.google.common.base.c.a(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.d = 6;
            this.e = 2;
        }
        this.f = this.e + this.d;
    }

    private static void e(u0 u0Var, long j, int i) {
        u0Var.b(j, 1, i, 0, null);
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.g = j;
        this.i = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        this.g = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        p.s(this.h);
        short sM = e0Var.M();
        int i2 = sM / this.f;
        long jA = m.a(this.i, j, this.g, this.c);
        this.b.m(e0Var);
        if (i2 == 1) {
            int iH = this.b.h(this.d);
            this.b.r(this.e);
            this.h.a(e0Var, e0Var.a());
            if (z) {
                e(this.h, jA, iH);
                return;
            }
            return;
        }
        e0Var.g0((sM + 7) / 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int iH2 = this.b.h(this.d);
            this.b.r(this.e);
            this.h.a(e0Var, iH2);
            e(this.h, jA, iH2);
            jA += t0.k1(i2, 1000000L, this.c);
        }
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 1);
        this.h = u0VarD;
        u0VarD.g(this.a.c);
    }
}
