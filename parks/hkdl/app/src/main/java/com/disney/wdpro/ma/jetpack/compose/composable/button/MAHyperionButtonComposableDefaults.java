package com.disney.wdpro.ma.jetpack.compose.composable.button;

import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypographyKt;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableDefaults;", "", "<init>", "()V", "Lu3/h;", "ButtonHorizontalPadding", "F", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/r2;", "ContentPadding", "Landroidx/compose/foundation/layout/r2;", "getContentPadding", "()Landroidx/compose/foundation/layout/r2;", "ButtonCornerRadius", "getButtonCornerRadius-D9Ej5fM", "()F", "ButtonStrokeWidth", "getButtonStrokeWidth-D9Ej5fM", "IconSpacing", "getIconSpacing-D9Ej5fM", "", "fontSize", "I", "", "debounceClickDelay", "J", "Lk3/l;", "fontFamily", "Lk3/l;", "getFontFamily", "()Lk3/l;", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "fontWeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getFontWeight", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "ma-jetpack-compose_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionButtonComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionButtonComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,397:1\n113#2:398\n113#2:399\n113#2:400\n113#2:401\n113#2:402\n*S KotlinDebug\n*F\n+ 1 MAHyperionButtonComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionButtonComposableDefaults\n*L\n378#1:398\n379#1:399\n388#1:400\n389#1:401\n390#1:402\n*E\n"})
public final class MAHyperionButtonComposableDefaults {
    public static final int $stable = 0;
    private static final float ButtonCornerRadius;
    private static final float ButtonHorizontalPadding;
    private static final float ButtonStrokeWidth;
    private static final float ButtonVerticalPadding;
    private static final r2 ContentPadding;
    public static final MAHyperionButtonComposableDefaults INSTANCE = new MAHyperionButtonComposableDefaults();
    private static final float IconSpacing;
    public static final long debounceClickDelay = 1000;
    private static final k3.l fontFamily;
    public static final int fontSize = 16;
    private static final MAHyperionTypography.HyperionFontWeight fontWeight;

    static {
        float fH = u3.h.h(24);
        ButtonHorizontalPadding = fH;
        float fH2 = u3.h.h(12);
        ButtonVerticalPadding = fH2;
        ContentPadding = o2.h(fH, fH2, fH, fH2);
        ButtonCornerRadius = u3.h.h(22);
        ButtonStrokeWidth = u3.h.h(2);
        IconSpacing = u3.h.h(8);
        fontFamily = MAHyperionTypographyKt.getMAFontFamily();
        fontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
    }

    private MAHyperionButtonComposableDefaults() {
    }

    /* JADX INFO: renamed from: getButtonCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m29getButtonCornerRadiusD9Ej5fM() {
        return ButtonCornerRadius;
    }

    /* JADX INFO: renamed from: getButtonStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m30getButtonStrokeWidthD9Ej5fM() {
        return ButtonStrokeWidth;
    }

    public final r2 getContentPadding() {
        return ContentPadding;
    }

    public final k3.l getFontFamily() {
        return fontFamily;
    }

    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return fontWeight;
    }

    /* JADX INFO: renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m31getIconSpacingD9Ej5fM() {
        return IconSpacing;
    }
}
