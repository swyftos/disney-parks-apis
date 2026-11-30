package hk0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h8 implements uh {
    public final MediaCodec a;

    public h8(MediaCodec mediaCodec) {
        Intrinsics.checkNotNullParameter(mediaCodec, "mediaCodec");
        this.a = mediaCodec;
    }

    @Override // hk0.uh
    public final void a(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        this.a.configure(mediaFormat, surface, mediaCrypto, i);
    }

    @Override // hk0.uh
    public final void b(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // hk0.uh
    public final ByteBuffer c(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // hk0.uh
    public final Surface d() {
        Surface surfaceCreateInputSurface = this.a.createInputSurface();
        Intrinsics.checkNotNullExpressionValue(surfaceCreateInputSurface, "mediaCodec.createInputSurface()");
        return surfaceCreateInputSurface;
    }

    @Override // hk0.uh
    public final void e() {
        this.a.signalEndOfInputStream();
    }

    @Override // hk0.uh
    public final MediaFormat f() {
        MediaFormat outputFormat = this.a.getOutputFormat();
        Intrinsics.checkNotNullExpressionValue(outputFormat, "mediaCodec.outputFormat");
        return outputFormat;
    }

    @Override // hk0.uh
    public final void g() {
        this.a.flush();
    }

    @Override // hk0.uh
    public final String getName() {
        String name = this.a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "mediaCodec.name");
        return name;
    }

    @Override // hk0.uh
    public final int a(long j) {
        return this.a.dequeueInputBuffer(j);
    }

    @Override // hk0.uh
    public final void b() {
        this.a.stop();
    }

    @Override // hk0.uh
    public final void c() {
        this.a.start();
    }

    @Override // hk0.uh
    public final int d(MediaCodec.BufferInfo info, long j) {
        Intrinsics.checkNotNullParameter(info, "info");
        return this.a.dequeueOutputBuffer(info, j);
    }

    @Override // hk0.uh
    public final void e(int i, int i2, long j, int i3) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // hk0.uh
    public final void f(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.a.setInputSurface(surface);
    }

    @Override // hk0.uh
    public final void g(aa cb, Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.a.setCallback(new kf(cb), handler);
    }

    @Override // hk0.uh
    public final ByteBuffer a(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // hk0.uh
    public final void a() {
        this.a.release();
    }

    @Override // hk0.uh
    public final void a(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
