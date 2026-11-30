package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i3 extends Lambda implements Function0 {
    public final /* synthetic */ g9 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(g9 g9Var) {
        super(0);
        this.l = g9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k5 k5Var = this.l.k;
        synchronized (k5Var) {
            k5Var.b.clear();
        }
        this.l.l.clear();
        return Unit.INSTANCE;
    }
}
