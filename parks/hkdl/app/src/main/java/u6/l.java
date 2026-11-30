package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private long c = -9223372036854775807L;
    private long d = 0;
    private int e = -1;

    public l(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.c = j;
        this.d = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        this.c = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        int iB;
        p.s(this.b);
        int i2 = this.e;
        if (i2 != -1 && i != (iB = t6.a.b(i2))) {
            v.h("RtpPcmReader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
        }
        long jA = m.a(this.d, j, this.c, this.a.b);
        int iA = e0Var.a();
        this.b.a(e0Var, iA);
        this.b.b(jA, 1, iA, 0, null);
        this.e = i;
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 1);
        this.b = u0VarD;
        u0VarD.g(this.a.c);
    }
}
