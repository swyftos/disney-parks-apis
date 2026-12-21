package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.adobe.marketing.mobile.aepcomposeui.style.AepIconStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AepIconComposable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"AepIconComposable", "", "drawableId", "", "iconStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "(ILcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAepIconComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AepIconComposable.kt\ncom/adobe/marketing/mobile/aepcomposeui/components/AepIconComposableKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,39:1\n74#2:40\n*S KotlinDebug\n*F\n+ 1 AepIconComposable.kt\ncom/adobe/marketing/mobile/aepcomposeui/components/AepIconComposableKt\n*L\n36#1:40\n*E\n"})
public final class AepIconComposableKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    public static final void AepIconComposable(final int i, AepIconStyle aepIconStyle, Composer composer, final int i2, final int i3) {
        int i4;
        final AepIconStyle aepIconStyle2;
        Modifier.Companion modifier;
        Color tint;
        long j;
        Composer composerStartRestartGroup = composer.startRestartGroup(1845496553);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 16;
        }
        if (i5 != 2 || (i4 & 91) != 18 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if (i5 != 0) {
                    i4 &= -113;
                }
            } else {
                if (i5 != 0) {
                    i4 &= -113;
                    aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1845496553, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepIconComposable (AepIconComposable.kt:27)");
                }
                Painter painterPainterResource = PainterResources_androidKt.painterResource(i, composerStartRestartGroup, i4 & 14);
                String contentDescription = aepIconStyle2.getContentDescription();
                modifier = aepIconStyle2.getModifier();
                if (modifier == null) {
                    modifier = Modifier.Companion;
                }
                Modifier.Companion companion = modifier;
                tint = aepIconStyle2.getTint();
                composerStartRestartGroup.startReplaceableGroup(2024441721);
                if (tint == null) {
                    j = tint.unbox-impl();
                } else {
                    j = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).unbox-impl();
                }
                composerStartRestartGroup.endReplaceableGroup();
                IconKt.Icon-ww6aTOc(painterPainterResource, contentDescription, companion, j, composerStartRestartGroup, 8, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            aepIconStyle2 = aepIconStyle;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1845496553, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepIconComposable (AepIconComposable.kt:27)");
            }
            Painter painterPainterResource2 = PainterResources_androidKt.painterResource(i, composerStartRestartGroup, i4 & 14);
            String contentDescription2 = aepIconStyle2.getContentDescription();
            modifier = aepIconStyle2.getModifier();
            if (modifier == null) {
                modifier = Modifier.Companion;
            }
            Modifier.Companion companion2 = modifier;
            tint = aepIconStyle2.getTint();
            composerStartRestartGroup.startReplaceableGroup(2024441721);
            if (tint == null) {
                j = tint.unbox-impl();
            } else {
                j = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).unbox-impl();
            }
            composerStartRestartGroup.endReplaceableGroup();
            IconKt.Icon-ww6aTOc(painterPainterResource2, contentDescription2, companion2, j, composerStartRestartGroup, 8, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            aepIconStyle2 = aepIconStyle;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepIconComposableKt.AepIconComposable.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i6) {
                AepIconComposableKt.AepIconComposable(i, aepIconStyle2, composer2, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
            }
        });
    }
}
