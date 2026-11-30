package u6;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    private void e() {
        u0 u0Var = (u0) p.s(this.b);
        long j = this.f;
        boolean z = this.i;
        u0Var.b(j, z ? 1 : 0, this.e, 0, null);
        this.e = -1;
        this.f = -9223372036854775807L;
        this.h = false;
    }

    private boolean f(e0 e0Var, int i) {
        int iQ = e0Var.Q();
        if ((iQ & 16) == 16 && (iQ & 7) == 0) {
            if (this.h && this.e > 0) {
                e();
            }
            this.h = true;
        } else {
            if (!this.h) {
                v.h("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return false;
            }
            int iB = t6.a.b(this.d);
            if (i < iB) {
                v.h("RtpVP8Reader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
                return false;
            }
        }
        if ((iQ & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
            int iQ2 = e0Var.Q();
            if ((iQ2 & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0 && (e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
                e0Var.g0(1);
            }
            if ((iQ2 & 64) != 0) {
                e0Var.g0(1);
            }
            if ((iQ2 & 32) != 0 || (iQ2 & 16) != 0) {
                e0Var.g0(1);
            }
        }
        return true;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.c = j;
        this.e = -1;
        this.g = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        p.y(this.c == -9223372036854775807L);
        this.c = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        p.s(this.b);
        if (f(e0Var, i)) {
            if (this.e == -1 && this.h) {
                this.i = (e0Var.q() & 1) == 0;
            }
            if (!this.j) {
                int iG = e0Var.g();
                e0Var.f0(iG + 6);
                int I = e0Var.I() & 16383;
                int I2 = e0Var.I() & 16383;
                e0Var.f0(iG);
                androidx.media3.common.a aVar = this.a.c;
                if (I != aVar.v || I2 != aVar.w) {
                    this.b.g(aVar.b().F0(I).h0(I2).P());
                }
                this.j = true;
            }
            int iA = e0Var.a();
            this.b.a(e0Var, iA);
            int i2 = this.e;
            if (i2 == -1) {
                this.e = iA;
            } else {
                this.e = i2 + iA;
            }
            this.f = m.a(this.g, j, this.c, 90000);
            if (z) {
                e();
            }
            this.d = i;
        }
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.b = u0VarD;
        u0VarD.g(this.a.c);
    }
}
