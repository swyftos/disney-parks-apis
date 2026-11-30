package com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase;

import androidx.compose.ui.e;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.warning.OrionWarningScreenConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a=\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;", "config", "Lkotlin/Function0;", "", "onSomethingWentWrongDebugLog", "onLinkClicked", "OrionSomethingWentWrongScreenComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenConfig;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSomethingWentWrongScreenComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSomethingWentWrongScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,62:1\n1282#2,6:63\n1282#2,6:69\n*S KotlinDebug\n*F\n+ 1 OrionSomethingWentWrongScreenComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/warning/usecase/OrionSomethingWentWrongScreenComposableKt\n*L\n23#1:63,6\n43#1:69,6\n*E\n"})
public final class OrionSomethingWentWrongScreenComposableKt {
    public static final void OrionSomethingWentWrongScreenComposable(@Nullable e eVar, @NotNull final OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(orionSomethingWentWrongScreenConfig, "config");
        Intrinsics.checkNotNullParameter(function0, "onSomethingWentWrongDebugLog");
        Intrinsics.checkNotNullParameter(function1, "onLinkClicked");
        m mVarA = mVar.A(375143235);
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
            i3 |= mVarA.P(orionSomethingWentWrongScreenConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                eVar2 = e.a;
            }
            if (w.P()) {
                w.Y(375143235, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.OrionSomethingWentWrongScreenComposable (OrionSomethingWentWrongScreenComposable.kt:21)");
            }
            Unit unit = Unit.INSTANCE;
            boolean z = (i3 & 896) == 256;
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new OrionSomethingWentWrongScreenComposableKt$OrionSomethingWentWrongScreenComposable$1$1(function0, null);
                mVarA.G(objN);
            }
            z0.g(unit, (Function2) objN, mVarA, 6);
            OrionWarningScreenConfig orionWarningScreenConfig = new OrionWarningScreenConfig(orionSomethingWentWrongScreenConfig.getImageAsset(), new TextWithAccessibility(orionSomethingWentWrongScreenConfig.getMessageTitle().getText(), orionSomethingWentWrongScreenConfig.getMessageTitle().getAccessibilityText()), new TextWithAccessibility(orionSomethingWentWrongScreenConfig.getMessageDescription().getText(), orionSomethingWentWrongScreenConfig.getMessageDescription().getAccessibilityText()), new TextWithAccessibility(orionSomethingWentWrongScreenConfig.getLinkText().getText(), orionSomethingWentWrongScreenConfig.getLinkText().getAccessibilityText()));
            boolean z2 = (i3 & 7168) == 2048;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.a
                    public final Object invoke() {
                        return OrionSomethingWentWrongScreenComposableKt.OrionSomethingWentWrongScreenComposable$lambda$1$0(function1);
                    }
                };
                mVarA.G(objN2);
            }
            OrionWarningScreenComposableKt.OrionWarningScreenComposable(eVar2, orionWarningScreenConfig, (Function0) objN2, mVarA, i3 & 14, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final e eVar3 = eVar2;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.warning.usecase.b
                public final Object invoke(Object obj, Object obj2) {
                    return OrionSomethingWentWrongScreenComposableKt.OrionSomethingWentWrongScreenComposable$lambda$2(eVar3, orionSomethingWentWrongScreenConfig, function0, function1, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionSomethingWentWrongScreenComposable$lambda$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionSomethingWentWrongScreenComposable$lambda$2(e eVar, OrionSomethingWentWrongScreenConfig orionSomethingWentWrongScreenConfig, Function0 function0, Function0 function1, int i, int i2, m mVar, int i3) {
        OrionSomethingWentWrongScreenComposable(eVar, orionSomethingWentWrongScreenConfig, function0, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
