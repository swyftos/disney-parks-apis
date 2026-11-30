package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class nb extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ab l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(ab abVar) {
        super(1);
        this.l = abVar;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.l.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, zBooleanValue);
        return Unit.INSTANCE;
    }
}
