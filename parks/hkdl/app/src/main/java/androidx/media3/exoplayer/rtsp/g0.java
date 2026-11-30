package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import java.io.IOException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g0 implements b {
    private final c6.e0 a;
    private g0 b;

    public g0(long j) {
        this.a = new c6.e0(2000, com.google.common.primitives.g.e(j));
    }

    public void addTransferListener(c6.d0 d0Var) {
        this.a.addTransferListener(d0Var);
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public int b() {
        int iB = this.a.b();
        if (iB == -1) {
            return -1;
        }
        return iB;
    }

    public void close() {
        this.a.close();
        g0 g0Var = this.b;
        if (g0Var != null) {
            g0Var.close();
        }
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public String g() {
        int iB = b();
        com.google.common.base.p.y(iB != -1);
        return t0.G("RTP/AVP;unicast;client_port=%d-%d", new Object[]{Integer.valueOf(iB), Integer.valueOf(iB + 1)});
    }

    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public boolean j() {
        return true;
    }

    public void k(g0 g0Var) {
        com.google.common.base.p.d(this != g0Var);
        this.b = g0Var;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public s.b m() {
        return null;
    }

    public long open(c6.k kVar) throws IOException {
        return this.a.open(kVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: c6.e0$a */
    public int read(byte[] bArr, int i, int i2) throws c6.e0.a, IOException {
        try {
            return this.a.read(bArr, i, i2);
        } catch (c6.e0.a e) {
            if (((c6.h) e).a == 2002) {
                return -1;
            }
            throw e;
        }
    }
}
