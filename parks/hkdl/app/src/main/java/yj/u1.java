package yj;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ h3 a;
    public final /* synthetic */ View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(h3 h3Var, View view) {
        super(1);
        this.a = h3Var;
        this.b = view;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.a.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(bj.c.LOCAL_LOG_VISUALIZER_MODE, zBooleanValue);
        this.a.q2(this.b, zBooleanValue);
        return Unit.INSTANCE;
    }
}
