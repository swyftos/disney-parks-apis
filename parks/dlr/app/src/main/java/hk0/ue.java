package hk0;

import android.media.MediaFormat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ue extends ag {
    public final MediaFormat a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(MediaFormat newFormat) {
        super(0);
        Intrinsics.checkNotNullParameter(newFormat, "newFormat");
        this.a = newFormat;
    }

    public final String toString() {
        return "AsyncSignal(FormatChange): " + this.a;
    }
}
