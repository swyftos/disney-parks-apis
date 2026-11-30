package j7;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class p0 implements q {
    private final int a;
    private final int b;
    private final String c;
    private int d;
    private int e;
    private s f;
    private u0 g;

    public p0(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    private void a(String str) {
        u0 u0VarTrack = this.f.track(1024, 4);
        this.g = u0VarTrack;
        u0VarTrack.d(new androidx.media3.common.a.b().W(str).y0(str).P());
        this.f.endTracks();
        this.f.e(new q0(-9223372036854775807L));
        this.e = 1;
    }

    private void g(r rVar) throws IOException {
        int iG = ((u0) com.google.common.base.s.s(this.g)).g(rVar, 1024, true);
        if (iG != -1) {
            this.d += iG;
            return;
        }
        this.e = 2;
        this.g.c(0L, 1, this.d, 0, null);
        this.d = 0;
    }

    @Override // j7.q
    public void b(s sVar) {
        this.f = sVar;
        a(this.c);
    }

    @Override // j7.q
    public int e(r rVar, m0 m0Var) throws IOException {
        int i = this.e;
        if (i == 1) {
            g(rVar);
            return 0;
        }
        if (i == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // j7.q
    public boolean f(r rVar) throws IOException {
        com.google.common.base.s.y((this.a == -1 || this.b == -1) ? false : true);
        h6.c0 c0Var = new h6.c0(this.b);
        rVar.peekFully(c0Var.f(), 0, this.b);
        return c0Var.Y() == this.a;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = 1;
            this.d = 0;
        }
    }
}
