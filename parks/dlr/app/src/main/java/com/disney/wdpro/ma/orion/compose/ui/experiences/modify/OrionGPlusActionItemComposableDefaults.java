package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.ui.graphics.v1;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import j3.m0;
import j3.p2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\tR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010 \u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemComposableDefaults;", "", "<init>", "()V", "", "peptasiaIconDefaultSize", "F", "", "textConfig_textFontSize", "I", "textConfig_lineHeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "textConfig_fontWeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getTextConfig_fontWeight", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "ctaConfig_textFontSize", "ctaConfig_lineHeight", "ctaConfig_fontWeight", "getCtaConfig_fontWeight", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "ctaConfigColorStates", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "getCtaConfigColorStates", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "Lj3/p2;", "boldSpanStyle", "Lj3/p2;", "getBoldSpanStyle", "()Lj3/p2;", "normalSpanStyle", "getNormalSpanStyle", "heavySpanStyle", "getHeavySpanStyle", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGPlusActionItemComposableDefaults {
    public static final int $stable;

    @NotNull
    public static final OrionGPlusActionItemComposableDefaults INSTANCE = new OrionGPlusActionItemComposableDefaults();

    @NotNull
    private static final p2 boldSpanStyle;

    @NotNull
    private static final MAHyperionColorSelectionStates ctaConfigColorStates;

    @NotNull
    private static final MAHyperionTypography.HyperionFontWeight ctaConfig_fontWeight;
    public static final int ctaConfig_lineHeight = 21;
    public static final int ctaConfig_textFontSize = 14;

    @NotNull
    private static final p2 heavySpanStyle;

    @NotNull
    private static final p2 normalSpanStyle;
    public static final float peptasiaIconDefaultSize = 16.0f;

    @NotNull
    private static final MAHyperionTypography.HyperionFontWeight textConfig_fontWeight;
    public static final int textConfig_lineHeight = 21;
    public static final int textConfig_textFontSize = 14;

    static {
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
        textConfig_fontWeight = hyperionFontWeight;
        ctaConfig_fontWeight = hyperionFontWeight;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        ctaConfigColorStates = new MAHyperionColorSelectionStates(mAHyperionColors.getBlue().getColor700-0d7_KjU(), androidx.compose.ui.graphics.i0.b.k(), mAHyperionColors.getCoolGrey().getColor700-0d7_KjU(), (DefaultConstructorMarker) null);
        boldSpanStyle = new p2(0L, x3.w.i(18), hyperionFontWeight.getValue(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, x3.w.i(0), (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65401, (DefaultConstructorMarker) null);
        normalSpanStyle = new p2(0L, x3.w.i(14), MAHyperionTypography.HyperionFontWeight.ROMAN_400.getValue(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, x3.w.i(0), (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65401, (DefaultConstructorMarker) null);
        heavySpanStyle = new p2(0L, x3.w.i(14), MAHyperionTypography.HyperionFontWeight.HEAVY_700.getValue(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, x3.w.i(0), (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65401, (DefaultConstructorMarker) null);
        $stable = MAHyperionColorSelectionStates.$stable;
    }

    private OrionGPlusActionItemComposableDefaults() {
    }

    @NotNull
    public final p2 getBoldSpanStyle() {
        return boldSpanStyle;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getCtaConfigColorStates() {
        return ctaConfigColorStates;
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getCtaConfig_fontWeight() {
        return ctaConfig_fontWeight;
    }

    @NotNull
    public final p2 getHeavySpanStyle() {
        return heavySpanStyle;
    }

    @NotNull
    public final p2 getNormalSpanStyle() {
        return normalSpanStyle;
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getTextConfig_fontWeight() {
        return textConfig_fontWeight;
    }
}
