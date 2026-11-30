package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class te extends Lambda implements Function0 {
    public final /* synthetic */ yi l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(hj hjVar) {
        super(0);
        this.l = hjVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        this.l.h();
        return Unit.INSTANCE;
    }
}
