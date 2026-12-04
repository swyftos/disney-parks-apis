package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: compiled from: SynchronousMediaCodecBufferEnqueuer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class r implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f10959a;

    public r(MediaCodec mediaCodec) {
        this.f10959a = mediaCodec;
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void b(int i5, int i6, int i7, long j5, int i8) {
        this.f10959a.queueInputBuffer(i5, i6, i7, j5, i8);
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void c(Bundle bundle) {
        this.f10959a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void d(int i5, int i6, Q0.c cVar, long j5, int i7) {
        this.f10959a.queueSecureInputBuffer(i5, i6, cVar.a(), j5, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void a() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void flush() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void shutdown() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void start() {
    }
}
