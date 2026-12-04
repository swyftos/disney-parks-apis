package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.j;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11374e;

    public MediaCodecVideoDecoderException(Throwable th, j jVar, Surface surface) {
        super(th, jVar);
        this.f11373d = System.identityHashCode(surface);
        this.f11374e = surface == null || surface.isValid();
    }
}
