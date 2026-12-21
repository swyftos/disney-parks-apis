package androidx.media3.exoplayer.mediacodec;

import M0.G;
import android.media.MediaCodec;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class MediaCodecDecoderException extends DecoderException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f20150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20152c;

    public MediaCodecDecoderException(Throwable th, j jVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Decoder failed: ");
        sb2.append(jVar == null ? null : jVar.f20293a);
        super(sb2.toString(), th);
        this.f20150a = jVar;
        int i10 = G.f7399a;
        String strA = i10 >= 21 ? a(th) : null;
        this.f20151b = strA;
        this.f20152c = i10 >= 23 ? b(th) : G.W(strA);
    }

    private static String a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }

    private static int b(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
