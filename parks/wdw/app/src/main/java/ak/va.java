package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class va extends Lambda implements Function0<xj> {
    public final /* synthetic */ ah l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(ah ahVar) {
        super(0);
        this.l = ahVar;
    }

    public final Object invoke() {
        return this.l.b.d("session_recording") ? xj.EVALUATE : xj.PROPAGATE_STOP;
    }
}
