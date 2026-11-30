package com.disney.wdpro.ma.orion.compose.ui.experiences.toggle;

import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableDefaults;", "", "<init>", "()V", "", "peptasiaIconDefaultSize", "F", "", "textConfig_textFontSize", "I", "textConfig_lineHeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "textConfig_fontWeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getTextConfig_fontWeight", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "Landroidx/compose/ui/graphics/i0;", "textConfig_textColor", "J", "getTextConfig_textColor-0d7_KjU", "()J", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLightningLaneToggleComposableDefaults {
    public static final int $stable = 0;
    public static final float peptasiaIconDefaultSize = 16.0f;
    public static final int textConfig_lineHeight = 21;
    public static final int textConfig_textFontSize = 14;

    @NotNull
    public static final OrionLightningLaneToggleComposableDefaults INSTANCE = new OrionLightningLaneToggleComposableDefaults();

    @NotNull
    private static final MAHyperionTypography.HyperionFontWeight textConfig_fontWeight = MAHyperionTypography.HyperionFontWeight.BLACK_900;
    private static final long textConfig_textColor = MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU();

    private OrionLightningLaneToggleComposableDefaults() {
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getTextConfig_fontWeight() {
        return textConfig_fontWeight;
    }

    /* JADX INFO: renamed from: getTextConfig_textColor-0d7_KjU, reason: not valid java name */
    public final long m291getTextConfig_textColor0d7_KjU() {
        return textConfig_textColor;
    }
}
