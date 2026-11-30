package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import c1.g0;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;", "config", "", "isEnabled", "", "ParkSelectContinueCTAComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;ZLn1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ParkSelectContinueCTAComposableKt {
    public static final void ParkSelectContinueCTAComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final ParkSelectContinueCTAComposableConfig parkSelectContinueCTAComposableConfig, final boolean z, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(parkSelectContinueCTAComposableConfig, "config");
        n1.m mVarA = mVar.A(1312465392);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(parkSelectContinueCTAComposableConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.t(z) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (n1.w.P()) {
                n1.w.Y(1312465392, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.ParkSelectContinueCTAComposable (ParkSelectContinueCTAComposable.kt:13)");
            }
            int i5 = i3;
            mVar2 = mVarA;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVar2, MAHyperionButtonType.PRIMARY.INSTANCE, parkSelectContinueCTAComposableConfig.getOnClickListener(), z, (MAHyperionButtonConfiguration) null, parkSelectContinueCTAComposableConfig.getCtaText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(parkSelectContinueCTAComposableConfig.getCtaText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 500L, (g0) null, mVar2, ((i5 << 3) & 7168) | (i5 & 14) | 100663296 | (MAHyperionButtonType.PRIMARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 656);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        final androidx.compose.ui.e eVar3 = eVar2;
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.t
                public final Object invoke(Object obj, Object obj2) {
                    return ParkSelectContinueCTAComposableKt.ParkSelectContinueCTAComposable$lambda$0(eVar3, parkSelectContinueCTAComposableConfig, z, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParkSelectContinueCTAComposable$lambda$0(androidx.compose.ui.e eVar, ParkSelectContinueCTAComposableConfig parkSelectContinueCTAComposableConfig, boolean z, int i, int i2, n1.m mVar, int i3) {
        ParkSelectContinueCTAComposable(eVar, parkSelectContinueCTAComposableConfig, z, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
