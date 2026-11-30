package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    private void d() {
        u0 u0Var = (u0) s.s(this.b);
        long j = this.k;
        boolean z = this.h;
        u0Var.c(j, z ? 1 : 0, this.d, 0, null);
        this.d = 0;
        this.k = -9223372036854775807L;
        this.h = false;
        this.l = false;
    }

    private void e(c0 c0Var, boolean z) {
        int iG = c0Var.g();
        if (((c0Var.S() >> 10) & 63) != 32) {
            c0Var.f0(iG);
            this.h = false;
            return;
        }
        int iQ = c0Var.q();
        int i = (iQ >> 1) & 1;
        if (!z && i == 0) {
            int i2 = (iQ >> 2) & 7;
            if (i2 == 1) {
                this.f = 128;
                this.g = 96;
            } else {
                int i3 = i2 - 2;
                this.f = 176 << i3;
                this.g = 144 << i3;
            }
        }
        c0Var.f0(iG);
        this.h = i == 0;
    }

    @Override // y6.k
    public void a(long j, int i) {
        s.y(this.c == -9223372036854775807L);
        this.c = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        s.s(this.b);
        int iG = c0Var.g();
        int iY = c0Var.Y();
        boolean z2 = (iY & 1024) > 0;
        if ((iY & 512) != 0 || (iY & 504) != 0 || (iY & 7) != 0) {
            t.h("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
            return;
        }
        if (z2) {
            if (this.l && this.d > 0) {
                d();
            }
            this.l = true;
            if ((c0Var.q() & 252) < 128) {
                t.h("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                return;
            } else {
                c0Var.f()[iG] = 0;
                c0Var.f()[iG + 1] = 0;
                c0Var.f0(iG);
            }
        } else {
            if (!this.l) {
                t.h("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                return;
            }
            int iB = x6.a.b(this.e);
            if (i < iB) {
                t.h("RtpH263Reader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iB), Integer.valueOf(i)));
                return;
            }
        }
        if (this.d == 0) {
            e(c0Var, this.i);
            if (!this.i && this.h) {
                int i2 = this.f;
                androidx.media3.common.a aVar = this.a.c;
                if (i2 != aVar.v || this.g != aVar.w) {
                    this.b.d(aVar.b().F0(this.f).h0(this.g).P());
                }
                this.i = true;
            }
        }
        int iA = c0Var.a();
        this.b.e(c0Var, iA);
        this.d += iA;
        this.k = m.a(this.j, j, this.c, 90000);
        if (z) {
            d();
        }
        this.e = i;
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
        this.d = 0;
        this.j = j2;
    }
}
