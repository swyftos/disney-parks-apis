package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q2 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ h3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(h3 h3Var) {
        super(1);
        this.a = h3Var;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.a.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(bj.c.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, zBooleanValue);
        return Unit.INSTANCE;
    }
}
