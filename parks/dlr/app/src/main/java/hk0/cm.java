package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cm extends Lambda implements Function0 {
    public final /* synthetic */ zn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(zn znVar) {
        super(0);
        this.l = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Stop, isStopped: " + this.l.i.get();
    }
}
