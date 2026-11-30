package com.disney.wdpro.support.flex;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/flex/ColorFlex;", "", "backgroundColor", "Lcom/disney/wdpro/support/flex/ColorUI;", "borderColor", "textColor", "<init>", "(Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;)V", "getBackgroundColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getBorderColor", "getTextColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ColorFlex {
    public static final int $stable = 8;

    @NotNull
    private final ColorUI backgroundColor;

    @NotNull
    private final ColorUI borderColor;

    @NotNull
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorUI getBorderColor() {
        return this.borderColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorUI getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final ColorFlex copy(@NotNull ColorUI backgroundColor, @NotNull ColorUI borderColor, @NotNull ColorUI textColor) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(borderColor, "borderColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        return new ColorFlex(backgroundColor, borderColor, textColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorFlex)) {
            return false;
        }
        ColorFlex colorFlex = (ColorFlex) other;
        return Intrinsics.areEqual(this.backgroundColor, colorFlex.backgroundColor) && Intrinsics.areEqual(this.borderColor, colorFlex.borderColor) && Intrinsics.areEqual(this.textColor, colorFlex.textColor);
    }

    @NotNull
    public final ColorUI getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final ColorUI getBorderColor() {
        return this.borderColor;
    }

    @NotNull
    public final ColorUI getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        return (((this.backgroundColor.hashCode() * 31) + this.borderColor.hashCode()) * 31) + this.textColor.hashCode();
    }

    @NotNull
    public String toString() {
        return "ColorFlex(backgroundColor=" + this.backgroundColor + ", borderColor=" + this.borderColor + ", textColor=" + this.textColor + ")";
    }

    public ColorFlex(@NotNull ColorUI colorUI, @NotNull ColorUI colorUI2, @NotNull ColorUI colorUI3) {
        Intrinsics.checkNotNullParameter(colorUI, "backgroundColor");
        Intrinsics.checkNotNullParameter(colorUI2, "borderColor");
        Intrinsics.checkNotNullParameter(colorUI3, "textColor");
        this.backgroundColor = colorUI;
        this.borderColor = colorUI2;
        this.textColor = colorUI3;
    }

    public /* synthetic */ ColorFlex(ColorUI colorUI, ColorUI colorUI2, ColorUI colorUI3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ColorUI(null, 1, null) : colorUI, (i & 2) != 0 ? new ColorUI(null, 1, null) : colorUI2, (i & 4) != 0 ? new ColorUI(null, 1, null) : colorUI3);
    }
}
