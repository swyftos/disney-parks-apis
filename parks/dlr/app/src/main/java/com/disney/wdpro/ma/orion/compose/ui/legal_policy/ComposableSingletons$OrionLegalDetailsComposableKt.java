package com.disney.wdpro.ma.orion.compose.ui.legal_policy;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$OrionLegalDetailsComposableKt {

    @NotNull
    public static final ComposableSingletons$OrionLegalDetailsComposableKt INSTANCE = new ComposableSingletons$OrionLegalDetailsComposableKt();

    @NotNull
    private static Function2<m, Integer, Unit> lambda$583736557 = v.c(583736557, false, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$OrionLegalDetailsComposableKt.lambda_583736557$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_583736557$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(583736557, i, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.ComposableSingletons$OrionLegalDetailsComposableKt.lambda$583736557.<anonymous> (OrionLegalDetailsComposable.kt:124)");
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
    public final Function2<m, Integer, Unit> getLambda$583736557$orion_compose_ui_release() {
        return lambda$583736557;
    }
}
