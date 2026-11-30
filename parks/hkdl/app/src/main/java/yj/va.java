package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class va extends Lambda implements Function0<xj> {
    public final /* synthetic */ ah a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(ah ahVar) {
        super(0);
        this.a = ahVar;
    }

    public final Object invoke() {
        return this.a.b.e("session_recording") ? xj.EVALUATE : xj.PROPAGATE_STOP;
    }
}
