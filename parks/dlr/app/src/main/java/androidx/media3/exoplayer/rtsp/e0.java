package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import h6.q0;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class e0 extends j6.b implements b, s.b {
    private final LinkedBlockingQueue<byte[]> e;
    private final long f;
    private byte[] g;
    private int h;

    public e0(long j) {
        super(true);
        this.f = j;
        this.e = new LinkedBlockingQueue<>();
        this.g = new byte[0];
        this.h = -1;
    }

    @Override // j6.f
    public long b(j6.j jVar) {
        this.h = jVar.a.getPort();
        return -1L;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public boolean c() {
        return false;
    }

    @Override // j6.f
    public void close() {
    }

    @Override // androidx.media3.exoplayer.rtsp.s.b
    public void d(byte[] bArr) {
        this.e.add(bArr);
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public s.b e() {
        return this;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public int getLocalPort() {
        return this.h;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public String getTransport() {
        com.google.common.base.s.y(this.h != -1);
        return q0.G("RTP/AVP/TCP;unicast;interleaved=%d-%d", Integer.valueOf(this.h), Integer.valueOf(this.h + 1));
    }

    @Override // j6.f
    public Uri getUri() {
        return null;
    }

    @Override // e6.h
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int iMin = Math.min(i2, this.g.length);
        System.arraycopy(this.g, 0, bArr, i, iMin);
        byte[] bArr2 = this.g;
        this.g = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (iMin == i2) {
            return iMin;
        }
        try {
            byte[] bArrPoll = this.e.poll(this.f, TimeUnit.MILLISECONDS);
            if (bArrPoll == null) {
                return -1;
            }
            int iMin2 = Math.min(i2 - iMin, bArrPoll.length);
            System.arraycopy(bArrPoll, 0, bArr, i + iMin, iMin2);
            if (iMin2 < bArrPoll.length) {
                this.g = Arrays.copyOfRange(bArrPoll, iMin2, bArrPoll.length);
            }
            return iMin + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }
}
