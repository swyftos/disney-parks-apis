package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d implements k {
    private static final int[] h = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] i = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private final androidx.media3.exoplayer.rtsp.h a;
    private final boolean b;
    private final int c;
    private u0 d;
    private long e = -9223372036854775807L;
    private int g = -1;
    private long f = 0;

    public d(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
        this.b = "audio/amr-wb".equals(p.s(hVar.c.o));
        this.c = hVar.b;
    }

    public static int e(int i2, boolean z) {
        p.m((i2 >= 0 && i2 <= 8) || i2 == 15, "Illegal AMR %s frame type %s", z ? "WB" : "NB", i2);
        return z ? i[i2] : h[i2];
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.e = j;
        this.f = j2;
    }

    @Override // u6.k
    public void b(long j, int i2) {
        this.e = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i2, boolean z) {
        int iB;
        p.s(this.d);
        int i3 = this.g;
        if (i3 != -1 && i2 != (iB = t6.a.b(i3))) {
            v.h("RtpAmrReader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i2)}));
        }
        e0Var.g0(1);
        int iE = e((e0Var.q() >> 3) & 15, this.b);
        int iA = e0Var.a();
        p.e(iA == iE, "compound payload not supported currently");
        this.d.a(e0Var, iA);
        this.d.b(m.a(this.f, j, this.e, this.c), 1, iA, 0, null);
        this.g = i2;
    }

    @Override // u6.k
    public void d(s sVar, int i2) {
        u0 u0VarD = sVar.d(i2, 1);
        this.d = u0VarD;
        u0VarD.g(this.a.c);
    }
}
