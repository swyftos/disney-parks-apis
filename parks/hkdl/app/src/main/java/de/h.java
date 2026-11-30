package de;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum h {
    NORMAL,
    MULTIPLY,
    SCREEN,
    OVERLAY,
    DARKEN,
    LIGHTEN,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT,
    DIFFERENCE,
    EXCLUSION,
    HUE,
    SATURATION,
    COLOR,
    LUMINOSITY,
    ADD,
    HARD_MIX;

    public i4.a toNativeBlendMode() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return i4.a.MODULATE;
        }
        if (iOrdinal == 2) {
            return i4.a.SCREEN;
        }
        if (iOrdinal == 3) {
            return i4.a.OVERLAY;
        }
        if (iOrdinal == 4) {
            return i4.a.DARKEN;
        }
        if (iOrdinal == 5) {
            return i4.a.LIGHTEN;
        }
        if (iOrdinal != 16) {
            return null;
        }
        return i4.a.PLUS;
    }
}
