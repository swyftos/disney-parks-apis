package ke;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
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

    public m4.a toNativeBlendMode() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return m4.a.MODULATE;
        }
        if (iOrdinal == 2) {
            return m4.a.SCREEN;
        }
        if (iOrdinal == 3) {
            return m4.a.OVERLAY;
        }
        if (iOrdinal == 4) {
            return m4.a.DARKEN;
        }
        if (iOrdinal == 5) {
            return m4.a.LIGHTEN;
        }
        if (iOrdinal != 16) {
            return null;
        }
        return m4.a.PLUS;
    }
}
