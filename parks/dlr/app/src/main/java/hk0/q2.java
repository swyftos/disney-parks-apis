package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q2 extends Lambda implements Function0 {
    public final /* synthetic */ n3 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(n3 n3Var) {
        super(0);
        this.l = n3Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "async " + this.l.a + " flow onSubscription";
    }
}
