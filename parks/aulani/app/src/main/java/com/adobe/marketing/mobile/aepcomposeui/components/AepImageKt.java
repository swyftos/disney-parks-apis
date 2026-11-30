package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.ImageKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepImage.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"AepImage", "", "content", "Landroidx/compose/ui/graphics/painter/Painter;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "(Landroidx/compose/ui/graphics/painter/Painter;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepImageKt {
    public static final void AepImage(final Painter painter, AepImageStyle aepImageStyle, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(painter, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(622291675);
        final AepImageStyle aepImageStyle2 = (i2 & 2) != 0 ? new AepImageStyle(null, null, null, null, null, null, 63, null) : aepImageStyle;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(622291675, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepImage (AepImage.kt:29)");
        }
        String contentDescription = aepImageStyle2.getContentDescription();
        if (contentDescription == null) {
            contentDescription = "";
        }
        Modifier modifier = aepImageStyle2.getModifier();
        if (modifier == null) {
            modifier = (Modifier) Modifier.Companion;
        }
        Alignment alignment = aepImageStyle2.getAlignment();
        if (alignment == null) {
            alignment = Alignment.Companion.getCenter();
        }
        ContentScale contentScale = aepImageStyle2.getContentScale();
        if (contentScale == null) {
            contentScale = ContentScale.Companion.getFit();
        }
        Float alpha = aepImageStyle2.getAlpha();
        ImageKt.Image(painter, contentDescription, modifier, alignment, contentScale, alpha != null ? alpha.floatValue() : 1.0f, aepImageStyle2.getColorFilter(), composerStartRestartGroup, 8, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepImageKt.AepImage.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                AepImageKt.AepImage(painter, aepImageStyle2, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
