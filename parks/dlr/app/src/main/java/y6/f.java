package y6;

import com.google.common.base.s;
import e6.w;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class f implements k {
    private final androidx.media3.exoplayer.rtsp.h c;
    private u0 d;
    private int e;
    private int h;
    private long i;
    boolean j;
    private final c0 b = new c0(i6.g.a);
    private final c0 a = new c0();
    private long f = -9223372036854775807L;
    private int g = -1;

    public f(androidx.media3.exoplayer.rtsp.h hVar) {
        this.c = hVar;
    }

    private static int d(int i) {
        return i == 5 ? 1 : 0;
    }

    private void e(c0 c0Var, int i) {
        byte b = c0Var.f()[0];
        byte b2 = c0Var.f()[1];
        int i2 = (b & 224) | (b2 & 31);
        boolean z = (b2 & 128) > 0;
        boolean z2 = (b2 & 64) > 0;
        if (z) {
            h();
            this.h += i();
            c0Var.f()[1] = (byte) i2;
            this.a.c0(c0Var.f());
            this.a.f0(1);
        } else {
            if (this.j) {
                return;
            }
            int iB = x6.a.b(this.g);
            if (i != iB) {
                this.j = true;
                t.h("RtpH264Reader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iB), Integer.valueOf(i)));
                return;
            } else {
                this.a.c0(c0Var.f());
                this.a.f0(2);
            }
        }
        int iA = this.a.a();
        this.d.e(this.a, iA);
        this.h += iA;
        if (z2) {
            this.e = d(i2 & 31);
        }
    }

    private void f(c0 c0Var) {
        int iA = c0Var.a();
        this.h += i();
        this.d.e(c0Var, iA);
        this.h += iA;
        this.e = d(c0Var.f()[0] & 31);
    }

    private void g(c0 c0Var) {
        c0Var.Q();
        while (c0Var.a() > 4) {
            int iY = c0Var.Y();
            this.h += i();
            this.d.e(c0Var, iY);
            this.h += iY;
        }
        this.e = 0;
    }

    private void h() {
        this.j = false;
        this.h = 0;
    }

    private int i() {
        this.b.f0(0);
        int iA = this.b.a();
        ((u0) s.s(this.d)).e(this.b, iA);
        return iA;
    }

    @Override // y6.k
    public void a(long j, int i) {
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) throws w {
        try {
            int i2 = c0Var.f()[0] & 31;
            s.s(this.d);
            if (i2 != 28) {
                h();
            }
            if (i2 > 0 && i2 < 24) {
                f(c0Var);
            } else if (i2 == 24) {
                g(c0Var);
            } else {
                if (i2 != 28) {
                    throw w.c(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)), null);
                }
                e(c0Var, i);
            }
            if (this.f == -9223372036854775807L) {
                this.f = j;
            }
            if (z && !this.j) {
                this.d.c(m.a(this.i, j, this.f, 90000), this.e, this.h, 0, null);
            }
            this.g = i;
        } catch (IndexOutOfBoundsException e) {
            throw w.c(null, e);
        }
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 2);
        this.d = u0VarTrack;
        ((u0) q0.i(u0VarTrack)).d(this.c.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.f = j;
        this.h = 0;
        this.i = j2;
    }
}
