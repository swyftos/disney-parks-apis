package com.disney.wdpro.ma.orion.compose.ui.party.components;

import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyCTAData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyCTAData;", "data", "", "MAPartyCTAComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyCTAData;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyCTAComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyCTAComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyCTAComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,38:1\n113#2:39\n113#2:40\n113#2:41\n113#2:42\n113#2:43\n*S KotlinDebug\n*F\n+ 1 MAPartyCTAComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/party/components/MAPartyCTAComposableKt\n*L\n29#1:39\n30#1:40\n31#1:41\n32#1:42\n33#1:43\n*E\n"})
public final class MAPartyCTAComposableKt {
    public static final void MAPartyCTAComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAPartyCTAData mAPartyCTAData, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(mAPartyCTAData, "data");
        n1.m mVarA = mVar.A(395160135);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mAPartyCTAData) : mVarA.P(mAPartyCTAData) ? 32 : 16;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(395160135, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.party.components.MAPartyCTAComposable (MAPartyCTAComposable.kt:18)");
            }
            float f = 0;
            eVar3 = eVar4;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVar3, MAHyperionButtonType.PRIMARY.INSTANCE, mAPartyCTAData.getOnClickListener(), mAPartyCTAData.getEnabled(), (MAHyperionButtonConfiguration) null, mAPartyCTAData.getCtaText().getAccessibilityText(), new MAHyperionButtonTextContentConfiguration(mAPartyCTAData.getCtaText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null), (MAHyperionButtonIconConfiguration) null, 500L, c1.f0.a.b(x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(f), x3.h.h(f), mVarA, (c1.f0.l << 15) | 28086, 0), mVarA, (i5 & 14) | 100663296 | (MAHyperionButtonType.PRIMARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 144);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.party.components.t
                public final Object invoke(Object obj, Object obj2) {
                    return MAPartyCTAComposableKt.MAPartyCTAComposable$lambda$0(eVar3, mAPartyCTAData, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPartyCTAComposable$lambda$0(androidx.compose.ui.e eVar, MAPartyCTAData mAPartyCTAData, int i, int i2, n1.m mVar, int i3) {
        MAPartyCTAComposable(eVar, mAPartyCTAData, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
