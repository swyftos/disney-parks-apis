package androidx.media3.exoplayer.rtsp;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h0 implements b.a {
    private final long a;

    public h0(long j) {
        this.a = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.b.a
    public b.a a() {
        return new f0(this.a);
    }

    @Override // androidx.media3.exoplayer.rtsp.b.a
    public b b(int i) throws IOException {
        g0 g0Var = new g0(this.a);
        g0 g0Var2 = new g0(this.a);
        try {
            g0Var.open(t6.b.a(0));
            int iB = g0Var.b();
            boolean z = iB % 2 == 0;
            g0Var2.open(t6.b.a(z ? iB + 1 : iB - 1));
            if (z) {
                g0Var.k(g0Var2);
                return g0Var;
            }
            g0Var2.k(g0Var);
            return g0Var2;
        } catch (IOException e) {
            c6.j.a(g0Var);
            c6.j.a(g0Var2);
            throw e;
        }
    }
}
