package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import x5.w;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g implements k {
    private final androidx.media3.exoplayer.rtsp.h c;
    private u0 d;
    private int e;
    private int h;
    private long i;
    boolean j;
    private final e0 a = new e0();
    private final e0 b = new e0(a6.g.a);
    private long f = -9223372036854775807L;
    private int g = -1;

    public g(androidx.media3.exoplayer.rtsp.h hVar) {
        this.c = hVar;
    }

    private static int e(int i) {
        return (i == 19 || i == 20) ? 1 : 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void f(e0 e0Var) throws w {
        e0Var.f0(2);
        int i = 0;
        while (e0Var.a() > 2) {
            int iY = e0Var.Y();
            int i2 = a6.g.i(e0Var.f(), e0Var.g() - 3);
            if (e0Var.a() < iY) {
                throw w.c("Malformed Aggregation Packet. NAL unit size exceeds packet size.", (Throwable) null);
            }
            this.h += j();
            this.d.a(e0Var, iY);
            this.h += iY;
            this.e |= e(i2);
            i++;
        }
        if (e0Var.a() > 0) {
            throw w.c("Malformed Aggregation Packet. Packet size exceeds NAL unit size.", (Throwable) null);
        }
        if (i < 2) {
            throw w.c("Aggregation Packet must contain at least 2 NAL units.", (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void g(e0 e0Var, int i) throws w {
        if (e0Var.f().length < 3) {
            throw w.c("Malformed FU header.", (Throwable) null);
        }
        int i2 = e0Var.f()[1] & 7;
        byte b = e0Var.f()[2];
        int i3 = b & 63;
        boolean z = (b & 128) > 0;
        boolean z2 = (b & 64) > 0;
        if (z) {
            i();
            this.h += j();
            this.a.c0((byte[]) e0Var.f().clone());
            this.a.f()[1] = (byte) ((i3 << 1) & 127);
            this.a.f()[2] = (byte) i2;
            this.a.f0(1);
        } else {
            if (this.j) {
                return;
            }
            int i4 = (this.g + 1) % 65535;
            if (i != i4) {
                this.j = true;
                v.h("RtpH265Reader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{Integer.valueOf(i4), Integer.valueOf(i)}));
                return;
            } else {
                this.a.c0(e0Var.f());
                this.a.f0(3);
            }
        }
        int iA = this.a.a();
        this.d.a(this.a, iA);
        this.h += iA;
        if (z2) {
            this.e = e(i3);
        }
    }

    private void h(e0 e0Var) {
        int iA = e0Var.a();
        this.h += j();
        this.d.a(e0Var, iA);
        this.h += iA;
        this.e = e((e0Var.f()[0] >> 1) & 63);
    }

    private void i() {
        this.j = false;
        this.h = 0;
    }

    private int j() {
        this.b.f0(0);
        int iA = this.b.a();
        ((u0) p.s(this.d)).a(this.b, iA);
        return iA;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.f = j;
        this.h = 0;
        this.i = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) throws w {
        if (e0Var.f().length == 0) {
            throw w.c("Empty RTP data packet.", (Throwable) null);
        }
        int i2 = (e0Var.f()[0] >> 1) & 63;
        p.s(this.d);
        if (i2 != 49) {
            i();
        }
        if (i2 >= 0 && i2 < 48) {
            h(e0Var);
        } else if (i2 == 48) {
            f(e0Var);
        } else {
            if (i2 != 49) {
                throw w.c(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i2)), (Throwable) null);
            }
            g(e0Var, i);
        }
        if (this.f == -9223372036854775807L) {
            this.f = j;
        }
        if (z && !this.j) {
            this.d.b(m.a(this.i, j, this.f, 90000), this.e, this.h, 0, null);
        }
        this.g = i;
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.d = u0VarD;
        u0VarD.g(this.c.c);
    }
}
