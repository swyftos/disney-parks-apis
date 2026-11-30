package y6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class d implements k {
    private static final int[] h = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] i = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private final androidx.media3.exoplayer.rtsp.h a;
    private final boolean b;
    private final int c;
    private u0 d;
    private long e = -9223372036854775807L;
    private int g = -1;
    private long f = 0;

    public d(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
        this.b = "audio/amr-wb".equals(s.s(hVar.c.o));
        this.c = hVar.b;
    }

    public static int d(int i2, boolean z) {
        s.m((i2 >= 0 && i2 <= 8) || i2 == 15, "Illegal AMR %s frame type %s", z ? "WB" : "NB", i2);
        return z ? i[i2] : h[i2];
    }

    @Override // y6.k
    public void a(long j, int i2) {
        this.e = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i2, boolean z) {
        int iB;
        s.s(this.d);
        int i3 = this.g;
        if (i3 != -1 && i2 != (iB = x6.a.b(i3))) {
            t.h("RtpAmrReader", q0.G("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iB), Integer.valueOf(i2)));
        }
        c0Var.g0(1);
        int iD = d((c0Var.q() >> 3) & 15, this.b);
        int iA = c0Var.a();
        s.e(iA == iD, "compound payload not supported currently");
        this.d.e(c0Var, iA);
        this.d.c(m.a(this.f, j, this.e, this.c), 1, iA, 0, null);
        this.g = i2;
    }

    @Override // y6.k
    public void c(j7.s sVar, int i2) {
        u0 u0VarTrack = sVar.track(i2, 1);
        this.d = u0VarTrack;
        u0VarTrack.d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.e = j;
        this.f = j2;
    }
}
