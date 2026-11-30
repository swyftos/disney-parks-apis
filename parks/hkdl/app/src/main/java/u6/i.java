package u6;

import com.google.common.base.p;
import e7.s;
import e7.u0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private int c;
    private long d = -9223372036854775807L;
    private int e = -1;
    private long f;
    private int g;

    public i(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private static int e(e0 e0Var) {
        int iC = com.google.common.primitives.b.c(e0Var.f(), new byte[]{0, 0, 1, -74});
        if (iC != -1) {
            e0Var.f0(iC + 4);
            if ((e0Var.q() >> 6) == 0) {
                return 1;
            }
        }
        return 0;
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.d = j;
        this.f = j2;
        this.g = 0;
    }

    @Override // u6.k
    public void b(long j, int i) {
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        int iB;
        p.s(this.b);
        int i2 = this.e;
        if (i2 != -1 && i != (iB = t6.a.b(i2))) {
            v.h("RtpMpeg4Reader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
        }
        int iA = e0Var.a();
        this.b.a(e0Var, iA);
        if (this.g == 0) {
            this.c = e(e0Var);
        }
        this.g += iA;
        if (z) {
            if (this.d == -9223372036854775807L) {
                this.d = j;
            }
            this.b.b(m.a(this.f, j, this.d, 90000), this.c, this.g, 0, null);
            this.g = 0;
        }
        this.e = i;
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 2);
        this.b = u0VarD;
        ((u0) t0.i(u0VarD)).g(this.a.c);
    }
}
