package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemCtaConfiguration;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "colorStates", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "fontSize", "", "fontWeight", "Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "lineHeight", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;ILcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;I)V", "getText", "()Ljava/lang/String;", "getColorStates", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "getFontSize", "()I", "getFontWeight", "()Lcom/disney/wdpro/ma/jetpack/compose/ui/theme/hyperion/MAHyperionTypography$HyperionFontWeight;", "getLineHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGPlusActionItemCtaConfiguration {
    public static final int $stable = MAHyperionColorSelectionStates.$stable;

    @NotNull
    private final MAHyperionColorSelectionStates colorStates;
    private final int fontSize;

    @NotNull
    private final MAHyperionTypography.HyperionFontWeight fontWeight;
    private final int lineHeight;

    @NotNull
    private final String text;

    public OrionGPlusActionItemCtaConfiguration(@NotNull String str, @NotNull MAHyperionColorSelectionStates mAHyperionColorSelectionStates, int i, @NotNull MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i2) {
        Intrinsics.checkNotNullParameter(str, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates, "colorStates");
        Intrinsics.checkNotNullParameter(hyperionFontWeight, "fontWeight");
        this.text = str;
        this.colorStates = mAHyperionColorSelectionStates;
        this.fontSize = i;
        this.fontWeight = hyperionFontWeight;
        this.lineHeight = i2;
    }

    public static /* synthetic */ OrionGPlusActionItemCtaConfiguration copy$default(OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration, String str, MAHyperionColorSelectionStates mAHyperionColorSelectionStates, int i, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = orionGPlusActionItemCtaConfiguration.text;
        }
        if ((i3 & 2) != 0) {
            mAHyperionColorSelectionStates = orionGPlusActionItemCtaConfiguration.colorStates;
        }
        if ((i3 & 4) != 0) {
            i = orionGPlusActionItemCtaConfiguration.fontSize;
        }
        if ((i3 & 8) != 0) {
            hyperionFontWeight = orionGPlusActionItemCtaConfiguration.fontWeight;
        }
        if ((i3 & 16) != 0) {
            i2 = orionGPlusActionItemCtaConfiguration.lineHeight;
        }
        int i4 = i2;
        int i5 = i;
        return orionGPlusActionItemCtaConfiguration.copy(str, mAHyperionColorSelectionStates, i5, hyperionFontWeight, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAHyperionColorSelectionStates getColorStates() {
        return this.colorStates;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLineHeight() {
        return this.lineHeight;
    }

    @NotNull
    public final OrionGPlusActionItemCtaConfiguration copy(@NotNull String text, @NotNull MAHyperionColorSelectionStates colorStates, int fontSize, @NotNull MAHyperionTypography.HyperionFontWeight fontWeight, int lineHeight) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(colorStates, "colorStates");
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        return new OrionGPlusActionItemCtaConfiguration(text, colorStates, fontSize, fontWeight, lineHeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGPlusActionItemCtaConfiguration)) {
            return false;
        }
        OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration = (OrionGPlusActionItemCtaConfiguration) other;
        return Intrinsics.areEqual(this.text, orionGPlusActionItemCtaConfiguration.text) && Intrinsics.areEqual(this.colorStates, orionGPlusActionItemCtaConfiguration.colorStates) && this.fontSize == orionGPlusActionItemCtaConfiguration.fontSize && this.fontWeight == orionGPlusActionItemCtaConfiguration.fontWeight && this.lineHeight == orionGPlusActionItemCtaConfiguration.lineHeight;
    }

    @NotNull
    public final MAHyperionColorSelectionStates getColorStates() {
        return this.colorStates;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    public final MAHyperionTypography.HyperionFontWeight getFontWeight() {
        return this.fontWeight;
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + this.colorStates.hashCode()) * 31) + Integer.hashCode(this.fontSize)) * 31) + this.fontWeight.hashCode()) * 31) + Integer.hashCode(this.lineHeight);
    }

    @NotNull
    public String toString() {
        return "OrionGPlusActionItemCtaConfiguration(text=" + this.text + ", colorStates=" + this.colorStates + ", fontSize=" + this.fontSize + ", fontWeight=" + this.fontWeight + ", lineHeight=" + this.lineHeight + ")";
    }

    public /* synthetic */ OrionGPlusActionItemCtaConfiguration(String str, MAHyperionColorSelectionStates mAHyperionColorSelectionStates, int i, MAHyperionTypography.HyperionFontWeight hyperionFontWeight, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? OrionGPlusActionItemComposableDefaults.INSTANCE.getCtaConfigColorStates() : mAHyperionColorSelectionStates, (i3 & 4) != 0 ? 14 : i, (i3 & 8) != 0 ? OrionGPlusActionItemComposableDefaults.INSTANCE.getCtaConfig_fontWeight() : hyperionFontWeight, (i3 & 16) != 0 ? 21 : i2);
    }
}
