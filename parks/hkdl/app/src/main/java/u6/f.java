package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import x5.w;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f implements k {
    private final androidx.media3.exoplayer.rtsp.h c;
    private u0 d;
    private int e;
    private int h;
    private long i;
    boolean j;
    private final e0 b = new e0(a6.g.a);
    private final e0 a = new e0();
    private long f = -9223372036854775807L;
    private int g = -1;

    public f(androidx.media3.exoplayer.rtsp.h hVar) {
        this.c = hVar;
    }

    private static int e(int i) {
        return i == 5 ? 1 : 0;
    }

    private void f(e0 e0Var, int i) {
        byte b = e0Var.f()[0];
        byte b2 = e0Var.f()[1];
        int i2 = (b & 224) | (b2 & 31);
        boolean z = (b2 & 128) > 0;
        boolean z2 = (b2 & 64) > 0;
        if (z) {
            i();
            this.h += j();
            e0Var.f()[1] = (byte) i2;
            this.a.c0(e0Var.f());
            this.a.f0(1);
        } else {
            if (this.j) {
                return;
            }
            int iB = t6.a.b(this.g);
            if (i != iB) {
                this.j = true;
                v.h("RtpH264Reader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
                return;
            } else {
                this.a.c0(e0Var.f());
                this.a.f0(2);
            }
        }
        int iA = this.a.a();
        this.d.a(this.a, iA);
        this.h += iA;
        if (z2) {
            this.e = e(i2 & 31);
        }
    }

    private void g(e0 e0Var) {
        int iA = e0Var.a();
        this.h += j();
        this.d.a(e0Var, iA);
        this.h += iA;
        this.e = e(e0Var.f()[0] & 31);
    }

    private void h(e0 e0Var) {
        e0Var.Q();
        while (e0Var.a() > 4) {
            int iY = e0Var.Y();
            this.h += j();
            this.d.a(e0Var, iY);
            this.h += iY;
        }
        this.e = 0;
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
        try {
            int i2 = e0Var.f()[0] & 31;
            p.s(this.d);
            if (i2 != 28) {
                i();
            }
            if (i2 > 0 && i2 < 24) {
                g(e0Var);
            } else if (i2 == 24) {
                h(e0Var);
            } else {
                if (i2 != 28) {
                    throw w.c(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)), (Throwable) null);
                }
                f(e0Var, i);
            }
            if (this.f == -9223372036854775807L) {
                this.f = j;
            }
            if (z && !this.j) {
                this.d.b(m.a(this.i, j, this.f, 90000), this.e, this.h, 0, null);
            }
            this.g = i;
        } catch (IndexOutOfBoundsException e) {
            throw w.c((String) null, e);
        }
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.d = u0VarD;
        ((u0) t0.i(u0VarD)).g(this.c.c);
    }
}
