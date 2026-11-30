package com.disney.wdpro.ma.orion.compose.ui.common.screen;

import com.disney.wdpro.ma.orion.compose.ui.common.screen.ComposableSingletons$BlankScreenComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$BlankScreenComposableKt {

    @NotNull
    public static final ComposableSingletons$BlankScreenComposableKt INSTANCE = new ComposableSingletons$BlankScreenComposableKt();

    /* JADX INFO: renamed from: lambda$-980126027, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f0lambda$980126027 = v.c(-980126027, false, new Function2() { // from class: oz.b
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BlankScreenComposableKt.lambda__980126027$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__980126027$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-980126027, i, -1, "com.disney.wdpro.ma.orion.compose.ui.common.screen.ComposableSingletons$BlankScreenComposableKt.lambda$-980126027.<anonymous> (BlankScreenComposable.kt:17)");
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
    /* JADX INFO: renamed from: getLambda$-980126027$orion_compose_ui_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m265getLambda$980126027$orion_compose_ui_release() {
        return f0lambda$980126027;
    }
}
