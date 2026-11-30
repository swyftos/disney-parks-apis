package u6;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    private void e() {
        u0 u0Var = (u0) p.s(this.b);
        long j = this.g;
        boolean z = this.l;
        u0Var.b(j, z ? 1 : 0, this.f, 0, null);
        this.f = -1;
        this.g = -9223372036854775807L;
        this.j = false;
    }

    private boolean f(e0 e0Var, int i) {
        int iQ = e0Var.Q();
        if ((iQ & 8) == 8) {
            if (this.j && this.f > 0) {
                e();
            }
            this.j = true;
        } else {
            if (!this.j) {
                v.h("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                return false;
            }
            int iB = t6.a.b(this.e);
            if (i < iB) {
                v.h("RtpVp9Reader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
                return false;
            }
        }
        if ((iQ & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0 && (e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0 && e0Var.a() < 1) {
            return false;
        }
        int i2 = iQ & 16;
        p.e(i2 == 0, "VP9 flexible mode is not supported.");
        if ((iQ & 32) != 0) {
            e0Var.g0(1);
            if (e0Var.a() < 1) {
                return false;
            }
            if (i2 == 0) {
                e0Var.g0(1);
            }
        }
        if ((iQ & 2) != 0) {
            int iQ2 = e0Var.Q();
            int i3 = (iQ2 >> 5) & 7;
            if ((iQ2 & 16) != 0) {
                int i4 = i3 + 1;
                if (e0Var.a() < i4 * 4) {
                    return false;
                }
                for (int i5 = 0; i5 < i4; i5++) {
                    this.h = e0Var.Y();
                    this.i = e0Var.Y();
                }
            }
            if ((iQ2 & 8) != 0) {
                int iQ3 = e0Var.Q();
                if (e0Var.a() < iQ3) {
                    return false;
                }
                for (int i10 = 0; i10 < iQ3; i10++) {
                    int iY = (e0Var.Y() & 12) >> 2;
                    if (e0Var.a() < iY) {
                        return false;
                    }
                    e0Var.g0(iY);
                }
            }
        }
        return true;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.c = j;
        this.f = -1;
        this.d = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        p.y(this.c == -9223372036854775807L);
        this.c = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        int i2;
        int i3;
        p.s(this.b);
        if (f(e0Var, i)) {
            if (this.f == -1 && this.j) {
                this.l = (e0Var.q() & 4) == 0;
            }
            if (!this.k && (i2 = this.h) != -1 && (i3 = this.i) != -1) {
                androidx.media3.common.a aVar = this.a.c;
                if (i2 != aVar.v || i3 != aVar.w) {
                    this.b.g(aVar.b().F0(this.h).h0(this.i).P());
                }
                this.k = true;
            }
            int iA = e0Var.a();
            this.b.a(e0Var, iA);
            int i4 = this.f;
            if (i4 == -1) {
                this.f = iA;
            } else {
                this.f = i4 + iA;
            }
            this.g = m.a(this.d, j, this.c, 90000);
            if (z) {
                e();
            }
            this.e = i;
        }
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.b = u0VarD;
        u0VarD.g(this.a.c);
    }
}
