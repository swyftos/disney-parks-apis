package com.disney.wdpro.support.flex;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorFlex.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/flex/ColorFlex;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/disney/wdpro/support/flex/ColorUI;", "borderColor", "textColor", "(Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;)V", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getBorderColor", "getTextColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ColorFlex {
    private final ColorUI backgroundColor;
    private final ColorUI borderColor;
    private final ColorUI textColor;

    public ColorFlex() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ColorFlex copy$default(ColorFlex colorFlex, ColorUI colorUI, ColorUI colorUI2, ColorUI colorUI3, int i, Object obj) {
        if ((i & 1) != 0) {
            colorUI = colorFlex.backgroundColor;
        }
        if ((i & 2) != 0) {
            colorUI2 = colorFlex.borderColor;
        }
        if ((i & 4) != 0) {
            colorUI3 = colorFlex.textColor;
        }
        return colorFlex.copy(colorUI, colorUI2, colorUI3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorUI getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorUI getTextColor() {
        return this.textColor;
    }

    public final ColorFlex copy(ColorUI backgroundColor, ColorUI borderColor, ColorUI textColor) {
        Intrinsics.checkNotNullParameter(backgroundColor, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        Intrinsics.checkNotNullParameter(borderColor, "borderColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        return new ColorFlex(backgroundColor, borderColor, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorFlex)) {
            return false;
        }
        ColorFlex colorFlex = (ColorFlex) other;
        return Intrinsics.areEqual(this.backgroundColor, colorFlex.backgroundColor) && Intrinsics.areEqual(this.borderColor, colorFlex.borderColor) && Intrinsics.areEqual(this.textColor, colorFlex.textColor);
    }

    public int hashCode() {
        return (((this.backgroundColor.hashCode() * 31) + this.borderColor.hashCode()) * 31) + this.textColor.hashCode();
    }

    public String toString() {
        return "ColorFlex(backgroundColor=" + this.backgroundColor + ", borderColor=" + this.borderColor + ", textColor=" + this.textColor + ')';
    }

    public ColorFlex(ColorUI colorUI, ColorUI colorUI2, ColorUI colorUI3) {
        Intrinsics.checkNotNullParameter(colorUI, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        Intrinsics.checkNotNullParameter(colorUI2, "borderColor");
        Intrinsics.checkNotNullParameter(colorUI3, "textColor");
        this.backgroundColor = colorUI;
        this.borderColor = colorUI2;
        this.textColor = colorUI3;
    }

    public /* synthetic */ ColorFlex(ColorUI colorUI, ColorUI colorUI2, ColorUI colorUI3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ColorUI(null, 1, null) : colorUI, (i & 2) != 0 ? new ColorUI(null, 1, null) : colorUI2, (i & 4) != 0 ? new ColorUI(null, 1, null) : colorUI3);
    }

    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    public final ColorUI getBorderColor() {
        return this.borderColor;
    }

    public final ColorUI getTextColor() {
        return this.textColor;
    }
}
