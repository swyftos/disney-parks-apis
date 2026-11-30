package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepIconStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepIcon.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"AepIcon", "", "model", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "iconStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepIconKt {
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
    public static final void AepIcon(final AepIcon aepIcon, AepIconStyle aepIconStyle, Composer composer, final int i, final int i2) {
        int i3;
        final AepIconStyle aepIconStyle2;
        Modifier modifier;
        Color tint;
        long j;
        Intrinsics.checkNotNullParameter(aepIcon, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1204372467);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(aepIcon) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 16;
        }
        if (i4 != 2 || (i3 & 91) != 18 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    aepIconStyle2 = new AepIconStyle(null, null, null, 7, null);
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1204372467, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepIcon (AepIcon.kt:28)");
                }
                Painter painterPainterResource = PainterResources_androidKt.painterResource(aepIcon.getDrawableId(), composerStartRestartGroup, 0);
                String contentDescription = aepIconStyle2.getContentDescription();
                modifier = aepIconStyle2.getModifier();
                if (modifier == null) {
                    modifier = (Modifier) Modifier.Companion;
                }
                Modifier modifier2 = modifier;
                tint = aepIconStyle2.getTint();
                composerStartRestartGroup.startReplaceableGroup(-858423286);
                if (tint == null) {
                    j = tint.unbox-impl();
                } else {
                    CompositionLocal localContentColor = ContentColorKt.getLocalContentColor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContentColor);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    j = ((Color) objConsume).unbox-impl();
                }
                composerStartRestartGroup.endReplaceableGroup();
                IconKt.Icon-ww6aTOc(painterPainterResource, contentDescription, modifier2, j, composerStartRestartGroup, 8, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            aepIconStyle2 = aepIconStyle;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1204372467, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepIcon (AepIcon.kt:28)");
            }
            Painter painterPainterResource2 = PainterResources_androidKt.painterResource(aepIcon.getDrawableId(), composerStartRestartGroup, 0);
            String contentDescription2 = aepIconStyle2.getContentDescription();
            modifier = aepIconStyle2.getModifier();
            if (modifier == null) {
                modifier = (Modifier) Modifier.Companion;
            }
            Modifier modifier3 = modifier;
            tint = aepIconStyle2.getTint();
            composerStartRestartGroup.startReplaceableGroup(-858423286);
            if (tint == null) {
                j = tint.unbox-impl();
            } else {
                CompositionLocal localContentColor2 = ContentColorKt.getLocalContentColor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContentColor2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                j = ((Color) objConsume2).unbox-impl();
            }
            composerStartRestartGroup.endReplaceableGroup();
            IconKt.Icon-ww6aTOc(painterPainterResource2, contentDescription2, modifier3, j, composerStartRestartGroup, 8, 0);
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
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepIconKt.AepIcon.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i5) {
                AepIconKt.AepIcon(aepIcon, aepIconStyle2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
