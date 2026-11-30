package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class l implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private long c = -9223372036854775807L;
    private long d = 0;
    private int e = -1;

    public l(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    @Override // y6.k
    public void a(long j, int i) {
        this.c = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        int iB;
        s.s(this.b);
        int i2 = this.e;
        if (i2 != -1 && i != (iB = x6.a.b(i2))) {
            t.h("RtpPcmReader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iB), Integer.valueOf(i)));
        }
        long jA = m.a(this.d, j, this.c, this.a.b);
        int iA = c0Var.a();
        this.b.e(c0Var, iA);
        this.b.c(jA, 1, iA, 0, null);
        this.e = i;
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 1);
        this.b = u0VarTrack;
        u0VarTrack.d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.c = j;
        this.d = j2;
    }
}
