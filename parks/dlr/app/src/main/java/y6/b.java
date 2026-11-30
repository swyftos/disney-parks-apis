package y6;

import com.google.common.base.s;
import h6.b0;
import h6.c0;
import h6.q0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class b implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private final b0 b = new b0();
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
        String str = (String) s.s((String) hVar.d.get("mode"));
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

    private static void d(u0 u0Var, long j, int i) {
        u0Var.c(j, 1, i, 0, null);
    }

    @Override // y6.k
    public void a(long j, int i) {
        this.g = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        s.s(this.h);
        short sM = c0Var.M();
        int i2 = sM / this.f;
        long jA = m.a(this.i, j, this.g, this.c);
        this.b.m(c0Var);
        if (i2 == 1) {
            int iH = this.b.h(this.d);
            this.b.r(this.e);
            this.h.e(c0Var, c0Var.a());
            if (z) {
                d(this.h, jA, iH);
                return;
            }
            return;
        }
        c0Var.g0((sM + 7) / 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int iH2 = this.b.h(this.d);
            this.b.r(this.e);
            this.h.e(c0Var, iH2);
            d(this.h, jA, iH2);
            jA += q0.j1(i2, 1000000L, this.c);
        }
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 1);
        this.h = u0VarTrack;
        u0VarTrack.d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.g = j;
        this.i = j2;
    }
}
