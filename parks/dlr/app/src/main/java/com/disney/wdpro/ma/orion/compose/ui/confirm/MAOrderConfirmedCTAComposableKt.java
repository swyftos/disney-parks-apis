package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.ui.e;
import c1.f0;
import c1.g0;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonComposableKt;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonIconConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonTextContentConfiguration;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionButtonType;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAOrderConfirmedCTAModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmedCTAComposableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAOrderConfirmedCTAModel;", "orderConfirmedCTAModel", "", "MAOrderConfirmedCTAComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAOrderConfirmedCTAModel;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAOrderConfirmedCTAComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAOrderConfirmedCTAComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmedCTAComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,35:1\n113#2:36\n113#2:37\n113#2:38\n113#2:39\n113#2:40\n1282#3,6:41\n*S KotlinDebug\n*F\n+ 1 MAOrderConfirmedCTAComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmedCTAComposableKt\n*L\n26#1:36\n27#1:37\n28#1:38\n29#1:39\n30#1:40\n20#1:41,6\n*E\n"})
public final class MAOrderConfirmedCTAComposableKt {
    public static final void MAOrderConfirmedCTAComposable(@Nullable e eVar, @NotNull final MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        Intrinsics.checkNotNullParameter(mAOrderConfirmedCTAModel, "orderConfirmedCTAModel");
        m mVarA = mVar.A(-2027398557);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mAOrderConfirmedCTAModel) : mVarA.P(mAOrderConfirmedCTAModel) ? 32 : 16;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 19) != 18, i5 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-2027398557, i5, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmedCTAComposable (MAOrderConfirmedCTAComposable.kt:15)");
            }
            MAHyperionButtonType.PRIMARY primary = MAHyperionButtonType.PRIMARY.INSTANCE;
            boolean ctaEnabled = mAOrderConfirmedCTAModel.getCtaEnabled();
            MAHyperionButtonTextContentConfiguration mAHyperionButtonTextContentConfiguration = new MAHyperionButtonTextContentConfiguration(mAOrderConfirmedCTAModel.getCtaText().getText(), (MAHyperionTypography.HyperionFontWeight) null, 0, (n3.m) null, 14, (DefaultConstructorMarker) null);
            String accessibilityText = mAOrderConfirmedCTAModel.getCtaText().getAccessibilityText();
            float f = 0;
            g0 g0VarB = f0.a.b(h.h(f), h.h(f), h.h(f), h.h(f), h.h(f), mVarA, (f0.l << 15) | 28086, 0);
            boolean z = (i5 & 112) == 32 || ((i5 & 64) != 0 && mVarA.P(mAOrderConfirmedCTAModel));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function0() { // from class: rz.r
                    public final Object invoke() {
                        return MAOrderConfirmedCTAComposableKt.MAOrderConfirmedCTAComposable$lambda$0$0(mAOrderConfirmedCTAModel);
                    }
                };
                mVarA.G(objN);
            }
            eVar3 = eVar4;
            MAHyperionButtonComposableKt.MAHyperionButtonComposable(eVar3, primary, (Function0) objN, ctaEnabled, (MAHyperionButtonConfiguration) null, accessibilityText, mAHyperionButtonTextContentConfiguration, (MAHyperionButtonIconConfiguration) null, 500L, g0VarB, mVarA, (i5 & 14) | 100663296 | (MAHyperionButtonType.PRIMARY.$stable << 3) | (MAHyperionButtonTextContentConfiguration.$stable << 18), 144);
            mVar2 = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.s
                public final Object invoke(Object obj, Object obj2) {
                    return MAOrderConfirmedCTAComposableKt.MAOrderConfirmedCTAComposable$lambda$1(eVar3, mAOrderConfirmedCTAModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmedCTAComposable$lambda$0$0(MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel) {
        mAOrderConfirmedCTAModel.getCtaAction().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAOrderConfirmedCTAComposable$lambda$1(e eVar, MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel, int i, int i2, m mVar, int i3) {
        MAOrderConfirmedCTAComposable(eVar, mAOrderConfirmedCTAModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
