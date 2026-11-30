package u6;

import com.google.common.base.p;
import e7.l0;
import e7.s;
import e7.u0;
import java.util.List;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    private static void e(e0 e0Var) {
        int iG = e0Var.g();
        p.e(e0Var.j() > 18, "ID Header has insufficient data");
        p.e(e0Var.N(8).equals("OpusHead"), "ID Header missing");
        p.e(e0Var.Q() == 1, "version number must always be 1");
        e0Var.f0(iG);
    }

    @Override // u6.k
    public void a(long j, long j2) {
        this.c = j;
        this.d = j2;
    }

    @Override // u6.k
    public void b(long j, int i) {
        this.c = j;
    }

    @Override // u6.k
    public void c(e0 e0Var, long j, int i, boolean z) {
        p.s(this.b);
        if (!this.f) {
            e(e0Var);
            List<byte[]> listA = l0.a(e0Var.f());
            androidx.media3.common.a.b bVarB = this.a.c.b();
            bVarB.k0(listA);
            this.b.g(bVarB.P());
            this.f = true;
        } else if (this.g) {
            int iB = t6.a.b(this.e);
            if (i != iB) {
                v.h("RtpOpusReader", t0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", new Object[]{Integer.valueOf(iB), Integer.valueOf(i)}));
            }
            int iA = e0Var.a();
            this.b.a(e0Var, iA);
            this.b.b(m.a(this.d, j, this.c, 48000), 1, iA, 0, null);
        } else {
            p.e(e0Var.j() >= 8, "Comment Header has insufficient data");
            p.e(e0Var.N(8).equals("OpusTags"), "Comment Header should follow ID Header");
            this.g = true;
        }
        this.e = i;
    }

    @Override // u6.k
    public void d(s sVar, int i) {
        u0 u0VarD = sVar.d(i, 1);
        this.b = u0VarD;
        u0VarD.g(this.a.c);
    }
}
