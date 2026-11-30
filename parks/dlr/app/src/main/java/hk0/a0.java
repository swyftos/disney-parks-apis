package hk0;

import android.media.MediaFormat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a0 extends Lambda implements Function0 {
    public final /* synthetic */ MediaFormat l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(MediaFormat mediaFormat) {
        super(0);
        this.l = mediaFormat;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "onOutputFormatChanged: " + this.l;
    }
}
