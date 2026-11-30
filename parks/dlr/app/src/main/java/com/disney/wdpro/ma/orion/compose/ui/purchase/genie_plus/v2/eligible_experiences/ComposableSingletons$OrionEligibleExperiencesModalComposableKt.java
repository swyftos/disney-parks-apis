package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$OrionEligibleExperiencesModalComposableKt {

    @NotNull
    public static final ComposableSingletons$OrionEligibleExperiencesModalComposableKt INSTANCE = new ComposableSingletons$OrionEligibleExperiencesModalComposableKt();

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1790619162 = v1.v.c(1790619162, false, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$OrionEligibleExperiencesModalComposableKt.lambda_1790619162$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1790619162$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1790619162, i, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.eligible_experiences.ComposableSingletons$OrionEligibleExperiencesModalComposableKt.lambda$1790619162.<anonymous> (OrionEligibleExperiencesModalComposable.kt:161)");
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1790619162$orion_compose_ui_release() {
        return lambda$1790619162;
    }
}
