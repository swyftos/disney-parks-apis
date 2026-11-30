package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xk extends Lambda implements Function0 {
    public final /* synthetic */ yl l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk(yl ylVar) {
        super(0);
        this.l = ylVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return yl.i(this.l);
    }
}
