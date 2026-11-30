package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class n implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private long c = -9223372036854775807L;
    private int d = -1;
    private int e = -1;
    private long f = -9223372036854775807L;
    private long g = 0;
    private boolean h;
    private boolean i;
    private boolean j;

    public n(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private void d() {
        u0 u0Var = (u0) s.s(this.b);
        long j = this.f;
        boolean z = this.i;
        u0Var.c(j, z ? 1 : 0, this.e, 0, null);
        this.e = -1;
        this.f = -9223372036854775807L;
        this.h = false;
    }

    private boolean e(c0 c0Var, int i) {
        int iQ = c0Var.Q();
        if ((iQ & 16) == 16 && (iQ & 7) == 0) {
            if (this.h && this.e > 0) {
                d();
            }
            this.h = true;
        } else {
            if (!this.h) {
                t.h("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return false;
            }
            int iB = x6.a.b(this.d);
            if (i < iB) {
                t.h("RtpVP8Reader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iB), Integer.valueOf(i)));
                return false;
            }
        }
        if ((iQ & 128) != 0) {
            int iQ2 = c0Var.Q();
            if ((iQ2 & 128) != 0 && (c0Var.Q() & 128) != 0) {
                c0Var.g0(1);
            }
            if ((iQ2 & 64) != 0) {
                c0Var.g0(1);
            }
            if ((iQ2 & 32) != 0 || (iQ2 & 16) != 0) {
                c0Var.g0(1);
            }
        }
        return true;
    }

    @Override // y6.k
    public void a(long j, int i) {
        s.y(this.c == -9223372036854775807L);
        this.c = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        s.s(this.b);
        if (e(c0Var, i)) {
            if (this.e == -1 && this.h) {
                this.i = (c0Var.q() & 1) == 0;
            }
            if (!this.j) {
                int iG = c0Var.g();
                c0Var.f0(iG + 6);
                int I = c0Var.I() & 16383;
                int I2 = c0Var.I() & 16383;
                c0Var.f0(iG);
                androidx.media3.common.a aVar = this.a.c;
                if (I != aVar.v || I2 != aVar.w) {
                    this.b.d(aVar.b().F0(I).h0(I2).P());
                }
                this.j = true;
            }
            int iA = c0Var.a();
            this.b.e(c0Var, iA);
            int i2 = this.e;
            if (i2 == -1) {
                this.e = iA;
            } else {
                this.e = i2 + iA;
            }
            this.f = m.a(this.g, j, this.c, 90000);
            if (z) {
                d();
            }
            this.d = i;
        }
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 2);
        this.b = u0VarTrack;
        u0VarTrack.d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.c = j;
        this.e = -1;
        this.g = j2;
    }
}
