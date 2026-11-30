package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class pe extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ ab a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe(ab abVar) {
        super(1);
        this.a = abVar;
    }

    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        o4 o4Var = this.a.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.j(bj.c.DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, iIntValue);
        return Unit.INSTANCE;
    }
}
