package com.disney.wdpro.ma.jetpack.compose.composable;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypographyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableDefaults;", "", "<init>", "()V", "", "fontSize", "I", "Lx3/h;", "IconSpacing", "F", "getIconSpacing-D9Ej5fM", "()F", "Ln3/m;", "fontFamily", "Ln3/m;", "getFontFamily", "()Ln3/m;", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "fontWeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getFontWeight", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "ma-jetpack-compose_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAIconWithTextComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAIconWithTextComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,95:1\n113#2:96\n*S KotlinDebug\n*F\n+ 1 MAIconWithTextComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/MAIconWithTextComposableDefaults\n*L\n73#1:96\n*E\n"})
public final class MAIconWithTextComposableDefaults {
    public static final int $stable = 0;
    public static final int fontSize = 16;

    @NotNull
    public static final MAIconWithTextComposableDefaults INSTANCE = new MAIconWithTextComposableDefaults();
    private static final float IconSpacing = x3.h.h(8);

    @NotNull
    private static final m fontFamily = MAHyperionTypographyKt.getMAFontFamily();

    @NotNull
    private static final MAHyperionTypography.HyperionFontWeight fontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;

    private MAIconWithTextComposableDefaults() {
    }

    @NotNull
    public final m getFontFamily() {
        return fontFamily;
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return fontWeight;
    }

    /* JADX INFO: renamed from: getIconSpacing-D9Ej5fM, reason: not valid java name */
    public final float m218getIconSpacingD9Ej5fM() {
        return IconSpacing;
    }
}
