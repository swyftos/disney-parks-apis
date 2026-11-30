package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.x1;
import c1.v7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt {

    @NotNull
    public static final ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt INSTANCE = new ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt();

    /* JADX INFO: renamed from: lambda$-498181925, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f3lambda$498181925 = v.c(-498181925, false, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt.lambda__498181925$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-489402721, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f2lambda$489402721 = v.c(-489402721, false, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.b
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt.lambda__489402721$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__489402721$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-489402721, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt.lambda$-489402721.<anonymous> (OrionFlexModsSelectionConfirmedRedemptionSection.kt:38)");
            }
            v7.c(i3.C(androidx.compose.ui.e.a, (b2.e) null, false, 3, (Object) null), (x1) null, k0.d(4294967295L), 0L, (t) null, 0.0f, f3lambda$498181925, mVar, 1573254, 58);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__498181925$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-498181925, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt.lambda$-498181925.<anonymous> (OrionFlexModsSelectionConfirmedRedemptionSection.kt:42)");
            }
            OrionFlexModsSelectionConfirmedRedemptionSectionKt.OrionFlexModsSelectionConfirmedRedemptionSectionComposable("Redeem Between: 9:30 AM - 10:30 AM", androidx.compose.ui.e.a, mVar, 54);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-489402721$orion_ui_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m395getLambda$489402721$orion_ui_release() {
        return f2lambda$489402721;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-498181925$orion_ui_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m396getLambda$498181925$orion_ui_release() {
        return f3lambda$498181925;
    }
}
