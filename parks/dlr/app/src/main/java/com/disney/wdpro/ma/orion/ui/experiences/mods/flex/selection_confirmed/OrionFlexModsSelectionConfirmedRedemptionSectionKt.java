package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed;

import androidx.compose.foundation.layout.i3;
import c1.l0;
import c1.oa;
import c1.s6;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "redeemText", "Landroidx/compose/ui/e;", "modifier", "", "OrionFlexModsSelectionConfirmedRedemptionSectionComposable", "(Ljava/lang/String;Landroidx/compose/ui/e;Ln1/m;I)V", "DefaultPreview", "(Ln1/m;I)V", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsSelectionConfirmedRedemptionSectionKt {
    public static final void DefaultPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-1878177942);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1878177942, i, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.DefaultPreview (OrionFlexModsSelectionConfirmedRedemptionSection.kt:36)");
            }
            MAHyperionThemeKt.MAHyperionTheme((l0) null, (MAHyperionTypography) null, (s6) null, ComposableSingletons$OrionFlexModsSelectionConfirmedRedemptionSectionKt.INSTANCE.m395getLambda$489402721$orion_ui_release(), mVarA, 3072, 7);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.g
                public final Object invoke(Object obj, Object obj2) {
                    return OrionFlexModsSelectionConfirmedRedemptionSectionKt.DefaultPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultPreview$lambda$0(int i, m mVar, int i2) {
        DefaultPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrionFlexModsSelectionConfirmedRedemptionSectionComposable(@NotNull final String str, @NotNull final androidx.compose.ui.e eVar, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(str, "redeemText");
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        m mVarA = mVar.A(529376416);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(529376416, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.OrionFlexModsSelectionConfirmedRedemptionSectionComposable (OrionFlexModsSelectionConfirmedRedemptionSection.kt:20)");
            }
            mVar2 = mVarA;
            oa.l(str, i3.h(eVar, 0.0f, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, u3.j.h(u3.j.b.f()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 24, 8, (Object) null), mVar2, i2 & 14, 0, 65020);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.h
                public final Object invoke(Object obj, Object obj2) {
                    return OrionFlexModsSelectionConfirmedRedemptionSectionKt.OrionFlexModsSelectionConfirmedRedemptionSectionComposable$lambda$0(str, eVar, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionFlexModsSelectionConfirmedRedemptionSectionComposable$lambda$0(String str, androidx.compose.ui.e eVar, int i, m mVar, int i2) {
        OrionFlexModsSelectionConfirmedRedemptionSectionComposable(str, eVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
