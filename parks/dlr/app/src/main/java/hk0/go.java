package hk0;

import android.media.MediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class go {
    public final pm a;
    public final MediaFormat b;
    public final dj c;
    public final int d;
    public boolean e;
    public long f;
    public final int g;

    public go(pm mime, MediaFormat format, dj djVar, int i) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(format, "format");
        this.a = mime;
        this.b = format;
        this.c = djVar;
        this.d = i;
        this.f = -1L;
        this.g = -1;
        b(djVar != null ? djVar.a() : false);
    }

    public final MediaFormat a() {
        return this.b;
    }

    public final void b(boolean z) {
        if (this.e != z) {
            this.e = z;
            Object[] args = new Object[0];
            Intrinsics.checkNotNullParameter(args, "args");
        }
    }

    public final String toString() {
        dj djVar;
        StringBuilder sb = new StringBuilder("EncoderConfiguration{mimeType=");
        sb.append(this.a.a());
        sb.append(", mediaFormat=");
        sb.append(this.b);
        sb.append(", shouldAdjustFrameTimestamp=false, codecInfo=");
        if (this.e) {
            if (this.a.b()) {
                fi fiVar = fi.VIDEO;
                djVar = new dj(fiVar, fiVar != fi.AUDIO ? "OMX.google.h264.encoder" : "OMX.google.aac.encoder");
            } else {
                djVar = new dj(fi.AUDIO, "OMX.google.aac.encoder");
            }
        } else {
            djVar = this.c;
        }
        sb.append(djVar);
        sb.append('}');
        return sb.toString();
    }
}
