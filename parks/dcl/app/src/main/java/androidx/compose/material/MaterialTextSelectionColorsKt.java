package androidx.compose.material;

import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MaterialTextSelectionColors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\f\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a2\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\"\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/material/Colors;", "colors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "rememberTextSelectionColors", "(Landroidx/compose/material/Colors;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_SELECTION_COLOR, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "calculateSelectionBackgroundColor-ysEtTa8", "(JJJ)J", "calculateSelectionBackgroundColor", "", "binarySearchForAccessibleSelectionColorAlpha-ysEtTa8", "(JJJ)F", "binarySearchForAccessibleSelectionColorAlpha", "selectionColorAlpha", "calculateContrastRatio-nb2GgbA", "(JFJJ)F", "calculateContrastRatio", AnalyticsConstants.APP_STATE_FOREGROUND, "background", "calculateContrastRatio--OWjLjI", "(JJ)F", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTextSelectionColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTextSelectionColors.kt\nandroidx/compose/material/MaterialTextSelectionColorsKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,244:1\n708#2:245\n696#2:246\n75#3:247\n1247#4,6:248\n*S KotlinDebug\n*F\n+ 1 MaterialTextSelectionColors.kt\nandroidx/compose/material/MaterialTextSelectionColorsKt\n*L\n45#1:245\n45#1:246\n45#1:247\n47#1:248,6\n*E\n"})
public final class MaterialTextSelectionColorsKt {
    public static final SelectionColors rememberTextSelectionColors(Colors colors, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-721696685, i, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
        }
        long jM605getPrimary0d7_KjU = colors.m605getPrimary0d7_KjU();
        long jM598getBackground0d7_KjU = colors.m598getBackground0d7_KjU();
        composer.startReplaceGroup(1102762852);
        long jM622contentColorFor4WTKRHQ = ColorsKt.m622contentColorFor4WTKRHQ(colors, jM598getBackground0d7_KjU);
        if (jM622contentColorFor4WTKRHQ == 16) {
            jM622contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).getValue();
        }
        long j = jM622contentColorFor4WTKRHQ;
        composer.endReplaceGroup();
        long jM1262copywmQWz5c$default = Color.m1262copywmQWz5c$default(j, ContentAlpha.INSTANCE.getMedium(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        boolean zChanged = composer.changed(jM605getPrimary0d7_KjU) | composer.changed(jM598getBackground0d7_KjU) | composer.changed(jM1262copywmQWz5c$default);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            SelectionColors selectionColors = new SelectionColors(colors.m605getPrimary0d7_KjU(), m660calculateSelectionBackgroundColorysEtTa8(jM605getPrimary0d7_KjU, jM1262copywmQWz5c$default, jM598getBackground0d7_KjU), null);
            composer.updateRememberedValue(selectionColors);
            objRememberedValue = selectionColors;
        }
        SelectionColors selectionColors2 = (SelectionColors) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return selectionColors2;
    }

    /* JADX INFO: renamed from: calculateSelectionBackgroundColor-ysEtTa8, reason: not valid java name */
    public static final long m660calculateSelectionBackgroundColorysEtTa8(long j, long j2, long j3) {
        float fM657binarySearchForAccessibleSelectionColorAlphaysEtTa8;
        float fM659calculateContrastRationb2GgbA = m659calculateContrastRationb2GgbA(j, 0.4f, j2, j3);
        float fM659calculateContrastRationb2GgbA2 = m659calculateContrastRationb2GgbA(j, 0.2f, j2, j3);
        if (fM659calculateContrastRationb2GgbA >= 4.5f) {
            fM657binarySearchForAccessibleSelectionColorAlphaysEtTa8 = 0.4f;
        } else {
            fM657binarySearchForAccessibleSelectionColorAlphaysEtTa8 = fM659calculateContrastRationb2GgbA2 < 4.5f ? 0.2f : m657binarySearchForAccessibleSelectionColorAlphaysEtTa8(j, j2, j3);
        }
        return Color.m1262copywmQWz5c$default(j, fM657binarySearchForAccessibleSelectionColorAlphaysEtTa8, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: renamed from: binarySearchForAccessibleSelectionColorAlpha-ysEtTa8, reason: not valid java name */
    private static final float m657binarySearchForAccessibleSelectionColorAlphaysEtTa8(long j, long j2, long j3) {
        int i = 0;
        float f = 0.2f;
        float f2 = 0.4f;
        float f3 = 0.4f;
        while (i < 7) {
            long j4 = j;
            long j5 = j2;
            long j6 = j3;
            float fM659calculateContrastRationb2GgbA = (m659calculateContrastRationb2GgbA(j4, f2, j5, j6) / 4.5f) - 1.0f;
            if (0.0f <= fM659calculateContrastRationb2GgbA && fM659calculateContrastRationb2GgbA <= 0.01f) {
                return f2;
            }
            if (fM659calculateContrastRationb2GgbA < 0.0f) {
                f3 = f2;
            } else {
                f = f2;
            }
            f2 = (f3 + f) / 2.0f;
            i++;
            j = j4;
            j2 = j5;
            j3 = j6;
        }
        return f2;
    }

    /* JADX INFO: renamed from: calculateContrastRatio-nb2GgbA, reason: not valid java name */
    private static final float m659calculateContrastRationb2GgbA(long j, float f, long j2, long j3) {
        long jM1285compositeOverOWjLjI = ColorKt.m1285compositeOverOWjLjI(Color.m1262copywmQWz5c$default(j, f, 0.0f, 0.0f, 0.0f, 14, null), j3);
        return m658calculateContrastRatioOWjLjI(ColorKt.m1285compositeOverOWjLjI(j2, jM1285compositeOverOWjLjI), jM1285compositeOverOWjLjI);
    }

    /* JADX INFO: renamed from: calculateContrastRatio--OWjLjI, reason: not valid java name */
    public static final float m658calculateContrastRatioOWjLjI(long j, long j2) {
        float fM1286luminance8_81llA = ColorKt.m1286luminance8_81llA(j) + 0.05f;
        float fM1286luminance8_81llA2 = ColorKt.m1286luminance8_81llA(j2) + 0.05f;
        return Math.max(fM1286luminance8_81llA, fM1286luminance8_81llA2) / Math.min(fM1286luminance8_81llA, fM1286luminance8_81llA2);
    }
}
