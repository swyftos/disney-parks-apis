package u6;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private int d;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private long k;
    private boolean l;
    private long c = -9223372036854775807L;
    private int e = -1;

    public e(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private void e() {
        u0 u0Var = (u0) p.s(this.b);
        long j = this.k;
        boolean z = this.h;
        u0Var.b(j, z ? 1 : 0, this.d, 0, null);
        this.d = 0;
        this.k = -9223372036854775807L;
        this.h = false;
        this.l = false;
    }

    private void f(e0 e0Var, boolean z) {
        int iG = e0Var.g();
        if (((e0Var.S() >> 10) & 63) != 32) {
            e0Var.f0(iG);
            this.h = false;
            return;
        }
        int iQ = e0Var.q();
        int i = (iQ >> 1) & 1;
        if (!z && i == 0) {
            int i2 = (iQ >> 2) & 7;
            if (i2 == 1) {
                this.f = BmTrackAnimation.TRACK_MOVE_FORWARD;
                this.g = 96;
            } else {
                int i3 = i2 - 2;
                this.f = 176 << i3;
                this.g = 144 << i3;
            }
        }
        e0Var.f0(iG);
        this.h = i == 0;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.c = j;
        this.d = 0;
        this.j = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        p.y(this.c == -9223372036854775807L);
        this.c = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        p.s(this.b);
        int iG = e0Var.g();
        int iY = e0Var.Y();
        boolean z2 = (iY & BmLocated.HALF_TOP) > 0;
        if ((iY & 512) != 0 || (iY & 504) != 0 || (iY & 7) != 0) {
            v.h("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
            return;
        }
        if (z2) {
            if (this.l && this.d > 0) {
                e();
            }
            this.l = true;
            if ((e0Var.q() & 252) < 128) {
                v.h("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                return;
            } else {
                e0Var.f()[iG] = 0;
                e0Var.f()[iG + 1] = 0;
                e0Var.f0(iG);
            }
        } else {
            if (!this.l) {
                v.h("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                return;
            }
            int iB = t6.a.b(this.e);
            if (i < iB) {
                v.h("RtpH263Reader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
                return;
            }
        }
        if (this.d == 0) {
            f(e0Var, this.i);
            if (!this.i && this.h) {
                int i2 = this.f;
                androidx.media3.common.a aVar = this.a.c;
                if (i2 != aVar.v || this.g != aVar.w) {
                    this.b.g(aVar.b().F0(this.f).h0(this.g).P());
                }
                this.i = true;
            }
        }
        int iA = e0Var.a();
        this.b.a(e0Var, iA);
        this.d += iA;
        this.k = m.a(this.j, j, this.c, 90000);
        if (z) {
            e();
        }
        this.e = i;
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.b = u0VarD;
        u0VarD.g(this.a.c);
    }
}
