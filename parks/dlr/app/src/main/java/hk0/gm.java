package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gm extends Lambda implements Function0 {
    public final /* synthetic */ j2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm(j2 j2Var) {
        super(0);
        this.l = j2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.l.b();
        return Unit.INSTANCE;
    }
}
