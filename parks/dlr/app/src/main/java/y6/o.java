package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class o implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private boolean j;
    private boolean k;
    private boolean l;
    private long c = -9223372036854775807L;
    private int f = -1;
    private long g = -9223372036854775807L;
    private long d = 0;
    private int e = -1;
    private int h = -1;
    private int i = -1;

    public o(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private void d() {
        u0 u0Var = (u0) s.s(this.b);
        long j = this.g;
        boolean z = this.l;
        u0Var.c(j, z ? 1 : 0, this.f, 0, null);
        this.f = -1;
        this.g = -9223372036854775807L;
        this.j = false;
    }

    private boolean e(c0 c0Var, int i) {
        int iQ = c0Var.Q();
        if ((iQ & 8) == 8) {
            if (this.j && this.f > 0) {
                d();
            }
            this.j = true;
        } else {
            if (!this.j) {
                t.h("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                return false;
            }
            int iB = x6.a.b(this.e);
            if (i < iB) {
                t.h("RtpVp9Reader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iB), Integer.valueOf(i)));
                return false;
            }
        }
        if ((iQ & 128) != 0 && (c0Var.Q() & 128) != 0 && c0Var.a() < 1) {
            return false;
        }
        int i2 = iQ & 16;
        s.e(i2 == 0, "VP9 flexible mode is not supported.");
        if ((iQ & 32) != 0) {
            c0Var.g0(1);
            if (c0Var.a() < 1) {
                return false;
            }
            if (i2 == 0) {
                c0Var.g0(1);
            }
        }
        if ((iQ & 2) != 0) {
            int iQ2 = c0Var.Q();
            int i3 = (iQ2 >> 5) & 7;
            if ((iQ2 & 16) != 0) {
                int i4 = i3 + 1;
                if (c0Var.a() < i4 * 4) {
                    return false;
                }
                for (int i5 = 0; i5 < i4; i5++) {
                    this.h = c0Var.Y();
                    this.i = c0Var.Y();
                }
            }
            if ((iQ2 & 8) != 0) {
                int iQ3 = c0Var.Q();
                if (c0Var.a() < iQ3) {
                    return false;
                }
                for (int i10 = 0; i10 < iQ3; i10++) {
                    int iY = (c0Var.Y() & 12) >> 2;
                    if (c0Var.a() < iY) {
                        return false;
                    }
                    c0Var.g0(iY);
                }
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
        int i2;
        int i3;
        s.s(this.b);
        if (e(c0Var, i)) {
            if (this.f == -1 && this.j) {
                this.l = (c0Var.q() & 4) == 0;
            }
            if (!this.k && (i2 = this.h) != -1 && (i3 = this.i) != -1) {
                androidx.media3.common.a aVar = this.a.c;
                if (i2 != aVar.v || i3 != aVar.w) {
                    this.b.d(aVar.b().F0(this.h).h0(this.i).P());
                }
                this.k = true;
            }
            int iA = c0Var.a();
            this.b.e(c0Var, iA);
            int i4 = this.f;
            if (i4 == -1) {
                this.f = iA;
            } else {
                this.f = i4 + iA;
            }
            this.g = m.a(this.d, j, this.c, 90000);
            if (z) {
                d();
            }
            this.e = i;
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
        this.f = -1;
        this.d = j2;
    }
}
