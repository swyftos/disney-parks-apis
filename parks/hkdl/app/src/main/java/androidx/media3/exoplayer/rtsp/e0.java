package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e0 extends c6.b implements b, s.b {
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

    @Override // androidx.media3.exoplayer.rtsp.b
    public int b() {
        return this.h;
    }

    public void close() {
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public String g() {
        com.google.common.base.p.y(this.h != -1);
        return t0.G("RTP/AVP/TCP;unicast;interleaved=%d-%d", new Object[]{Integer.valueOf(this.h), Integer.valueOf(this.h + 1)});
    }

    public Uri getUri() {
        return null;
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public boolean j() {
        return false;
    }

    @Override // androidx.media3.exoplayer.rtsp.s.b
    public void k(byte[] bArr) {
        this.e.add(bArr);
    }

    @Override // androidx.media3.exoplayer.rtsp.b
    public s.b m() {
        return this;
    }

    public long open(c6.k kVar) {
        this.h = kVar.a.getPort();
        return -1L;
    }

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
