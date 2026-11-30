package com.disney.wdpro.support.flex;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/flex/BackgroundColors;", "", "groutColor", "Lcom/disney/wdpro/support/flex/ColorUI;", "shadowColor", "statusBarColor", "statusBarTextStyle", "", "<init>", "(Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;Lcom/disney/wdpro/support/flex/ColorUI;Ljava/lang/String;)V", "getGroutColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "getShadowColor", "getStatusBarColor", "getStatusBarTextStyle", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BackgroundColors {
    public static final int $stable = 8;

    @NotNull
    private final ColorUI groutColor;

    @NotNull
    private final ColorUI shadowColor;

    @NotNull
    private final ColorUI statusBarColor;

    @NotNull
    private final String statusBarTextStyle;

    public BackgroundColors() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ BackgroundColors copy$default(BackgroundColors backgroundColors, ColorUI colorUI, ColorUI colorUI2, ColorUI colorUI3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            colorUI = backgroundColors.groutColor;
        }
        if ((i & 2) != 0) {
            colorUI2 = backgroundColors.shadowColor;
        }
        if ((i & 4) != 0) {
            colorUI3 = backgroundColors.statusBarColor;
        }
        if ((i & 8) != 0) {
            str = backgroundColors.statusBarTextStyle;
        }
        return backgroundColors.copy(colorUI, colorUI2, colorUI3, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ColorUI getGroutColor() {
        return this.groutColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorUI getShadowColor() {
        return this.shadowColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorUI getStatusBarColor() {
        return this.statusBarColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatusBarTextStyle() {
        return this.statusBarTextStyle;
    }

    @NotNull
    public final BackgroundColors copy(@NotNull ColorUI groutColor, @NotNull ColorUI shadowColor, @NotNull ColorUI statusBarColor, @NotNull String statusBarTextStyle) {
        Intrinsics.checkNotNullParameter(groutColor, "groutColor");
        Intrinsics.checkNotNullParameter(shadowColor, "shadowColor");
        Intrinsics.checkNotNullParameter(statusBarColor, "statusBarColor");
        Intrinsics.checkNotNullParameter(statusBarTextStyle, "statusBarTextStyle");
        return new BackgroundColors(groutColor, shadowColor, statusBarColor, statusBarTextStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundColors)) {
            return false;
        }
        BackgroundColors backgroundColors = (BackgroundColors) other;
        return Intrinsics.areEqual(this.groutColor, backgroundColors.groutColor) && Intrinsics.areEqual(this.shadowColor, backgroundColors.shadowColor) && Intrinsics.areEqual(this.statusBarColor, backgroundColors.statusBarColor) && Intrinsics.areEqual(this.statusBarTextStyle, backgroundColors.statusBarTextStyle);
    }

    @NotNull
    public final ColorUI getGroutColor() {
        return this.groutColor;
    }

    @NotNull
    public final ColorUI getShadowColor() {
        return this.shadowColor;
    }

    @NotNull
    public final ColorUI getStatusBarColor() {
        return this.statusBarColor;
    }

    @NotNull
    public final String getStatusBarTextStyle() {
        return this.statusBarTextStyle;
    }

    public int hashCode() {
        return (((((this.groutColor.hashCode() * 31) + this.shadowColor.hashCode()) * 31) + this.statusBarColor.hashCode()) * 31) + this.statusBarTextStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "BackgroundColors(groutColor=" + this.groutColor + ", shadowColor=" + this.shadowColor + ", statusBarColor=" + this.statusBarColor + ", statusBarTextStyle=" + this.statusBarTextStyle + ")";
    }

    public BackgroundColors(@NotNull ColorUI colorUI, @NotNull ColorUI colorUI2, @NotNull ColorUI colorUI3, @NotNull String str) {
        Intrinsics.checkNotNullParameter(colorUI, "groutColor");
        Intrinsics.checkNotNullParameter(colorUI2, "shadowColor");
        Intrinsics.checkNotNullParameter(colorUI3, "statusBarColor");
        Intrinsics.checkNotNullParameter(str, "statusBarTextStyle");
        this.groutColor = colorUI;
        this.shadowColor = colorUI2;
        this.statusBarColor = colorUI3;
        this.statusBarTextStyle = str;
    }

    public /* synthetic */ BackgroundColors(ColorUI colorUI, ColorUI colorUI2, ColorUI colorUI3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ColorUI(null, 1, null) : colorUI, (i & 2) != 0 ? new ColorUI(null, 1, null) : colorUI2, (i & 4) != 0 ? new ColorUI(null, 1, null) : colorUI3, (i & 8) != 0 ? "" : str);
    }
}
