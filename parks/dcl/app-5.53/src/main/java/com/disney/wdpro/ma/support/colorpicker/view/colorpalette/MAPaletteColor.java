package com.disney.wdpro.ma.support.colorpicker.view.colorpalette;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPaletteColor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/colorpicker/view/colorpalette/MAPaletteColor;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "colorName", "Ljava/lang/String;", "getColorName", "hexColorCode", "getHexColorCode", "ma-color-picker_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MAPaletteColor {
    private final String colorName;
    private final String hexColorCode;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPaletteColor)) {
            return false;
        }
        MAPaletteColor mAPaletteColor = (MAPaletteColor) other;
        return Intrinsics.areEqual(this.colorName, mAPaletteColor.colorName) && Intrinsics.areEqual(this.hexColorCode, mAPaletteColor.hexColorCode);
    }

    public int hashCode() {
        return (this.colorName.hashCode() * 31) + this.hexColorCode.hashCode();
    }

    public String toString() {
        return "MAPaletteColor(colorName=" + this.colorName + ", hexColorCode=" + this.hexColorCode + ")";
    }

    public final String getColorName() {
        return this.colorName;
    }

    public final String getHexColorCode() {
        return this.hexColorCode;
    }
}
