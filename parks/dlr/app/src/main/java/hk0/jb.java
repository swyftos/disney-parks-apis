package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jb extends Lambda implements Function0 {
    public final /* synthetic */ o7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(o7 o7Var) {
        super(0);
        this.l = o7Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        x8 x8Var = this.l.D;
        if (x8Var != null) {
            x8Var.d();
        }
        return Unit.INSTANCE;
    }
}
