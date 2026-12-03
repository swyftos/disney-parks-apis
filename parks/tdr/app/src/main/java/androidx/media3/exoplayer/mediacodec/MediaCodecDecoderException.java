package androidx.media3.exoplayer.mediacodec;

import N0.G;
import android.media.MediaCodec;
import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class MediaCodecDecoderException extends DecoderException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10800c;

    public MediaCodecDecoderException(Throwable th, j jVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(jVar == null ? null : jVar.f10941a);
        super(sb.toString(), th);
        this.f10798a = jVar;
        int i5 = G.f3052a;
        String strA = i5 >= 21 ? a(th) : null;
        this.f10799b = strA;
        this.f10800c = i5 >= 23 ? b(th) : G.W(strA);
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
