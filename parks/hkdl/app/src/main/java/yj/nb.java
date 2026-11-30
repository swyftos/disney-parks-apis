package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class nb extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(ab abVar) {
        super(1);
        this.a = abVar;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.a.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(bj.c.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, zBooleanValue);
        return Unit.INSTANCE;
    }
}
