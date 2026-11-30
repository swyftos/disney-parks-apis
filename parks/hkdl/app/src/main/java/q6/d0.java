package q6;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class d0 implements n {
    private final MediaCodec a;

    public d0(MediaCodec mediaCodec) {
        this.a = mediaCodec;
    }

    @Override // q6.n
    public void a(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // q6.n
    public void b(int i, int i2, e6.c cVar, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, cVar.a(), j, i3);
    }

    @Override // q6.n
    public void c(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // q6.n
    public void d() {
    }

    @Override // q6.n
    public void flush() {
    }

    @Override // q6.n
    public void shutdown() {
    }

    @Override // q6.n
    public void start() {
    }
}
