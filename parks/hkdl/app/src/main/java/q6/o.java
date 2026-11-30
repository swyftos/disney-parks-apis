package q6;

import android.media.MediaCodec;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o extends e6.e {
    public final p a;
    public final String b;
    public final int c;

    public o(Throwable th2, p pVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(pVar == null ? null : pVar.a);
        super(sb.toString(), th2);
        this.a = pVar;
        this.b = th2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th2).getDiagnosticInfo() : null;
        this.c = a(th2);
    }

    private static int a(Throwable th2) {
        if (th2 instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th2).getErrorCode();
        }
        return 0;
    }
}
