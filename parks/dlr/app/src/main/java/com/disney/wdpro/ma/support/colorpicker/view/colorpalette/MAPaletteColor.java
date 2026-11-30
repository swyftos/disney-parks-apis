package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", OppStringUtils.EMPTY_STRING, "colorName", OppStringUtils.EMPTY_STRING, "hexColorCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getColorName", "()Ljava/lang/String;", "getHexColorCode", "component1", "component2", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "ma-color-picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPaletteColor {

    @NotNull
    private final String colorName;

    @NotNull
    private final String hexColorCode;

    public MAPaletteColor(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "colorName");
        Intrinsics.checkNotNullParameter(str2, "hexColorCode");
        this.colorName = str;
        this.hexColorCode = str2;
    }

    public static /* synthetic */ MAPaletteColor copy$default(MAPaletteColor mAPaletteColor, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAPaletteColor.colorName;
        }
        if ((i & 2) != 0) {
            str2 = mAPaletteColor.hexColorCode;
        }
        return mAPaletteColor.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColorName() {
        return this.colorName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHexColorCode() {
        return this.hexColorCode;
    }

    @NotNull
    public final MAPaletteColor copy(@NotNull String colorName, @NotNull String hexColorCode) {
        Intrinsics.checkNotNullParameter(colorName, "colorName");
        Intrinsics.checkNotNullParameter(hexColorCode, "hexColorCode");
        return new MAPaletteColor(colorName, hexColorCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPaletteColor)) {
            return false;
        }
        MAPaletteColor mAPaletteColor = (MAPaletteColor) other;
        return Intrinsics.areEqual(this.colorName, mAPaletteColor.colorName) && Intrinsics.areEqual(this.hexColorCode, mAPaletteColor.hexColorCode);
    }

    @NotNull
    public final String getColorName() {
        return this.colorName;
    }

    @NotNull
    public final String getHexColorCode() {
        return this.hexColorCode;
    }

    public int hashCode() {
        return (this.colorName.hashCode() * 31) + this.hexColorCode.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPaletteColor(colorName=" + this.colorName + ", hexColorCode=" + this.hexColorCode + ")";
    }
}
