package com.disney.wdpro.opp.dine.mvvm.product.presentation.composables;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$AddUpdateOrderButtonKt {

    @NotNull
    public static final ComposableSingletons$AddUpdateOrderButtonKt INSTANCE = new ComposableSingletons$AddUpdateOrderButtonKt();

    /* JADX INFO: renamed from: lambda$-1138463421, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f6lambda$1138463421 = v.c(-1138463421, false, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.c
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AddUpdateOrderButtonKt.lambda__1138463421$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1138463421$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1138463421, i, -1, "com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.ComposableSingletons$AddUpdateOrderButtonKt.lambda$-1138463421.<anonymous> (AddUpdateOrderButton.kt:93)");
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1138463421$opp_dine_ui_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m282getLambda$1138463421$opp_dine_ui_release() {
        return f6lambda$1138463421;
    }
}
