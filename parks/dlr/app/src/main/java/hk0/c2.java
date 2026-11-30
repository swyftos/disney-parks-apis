package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c2 extends Lambda implements Function0 {
    public final /* synthetic */ yi l;
    public final /* synthetic */ int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(yi yiVar, int i) {
        super(0);
        this.l = yiVar;
        this.p = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.l.e().p(this.p);
        return Unit.INSTANCE;
    }
}
