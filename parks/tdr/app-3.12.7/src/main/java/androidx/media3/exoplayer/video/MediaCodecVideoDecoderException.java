package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.j;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20726e;

    public MediaCodecVideoDecoderException(Throwable th, j jVar, Surface surface) {
        super(th, jVar);
        this.f20725d = System.identityHashCode(surface);
        this.f20726e = surface == null || surface.isValid();
    }
}
