package androidx.media3.exoplayer.rtsp;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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
            g0Var.b(x6.b.a(0));
            int localPort = g0Var.getLocalPort();
            boolean z = localPort % 2 == 0;
            g0Var2.b(x6.b.a(z ? localPort + 1 : localPort - 1));
            if (z) {
                g0Var.d(g0Var2);
                return g0Var;
            }
            g0Var2.d(g0Var);
            return g0Var2;
        } catch (IOException e) {
            j6.i.a(g0Var);
            j6.i.a(g0Var2);
            throw e;
        }
    }
}
