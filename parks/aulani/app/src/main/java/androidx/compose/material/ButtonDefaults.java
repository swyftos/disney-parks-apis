package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020#H\u0007¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020#H\u0007¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020#H\u0007¢\u0006\u0004\b-\u0010+R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0014\u0010\u000eR\u000e\u0010.\u001a\u00020/X\u0086T¢\u0006\u0002\n\u0000R\u0013\u00100\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b1\u0010\u000eR\u0011\u00102\u001a\u0002038G¢\u0006\u0006\u001a\u0004\b4\u00105R\u0010\u00106\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0011\u00107\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000b¨\u00069"}, d2 = {"Landroidx/compose/material/ButtonDefaults;", "", "<init>", "()V", "ButtonHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ButtonVerticalPadding", "ContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "MinWidth", "getMinWidth-D9Ej5fM", "()F", "MinHeight", "getMinHeight-D9Ej5fM", "IconSize", "getIconSize-D9Ej5fM", "IconSpacing", "getIconSpacing-D9Ej5fM", "elevation", "Landroidx/compose/material/ButtonElevation;", "defaultElevation", "pressedElevation", "disabledElevation", "elevation-yajeYGU", "(FFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonElevation;", "hoveredElevation", "focusedElevation", "elevation-R_JCAzs", "(FFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonElevation;", "buttonColors", "Landroidx/compose/material/ButtonColors;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledBackgroundColor", "disabledContentColor", "buttonColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonColors;", "outlinedButtonColors", "outlinedButtonColors-RGew2ao", "(JJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/ButtonColors;", "textButtonColors", "textButtonColors-RGew2ao", "OutlinedBorderOpacity", "", "OutlinedBorderSize", "getOutlinedBorderSize-D9Ej5fM", "outlinedBorder", "Landroidx/compose/foundation/BorderStroke;", "getOutlinedBorder", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "TextButtonHorizontalPadding", "TextButtonContentPadding", "getTextButtonContentPadding", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ButtonDefaults {
    public static final int $stable = 0;
    private static final float ButtonHorizontalPadding = 0.0f;
    private static final float ButtonVerticalPadding = 0.0f;
    private static final PaddingValues ContentPadding = null;
    public static final ButtonDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;
    private static final float IconSpacing = 0.0f;
    private static final float MinHeight = 0.0f;
    private static final float MinWidth = 0.0f;
    public static final float OutlinedBorderOpacity = 0.12f;
    private static final float OutlinedBorderSize = 0.0f;
    private static final PaddingValues TextButtonContentPadding = null;
    private static final float TextButtonHorizontalPadding = 0.0f;

    private ButtonDefaults() {
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m2248getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m2247getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m2245getIconSizeD9Ej5fM() {
        return IconSize;
    }

    /* JADX INFO: renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m2246getIconSpacingD9Ej5fM() {
        return IconSpacing;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use another overload of elevation")
    /* JADX INFO: renamed from: elevation-yajeYGU, reason: not valid java name */
    public final /* synthetic */ ButtonElevation m2244elevationyajeYGU(float r13, float r14, float r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, 1428576874, "C(elevation)N(defaultElevation:c#ui.unit.Dp,pressedElevation:c#ui.unit.Dp,disabledElevation:c#ui.unit.Dp)347@14836L185:Button.kt#jmzs0o");
        if ((r18 & 1) == 0) goto L5;
        r13 = Dp.constructor-impl(2);
    L5:
        float r4 = r13;
        if ((r18 & 2) == 0) goto L8;
        r14 = Dp.constructor-impl(8);
    L8:
        float r5 = r14;
        if ((r18 & 4) == 0) goto L11;
        r15 = Dp.constructor-impl(0);
    L11:
        float r6 = r15;
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(1428576874, r17, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:347)");
    L14:
        float r19 = 4;
        ButtonElevation r12 = m2243elevationR_JCAzs(r4, r5, r6, Dp.constructor-impl(r19), Dp.constructor-impl(r19), r16, ((((r17 & 14) | 27648) | (r17 & 112)) | (r17 & 896)) | ((r17 << 6) & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r12;
    }

    /* JADX INFO: renamed from: elevation-R_JCAzs, reason: not valid java name */
    public final ButtonElevation m2243elevationR_JCAzs(float r11, float r12, float r13, float r14, float r15, Composer r16, int r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r16, -737170518, "C(elevation)N(defaultElevation:c#ui.unit.Dp,pressedElevation:c#ui.unit.Dp,disabledElevation:c#ui.unit.Dp,hoveredElevation:c#ui.unit.Dp,focusedElevation:c#ui.unit.Dp)375@15987L499:Button.kt#jmzs0o");
        if ((r18 & 1) == 0) goto L5;
        r11 = Dp.constructor-impl(2);
    L5:
        float r4 = r11;
        if ((r18 & 2) == 0) goto L8;
        r12 = Dp.constructor-impl(8);
    L8:
        float r5 = r12;
        boolean r19 = false;
        if ((r18 & 4) == 0) goto L11;
        r13 = Dp.constructor-impl(0);
    L11:
        float r6 = r13;
        if ((r18 & 8) == 0) goto L14;
        float r7 = Dp.constructor-impl(4);
    L16:
        if ((r18 & 16) == 0) goto L18;
        float r8 = Dp.constructor-impl(4);
    L20:
        if (ComposerKt.isTraceInProgress() == false) goto L22;
        ComposerKt.traceEventStart(-737170518, r17, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:374)");
    L22:
        ComposerKt.sourceInformationMarkerStart(r16, 248745853, "CC(remember):Button.kt#9igjgp");
        if (((r17 & 14) ^ 6) <= 4) goto L27;
        if (r16.changed(r4) == false) goto L27;
    L28:
        boolean r110 = true;
    L31:
        if (((r17 & 112) ^ 48) <= 32) goto L35;
        if (r16.changed(r5) == false) goto L35;
    L36:
        boolean r111 = true;
    L38:
        boolean r112 = r110 | r111;
        if (((r17 & 896) ^ 384) <= 256) goto L43;
        if (r16.changed(r6) == false) goto L43;
    L44:
        boolean r113 = true;
    L46:
        boolean r114 = r112 | r113;
        if (((r17 & 7168) ^ 3072) <= 2048) goto L51;
        if (r16.changed(r7) == false) goto L51;
    L52:
        boolean r115 = true;
    L54:
        boolean r116 = r114 | r115;
        if (((57344 & r17) ^ 24576) <= 16384) goto L59;
        if (r16.changed(r8) == false) goto L59;
    L60:
        r19 = true;
    L61:
        boolean r117 = r116 | r19;
        Object r118 = r16.rememberedValue();
        if (r117 == false) goto L64;
    L65:
        DefaultButtonElevation r3 = new DefaultButtonElevation(r4, r5, r6, r7, r8, null);
        r16.updateRememberedValue(r3);
        r118 = r3;
    L66:
        DefaultButtonElevation r119 = (DefaultButtonElevation) r118;
        ComposerKt.sourceInformationMarkerEnd(r16);
        if (ComposerKt.isTraceInProgress() == false) goto L69;
        ComposerKt.traceEventEnd();
    L69:
        ComposerKt.sourceInformationMarkerEnd(r16);
        return r119;
    L64:
        if (r118 != Composer.Companion.getEmpty()) goto L66;
    L59:
        if ((r17 & 24576) != 16384) goto L61;
    L51:
        if ((r17 & 3072) == 2048) goto L52;
        r115 = false;
    L43:
        if ((r17 & 384) == 256) goto L44;
        r113 = false;
    L35:
        if ((r17 & 48) == 32) goto L36;
        r111 = false;
    L27:
        if ((r17 & 6) == 4) goto L28;
        r110 = false;
        goto L31
    L18:
        r8 = r15;
        goto L20
    L14:
        r7 = r14;
        goto L16
    }

    /* JADX INFO: renamed from: buttonColors-ro_MJ88, reason: not valid java name */
    public final ButtonColors m2242buttonColorsro_MJ88(long r21, long r23, long r25, long r27, Composer r29, int r30, int r31) {
        ComposerKt.sourceInformationMarkerStart(r29, 1870371134, "C(buttonColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,disabledBackgroundColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color)403@17055L6,404@17101L32,406@17202L6,408@17301L6,410@17382L6,410@17425L8:Button.kt#jmzs0o");
        if ((r31 & 1) == 0) goto L5;
        long r8 = MaterialTheme.INSTANCE.getColors(r29, 6).m2277getPrimary0d7_KjU();
    L7:
        if ((r31 & 2) == 0) goto L9;
        long r10 = ColorsKt.m2295contentColorForek8zF_U(r8, r29, r30 & 14);
    L11:
        if ((r31 & 4) == 0) goto L13;
        long r12 = ColorKt.compositeOver--OWjLjI(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r29, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), MaterialTheme.INSTANCE.getColors(r29, 6).m2281getSurface0d7_KjU());
    L15:
        if ((r31 & 8) == 0) goto L17;
        long r14 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r29, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r29, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L19:
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventStart(1870371134, r30, -1, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:412)");
    L21:
        DefaultButtonColors r7 = new DefaultButtonColors(r8, r10, r12, r14, null);
        if (ComposerKt.isTraceInProgress() == false) goto L24;
        ComposerKt.traceEventEnd();
    L24:
        ComposerKt.sourceInformationMarkerEnd(r29);
        return r7;
    L17:
        r14 = r27;
        goto L19
    L13:
        r12 = r25;
        goto L15
    L9:
        r10 = r23;
        goto L11
    L5:
        r8 = r21;
        goto L7
    }

    /* JADX INFO: renamed from: outlinedButtonColors-RGew2ao, reason: not valid java name */
    public final ButtonColors m2250outlinedButtonColorsRGew2ao(long r20, long r22, long r24, Composer r26, int r27, int r28) {
        ComposerKt.sourceInformationMarkerStart(r26, -2124406093, "C(outlinedButtonColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color)429@18202L6,430@18262L6,432@18342L6,432@18385L8:Button.kt#jmzs0o");
        if ((r28 & 1) == 0) goto L5;
        long r7 = MaterialTheme.INSTANCE.getColors(r26, 6).m2281getSurface0d7_KjU();
    L7:
        if ((r28 & 2) == 0) goto L9;
        long r9 = MaterialTheme.INSTANCE.getColors(r26, 6).m2277getPrimary0d7_KjU();
    L11:
        if ((r28 & 4) == 0) goto L13;
        long r13 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r26, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r26, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventStart(-2124406093, r27, -1, "androidx.compose.material.ButtonDefaults.outlinedButtonColors (Button.kt:434)");
    L17:
        DefaultButtonColors r6 = new DefaultButtonColors(r7, r9, r7, r13, null);
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventEnd();
    L20:
        ComposerKt.sourceInformationMarkerEnd(r26);
        return r6;
    L13:
        r13 = r24;
        goto L15
    L9:
        r9 = r22;
        goto L11
    L5:
        r7 = r20;
        goto L7
    }

    /* JADX INFO: renamed from: textButtonColors-RGew2ao, reason: not valid java name */
    public final ButtonColors m2251textButtonColorsRGew2ao(long r19, long r21, long r23, Composer r25, int r26, int r27) {
        ComposerKt.sourceInformationMarkerStart(r25, 182742216, "C(textButtonColors)N(backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,disabledContentColor:c#ui.graphics.Color)452@19182L6,454@19262L6,454@19305L8:Button.kt#jmzs0o");
        if ((r27 & 1) == 0) goto L5;
        long r6 = Color.Companion.getTransparent-0d7_KjU();
    L7:
        if ((r27 & 2) == 0) goto L9;
        long r8 = MaterialTheme.INSTANCE.getColors(r25, 6).m2277getPrimary0d7_KjU();
    L11:
        if ((r27 & 4) == 0) goto L13;
        long r12 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r25, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r25, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventStart(182742216, r26, -1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:456)");
    L17:
        DefaultButtonColors r5 = new DefaultButtonColors(r6, r8, r6, r12, null);
        if (ComposerKt.isTraceInProgress() == false) goto L20;
        ComposerKt.traceEventEnd();
    L20:
        ComposerKt.sourceInformationMarkerEnd(r25);
        return r5;
    L13:
        r12 = r23;
        goto L15
    L9:
        r8 = r21;
        goto L11
    L5:
        r6 = r19;
        goto L7
    }

    /* JADX INFO: renamed from: getOutlinedBorderSize-D9Ej5fM, reason: not valid java name */
    public final float m2249getOutlinedBorderSizeD9Ej5fM() {
        return OutlinedBorderSize;
    }

    public final BorderStroke getOutlinedBorder(Composer r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r9, -2091313033, "C(<get-outlinedBorder>)475@20035L6:Button.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-2091313033, r10, -1, "androidx.compose.material.ButtonDefaults.<get-outlinedBorder> (Button.kt:473)");
    L5:
        BorderStroke r8 = BorderStrokeKt.m380BorderStrokecXLIe8U(OutlinedBorderSize, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r9, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r8;
    }

    public final PaddingValues getTextButtonContentPadding() {
        return TextButtonContentPadding;
    }

    static {
        INSTANCE = new ButtonDefaults();
        float r0 = Dp.constructor-impl(16);
        ButtonHorizontalPadding = r0;
        float r1 = 8;
        float r2 = Dp.constructor-impl(r1);
        ButtonVerticalPadding = r2;
        PaddingValues r3 = PaddingKt.m1020PaddingValuesa9UjIt4(r0, r2, r0, r2);
        ContentPadding = r3;
        MinWidth = Dp.constructor-impl(64);
        MinHeight = Dp.constructor-impl(36);
        IconSize = Dp.constructor-impl(18);
        IconSpacing = Dp.constructor-impl(r1);
        OutlinedBorderSize = Dp.constructor-impl(1);
        float r4 = Dp.constructor-impl(r1);
        TextButtonHorizontalPadding = r4;
        TextButtonContentPadding = PaddingKt.m1020PaddingValuesa9UjIt4(r4, r3.mo959calculateTopPaddingD9Ej5fM(), r4, r3.mo956calculateBottomPaddingD9Ej5fM());
    }
}
