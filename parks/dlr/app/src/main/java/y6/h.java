package y6;

import com.google.common.base.s;
import com.google.common.collect.x0;
import e6.w;
import h6.b0;
import h6.c0;
import h6.q0;
import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class h implements k {
    private final androidx.media3.exoplayer.rtsp.h a;
    private final int b;
    private u0 c;
    private long d;
    private int e;
    private int f;
    private long g;
    private long h;

    public h(androidx.media3.exoplayer.rtsp.h hVar) {
        this.a = hVar;
        try {
            this.b = d(hVar.d);
            this.d = -9223372036854775807L;
            this.e = -1;
            this.f = 0;
            this.g = 0L;
            this.h = -9223372036854775807L;
        } catch (w e) {
            throw new IllegalArgumentException(e);
        }
    }

    private static int d(x0<String, String> x0Var) throws w {
        String str = (String) x0Var.get("config");
        int i = 0;
        i = 0;
        if (str != null && str.length() % 2 == 0) {
            b0 b0Var = new b0(q0.R(str));
            int iH = b0Var.h(1);
            if (iH != 0) {
                throw w.b("unsupported audio mux version: " + iH, null);
            }
            s.e(b0Var.h(1) == 1, "Only supports allStreamsSameTimeFraming.");
            int iH2 = b0Var.h(6);
            s.e(b0Var.h(4) == 0, "Only suppors one program.");
            s.e(b0Var.h(3) == 0, "Only suppors one layer.");
            i = iH2;
        }
        return i + 1;
    }

    private void e() {
        ((u0) s.s(this.c)).c(this.h, 1, this.f, 0, null);
        this.f = 0;
        this.h = -9223372036854775807L;
    }

    @Override // y6.k
    public void a(long j, int i) {
        s.y(this.d == -9223372036854775807L);
        this.d = j;
    }

    @Override // y6.k
    public void b(c0 c0Var, long j, int i, boolean z) {
        s.s(this.c);
        int iB = x6.a.b(this.e);
        if (this.f > 0 && iB < i) {
            e();
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            int i3 = 0;
            while (c0Var.g() < c0Var.j()) {
                int iQ = c0Var.Q();
                i3 += iQ;
                if (iQ != 255) {
                    break;
                }
            }
            this.c.e(c0Var, i3);
            this.f += i3;
        }
        this.h = m.a(this.g, j, this.d, this.a.b);
        if (z) {
            e();
        }
        this.e = i;
    }

    @Override // y6.k
    public void c(j7.s sVar, int i) {
        u0 u0VarTrack = sVar.track(i, 2);
        this.c = u0VarTrack;
        ((u0) q0.i(u0VarTrack)).d(this.a.c);
    }

    @Override // y6.k
    public void seek(long j, long j2) {
        this.d = j;
        this.f = 0;
        this.g = j2;
    }
}
