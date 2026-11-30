package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private int c;
    private long d = -9223372036854775807L;
    private int e = -1;
    private long f;
    private int g;

    public i(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private static int d(c0 c0Var) {
        int iC = com.google.common.primitives.b.c(c0Var.f(), new byte[]{0, 0, 1, -74});
        if (iC != -1) {
            c0Var.f0(iC + 4);
            if ((c0Var.q() >> 6) == 0) {
                return 1;
            }
        }
        return 0;
    }

    @Override // y6.k
    public void a(long j, int i) {
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        int iB;
        s.s(this.b);
        int i2 = this.e;
        if (i2 != -1 && i != (iB = x6.a.b(i2))) {
            t.h("RtpMpeg4Reader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iB), Integer.valueOf(i)));
        }
        int iA = c0Var.a();
        this.b.e(c0Var, iA);
        if (this.g == 0) {
            this.c = d(c0Var);
        }
        this.g += iA;
        if (z) {
            if (this.d == -9223372036854775807L) {
                this.d = j;
            }
            this.b.c(m.a(this.f, j, this.d, 90000), this.c, this.g, 0, null);
            this.g = 0;
        }
        this.e = i;
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 2);
        this.b = u0VarTrack;
        ((u0) q0.i(u0VarTrack)).d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.d = j;
        this.f = j2;
        this.g = 0;
    }
}
