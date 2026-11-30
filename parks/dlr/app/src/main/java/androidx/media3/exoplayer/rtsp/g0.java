package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import h6.q0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class g0 implements b {
    private final j6.y a;
    private g0 b;

    public g0(long j) {
        this.a = new j6.y(2000, com.google.common.primitives.g.e(j));
    }

    @Override // j6.f
    public void a(j6.x xVar) {
        this.a.a(xVar);
    }

    @Override // j6.f
    public long b(j6.j jVar) throws IOException {
        return this.a.b(jVar);
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public boolean c() {
        return true;
    }

    @Override // j6.f
    public void close() {
        this.a.close();
        g0 g0Var = this.b;
        if (g0Var != null) {
            g0Var.close();
        }
    }

    public void d(g0 g0Var) {
        com.google.common.base.s.d(this != g0Var);
        this.b = g0Var;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public s.b e() {
        return null;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public int getLocalPort() {
        int localPort = this.a.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public String getTransport() {
        int localPort = getLocalPort();
        com.google.common.base.s.y(localPort != -1);
        return q0.G("RTP/AVP;unicast;client_port=%d-%d", Integer.valueOf(localPort), Integer.valueOf(localPort + 1));
    }

    @Override // j6.f
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.a.read(bArr, i, i2);
        } catch (j6.y.a e) {
            if (e.a == 2002) {
                return -1;
            }
            throw e;
        }
    }
}
