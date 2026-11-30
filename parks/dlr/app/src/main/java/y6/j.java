package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.l0;
import j7.u0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class j implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private u0 b;
    private long d;
    private boolean f;
    private boolean g;
    private long c = -1;
    private int e = -1;

    public j(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
    }

    private static void d(c0 c0Var) {
        int iG = c0Var.g();
        s.e(c0Var.j() > 18, "ID Header has insufficient data");
        s.e(c0Var.N(8).equals("OpusHead"), "ID Header missing");
        s.e(c0Var.Q() == 1, "version number must always be 1");
        c0Var.f0(iG);
    }

    @Override // y6.k
    public void a(long j, int i) {
        this.c = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        s.s(this.b);
        if (!this.f) {
            d(c0Var);
            List<byte[]> listA = l0.a(c0Var.f());
            androidx.media3.common.a.b bVarB = this.a.c.b();
            bVarB.k0(listA);
            this.b.d(bVarB.P());
            this.f = true;
        } else if (this.g) {
            int iB = x6.a.b(this.e);
            if (i != iB) {
                t.h("RtpOpusReader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iB), Integer.valueOf(i)));
            }
            int iA = c0Var.a();
            this.b.e(c0Var, iA);
            this.b.c(m.a(this.d, j, this.c, 48000), 1, iA, 0, null);
        } else {
            s.e(c0Var.j() >= 8, "Comment Header has insufficient data");
            s.e(c0Var.N(8).equals("OpusTags"), "Comment Header should follow ID Header");
            this.g = true;
        }
        this.e = i;
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 1);
        this.b = u0VarTrack;
        u0VarTrack.d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.c = j;
        this.d = j2;
    }
}
