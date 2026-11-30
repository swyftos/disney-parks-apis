package com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad;

import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SymbolRow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
public final class ComposableSingletons$SymbolRowKt {
    public static final ComposableSingletons$SymbolRowKt INSTANCE = new ComposableSingletons$SymbolRowKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f32lambda1 = ComposableLambdaKt.composableLambdaInstance(1143673396, false, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.ComposableSingletons$SymbolRowKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1143673396, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.ComposableSingletons$SymbolRowKt.lambda-1.<anonymous> (SymbolRow.kt:49)");
            }
            TextKt.m697Text4IGK_g("", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f33lambda2 = ComposableLambdaKt.composableLambdaInstance(-1488996053, false, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.ComposableSingletons$SymbolRowKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1488996053, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.ComposableSingletons$SymbolRowKt.lambda-2.<anonymous> (SymbolRow.kt:58)");
                }
                TextKt.m697Text4IGK_g("0", null, Color.INSTANCE.m1281getWhite0d7_KjU(), TextUnitKt.getSp(28), null, null, FontFamily.INSTANCE.getSansSerif(), 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 3462, 0, 130994);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$assurance_phoneRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m2771getLambda1$assurance_phoneRelease() {
        return f32lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$assurance_phoneRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m2772getLambda2$assurance_phoneRelease() {
        return f33lambda2;
    }
}
