package ak;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class u1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ h3 l;
    public final /* synthetic */ View p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(h3 h3Var, View view) {
        super(1);
        this.l = h3Var;
        this.p = view;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.l.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(dj.c.LOCAL_LOG_VISUALIZER_MODE, zBooleanValue);
        this.l.k0(this.p, zBooleanValue);
        return Unit.INSTANCE;
    }
}
