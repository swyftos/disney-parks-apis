package androidx.compose.material;

import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MaterialTextSelectionColors.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a'\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u000e\u0010\u0018\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"rememberTextSelectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "colors", "Landroidx/compose/material/Colors;", "(Landroidx/compose/material/Colors;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/text/selection/TextSelectionColors;", "calculateSelectionBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "selectionColor", "textColor", "backgroundColor", "calculateSelectionBackgroundColor-ysEtTa8", "(JJJ)J", "binarySearchForAccessibleSelectionColorAlpha", "", "binarySearchForAccessibleSelectionColorAlpha-ysEtTa8", "(JJJ)F", "calculateContrastRatio", "selectionColorAlpha", "calculateContrastRatio-nb2GgbA", "(JFJJ)F", "foreground", "background", "calculateContrastRatio--OWjLjI", "(JJ)F", "DefaultSelectionBackgroundAlpha", "MinimumSelectionBackgroundAlpha", "DesiredContrastRatio", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MaterialTextSelectionColorsKt {
    private static final float DefaultSelectionBackgroundAlpha = 0.4f;
    private static final float DesiredContrastRatio = 4.5f;
    private static final float MinimumSelectionBackgroundAlpha = 0.2f;

    public static final TextSelectionColors rememberTextSelectionColors(Colors r18, Composer r19, int r20) {
        ComposerKt.sourceInformationMarkerStart(r19, -721696685, "C(rememberTextSelectionColors)N(colors)45@1907L6,46@1926L418:MaterialTextSelectionColors.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-721696685, r20, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
    L5:
        long r4 = r18.m2277getPrimary0d7_KjU();
        long r8 = r18.m2270getBackground0d7_KjU();
        r19.startReplaceGroup(-2060761573);
        ComposerKt.sourceInformation(r19, "*44@1858L7");
        long r2 = ColorsKt.m2294contentColorFor4WTKRHQ(r18, r8);
        if (r2 != 16) goto L9;
        CompositionLocal r3 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r19, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r19.consume(r3);
        ComposerKt.sourceInformationMarkerEnd(r19);
        r2 = ((Color) r5).unbox-impl();
    L9:
        r19.endReplaceGroup();
        long r6 = Color.copy-wmQWz5c$default(r2, ContentAlpha.INSTANCE.getMedium(r19, 6), 0.0f, 0.0f, 0.0f, 14, null);
        ComposerKt.sourceInformationMarkerStart(r19, -2060758027, "CC(remember):MaterialTextSelectionColors.kt#9igjgp");
        boolean r7 = (r19.changed(r4) | r19.changed(r8)) | r19.changed(r6);
        Object r9 = r19.rememberedValue();
        if (r7 == false) goto L12;
    L13:
        TextSelectionColors r10 = new TextSelectionColors(r18.m2277getPrimary0d7_KjU(), m2390calculateSelectionBackgroundColorysEtTa8(r4, r6, r8), null);
        r19.updateRememberedValue(r10);
        r9 = r10;
    L14:
        TextSelectionColors r11 = (TextSelectionColors) r9;
        ComposerKt.sourceInformationMarkerEnd(r19);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r19);
        return r11;
    L12:
        if (r9 != Composer.Companion.getEmpty()) goto L14;
        goto L13
    }

    /* JADX INFO: renamed from: calculateSelectionBackgroundColor-ysEtTa8, reason: not valid java name */
    public static final long m2390calculateSelectionBackgroundColorysEtTa8(long r8, long r10, long r12) {
        float r9 = m2389calculateContrastRationb2GgbA(r8, DefaultSelectionBackgroundAlpha, r10, r12);
        float r11 = m2389calculateContrastRationb2GgbA(r8, 0.2f, r10, r12);
        if (r9 < DesiredContrastRatio) goto L7;
        float r13 = DefaultSelectionBackgroundAlpha;
    L11:
        return Color.copy-wmQWz5c$default(r8, r13, 0.0f, 0.0f, 0.0f, 14, null);
    L7:
        if (r11 >= DesiredContrastRatio) goto L9;
        r13 = 0.2f;
        goto L11
    L9:
        r13 = m2387binarySearchForAccessibleSelectionColorAlphaysEtTa8(r8, r10, r12);
        goto L11
    }

    /* JADX INFO: renamed from: binarySearchForAccessibleSelectionColorAlpha-ysEtTa8, reason: not valid java name */
    private static final float m2387binarySearchForAccessibleSelectionColorAlphaysEtTa8(long r10, long r12, long r14) {
        int r0 = 0;
        float r1 = 0.2f;
        float r4 = 0.4f;
        float r9 = 0.4f;
    L4:
        if (r0 >= 7) goto L15;
        long r2 = r10;
        long r5 = r12;
        long r7 = r14;
        float r11 = (m2389calculateContrastRationb2GgbA(r2, r4, r5, r7) / DesiredContrastRatio) - 1.0f;
        if (0.0f > r11) goto L11;
        if (r11 > 0.01f) goto L11;
        return r4;
    L11:
        if (r11 >= 0.0f) goto L13;
        r9 = r4;
    L14:
        r4 = (r9 + r1) / 2.0f;
        r0 = r0 + 1;
        r10 = r2;
        r12 = r5;
        r14 = r7;
        goto L4
    L13:
        r1 = r4;
        goto L14
    L15:
        return r4;
    }

    /* JADX INFO: renamed from: calculateContrastRatio-nb2GgbA, reason: not valid java name */
    private static final float m2389calculateContrastRationb2GgbA(long r8, float r10, long r11, long r13) {
        long r9 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(r8, r10, 0.0f, 0.0f, 0.0f, 14, null), r13);
        return m2388calculateContrastRatioOWjLjI(ColorKt.compositeOver--OWjLjI(r11, r9), r9);
    }

    /* JADX INFO: renamed from: calculateContrastRatio--OWjLjI, reason: not valid java name */
    public static final float m2388calculateContrastRatioOWjLjI(long r0, long r2) {
        float r1 = ColorKt.luminance-8_81llA(r0) + 0.05f;
        float r3 = ColorKt.luminance-8_81llA(r2) + 0.05f;
        return Math.max(r1, r3) / Math.min(r1, r3);
    }
}
