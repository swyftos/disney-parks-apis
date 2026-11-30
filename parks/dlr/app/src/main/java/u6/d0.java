package u6;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class d0 implements n {
    private final MediaCodec a;

    public d0(MediaCodec mediaCodec) {
        this.a = mediaCodec;
    }

    @Override // u6.n
    public void a(int i, int i2, k6.c cVar, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, cVar.a(), j, i3);
    }

    @Override // u6.n
    public void b() {
    }

    @Override // u6.n
    public void flush() {
    }

    @Override // u6.n
    public void queueInputBuffer(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // u6.n
    public void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // u6.n
    public void shutdown() {
    }

    @Override // u6.n
    public void start() {
    }
}
