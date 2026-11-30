package com.disney.wdpro.support.flex;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/flex/Icon;", "", "accessibility", "", "hexCharacter", "iconColor", "Lcom/disney/wdpro/support/flex/ColorUI;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/flex/ColorUI;)V", "getAccessibility", "()Ljava/lang/String;", "getHexCharacter", "getIconColor", "()Lcom/disney/wdpro/support/flex/ColorUI;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Icon {
    public static final int $stable = 8;

    @NotNull
    private final String accessibility;

    @NotNull
    private final String hexCharacter;

    @NotNull
    private final ColorUI iconColor;

    public Icon() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Icon copy$default(Icon icon, String str, String str2, ColorUI colorUI, int i, Object obj) {
        if ((i & 1) != 0) {
            str = icon.accessibility;
        }
        if ((i & 2) != 0) {
            str2 = icon.hexCharacter;
        }
        if ((i & 4) != 0) {
            colorUI = icon.iconColor;
        }
        return icon.copy(str, str2, colorUI);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorUI getIconColor() {
        return this.iconColor;
    }

    @NotNull
    public final Icon copy(@NotNull String accessibility, @NotNull String hexCharacter, @NotNull ColorUI iconColor) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(hexCharacter, "hexCharacter");
        Intrinsics.checkNotNullParameter(iconColor, "iconColor");
        return new Icon(accessibility, hexCharacter, iconColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) other;
        return Intrinsics.areEqual(this.accessibility, icon.accessibility) && Intrinsics.areEqual(this.hexCharacter, icon.hexCharacter) && Intrinsics.areEqual(this.iconColor, icon.iconColor);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getHexCharacter() {
        return this.hexCharacter;
    }

    @NotNull
    public final ColorUI getIconColor() {
        return this.iconColor;
    }

    public int hashCode() {
        return (((this.accessibility.hashCode() * 31) + this.hexCharacter.hashCode()) * 31) + this.iconColor.hashCode();
    }

    @NotNull
    public String toString() {
        return "Icon(accessibility=" + this.accessibility + ", hexCharacter=" + this.hexCharacter + ", iconColor=" + this.iconColor + ")";
    }

    public Icon(@NotNull String str, @NotNull String str2, @NotNull ColorUI colorUI) {
        Intrinsics.checkNotNullParameter(str, "accessibility");
        Intrinsics.checkNotNullParameter(str2, "hexCharacter");
        Intrinsics.checkNotNullParameter(colorUI, "iconColor");
        this.accessibility = str;
        this.hexCharacter = str2;
        this.iconColor = colorUI;
    }

    public /* synthetic */ Icon(String str, String str2, ColorUI colorUI, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new ColorUI(null, 1, null) : colorUI);
    }
}
