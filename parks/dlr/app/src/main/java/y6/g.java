package y6;

import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.google.common.base.s;
import e6.w;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class g implements k {
    private final androidx.media3.exoplayer.rtsp.h c;
    private u0 d;
    private int e;
    private int h;
    private long i;
    boolean j;
    private final c0 a = new c0();
    private final c0 b = new c0(i6.g.a);
    private long f = -9223372036854775807L;
    private int g = -1;

    public g(androidx.media3.exoplayer.rtsp.h hVar) {
        this.c = hVar;
    }

    private static int d(int i) {
        return (i == 19 || i == 20) ? 1 : 0;
    }

    private void e(c0 c0Var) throws w {
        c0Var.f0(2);
        int i = 0;
        while (c0Var.a() > 2) {
            int iY = c0Var.Y();
            int i2 = i6.g.i(c0Var.f(), c0Var.g() - 3);
            if (c0Var.a() < iY) {
                throw w.c("Malformed Aggregation Packet. NAL unit size exceeds packet size.", null);
            }
            this.h += i();
            this.d.e(c0Var, iY);
            this.h += iY;
            this.e |= d(i2);
            i++;
        }
        if (c0Var.a() > 0) {
            throw w.c("Malformed Aggregation Packet. Packet size exceeds NAL unit size.", null);
        }
        if (i < 2) {
            throw w.c("Aggregation Packet must contain at least 2 NAL units.", null);
        }
    }

    private void f(c0 c0Var, int i) throws w {
        if (c0Var.f().length < 3) {
            throw w.c("Malformed FU header.", null);
        }
        int i2 = c0Var.f()[1] & 7;
        byte b = c0Var.f()[2];
        int i3 = b & 63;
        boolean z = (b & 128) > 0;
        boolean z2 = (b & 64) > 0;
        if (z) {
            h();
            this.h += i();
            this.a.c0((byte[]) c0Var.f().clone());
            this.a.f()[1] = (byte) ((i3 << 1) & SignalFilter.MAX_RSSI);
            this.a.f()[2] = (byte) i2;
            this.a.f0(1);
        } else {
            if (this.j) {
                return;
            }
            int i4 = (this.g + 1) % 65535;
            if (i != i4) {
                this.j = true;
                t.h("RtpH265Reader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i4), Integer.valueOf(i)));
                return;
            } else {
                this.a.c0(c0Var.f());
                this.a.f0(3);
            }
        }
        int iA = this.a.a();
        this.d.e(this.a, iA);
        this.h += iA;
        if (z2) {
            this.e = d(i3);
        }
    }

    private void g(c0 c0Var) {
        int iA = c0Var.a();
        this.h += i();
        this.d.e(c0Var, iA);
        this.h += iA;
        this.e = d((c0Var.f()[0] >> 1) & 63);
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
        if (c0Var.f().length == 0) {
            throw w.c("Empty RTP data packet.", null);
        }
        int i2 = (c0Var.f()[0] >> 1) & 63;
        s.s(this.d);
        if (i2 != 49) {
            h();
        }
        if (i2 >= 0 && i2 < 48) {
            g(c0Var);
        } else if (i2 == 48) {
            e(c0Var);
        } else {
            if (i2 != 49) {
                throw w.c(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i2)), null);
            }
            f(c0Var, i);
        }
        if (this.f == -9223372036854775807L) {
            this.f = j;
        }
        if (z && !this.j) {
            this.d.c(m.a(this.i, j, this.f, 90000), this.e, this.h, 0, null);
        }
        this.g = i;
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 2);
        this.d = u0VarTrack;
        u0VarTrack.d(this.c.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.f = j;
        this.h = 0;
        this.i = j2;
    }
}
