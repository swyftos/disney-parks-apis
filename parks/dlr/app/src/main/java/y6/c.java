package y6;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.google.common.base.s;
import h6.b0;
import h6.c0;
import h6.q0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 c;
    private int d;
    private long f;
    private long g;
    private final b0 b = new b0();
    private long e = -9223372036854775807L;

    public c(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private void d() {
        if (this.d > 0) {
            e();
        }
    }

    private void e() {
        ((u0) q0.i(this.c)).c(this.f, 1, this.d, 0, null);
        this.d = 0;
    }

    private void f(c0 c0Var, boolean z, int i, long j) {
        int iA = c0Var.a();
        ((u0) s.s(this.c)).e(c0Var, iA);
        this.d += iA;
        this.f = j;
        if (z && i == 3) {
            e();
        }
    }

    private void g(c0 c0Var, int i, long j) {
        this.b.n(c0Var.f());
        this.b.s(2);
        long j2 = j;
        for (int i2 = 0; i2 < i; i2++) {
            j7.b.C0237b c0237bF = j7.b.f(this.b);
            ((u0) s.s(this.c)).e(c0Var, c0237bF.e);
            ((u0) q0.i(this.c)).c(j2, 1, c0237bF.e, 0, null);
            j2 += ((long) (c0237bF.f / c0237bF.c)) * 1000000;
            this.b.s(c0237bF.e);
        }
    }

    private void h(c0 c0Var, long j) {
        int iA = c0Var.a();
        ((u0) s.s(this.c)).e(c0Var, iA);
        ((u0) q0.i(this.c)).c(j, 1, iA, 0, null);
    }

    @Override // y6.k
    public void a(long j, int i) {
        s.y(this.e == -9223372036854775807L);
        this.e = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        int iQ = c0Var.Q() & 3;
        int iQ2 = c0Var.Q() & ApduCommand.APDU_DATA_MAX_LENGTH;
        long jA = m.a(this.g, j, this.e, this.a.b);
        if (iQ == 0) {
            d();
            if (iQ2 == 1) {
                h(c0Var, jA);
                return;
            } else {
                g(c0Var, iQ2, jA);
                return;
            }
        }
        if (iQ == 1 || iQ == 2) {
            d();
        } else if (iQ != 3) {
            throw new IllegalArgumentException(String.valueOf(iQ));
        }
        f(c0Var, z, iQ, jA);
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 1);
        this.c = u0VarTrack;
        u0VarTrack.d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.e = j;
        this.g = j2;
    }
}
