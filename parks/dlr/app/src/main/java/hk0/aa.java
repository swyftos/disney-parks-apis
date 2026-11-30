package hk0;

import android.media.MediaCodec;
import android.media.MediaFormat;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class aa extends wg {
    public final /* synthetic */ wg a;
    public final /* synthetic */ kg b;

    public aa(kg kgVar, a3 a3Var) {
        this.b = kgVar;
        this.a = a3Var;
    }

    @Override // hk0.wg
    public final void a(MediaCodec mediaCodec, int i) {
        this.a.a(mediaCodec, this.b.j.get() + i);
    }

    @Override // hk0.wg
    public final void b(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        if ((bufferInfo.flags & 4) != 0) {
            this.b.s.c.set(false);
        }
        this.b.s.a.incrementAndGet();
        ya yaVar = this.b.s;
        yaVar.b.decrementAndGet();
        kg.k(yaVar.e);
        this.b.s.d.remove(Long.valueOf(bufferInfo.presentationTimeUs));
        this.a.b(mediaCodec, this.b.j.get() + i, bufferInfo);
    }

    @Override // hk0.wg
    public final void c(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        this.a.c(mediaCodec, mediaFormat);
    }

    @Override // hk0.wg
    public final void d(MediaCodec mediaCodec, Exception exc) {
        in inVarE = this.b.e(il.CODEC_CALLBACK, exc.getMessage(), exc);
        this.b.r.set(ye.ERROR);
        this.a.d(mediaCodec, inVarE);
    }
}
