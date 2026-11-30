package gg0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public enum a {
    ORIENTATION_PORTRAIT(0, true, false),
    ORIENTATION_LANDSCAPE_RIGHT(1, false, true),
    ORIENTATION_PORTRAIT_UPSIDE(2, true, false),
    ORIENTATION_LANDSCAPE_LEFT(3, false, true),
    ORIENTATION_UNKNOWN(4, false, false);

    private final boolean IlIllIlIIl;
    private final boolean IllIIIllII;
    private final int llIIlIlIIl;

    a(int i, boolean z, boolean z2) {
        this.llIIlIlIIl = i;
        this.IlIllIlIIl = z;
        this.IllIIIllII = z2;
    }

    public static a fromActivityInfoCode(int i) {
        if (i == 0) {
            return ORIENTATION_LANDSCAPE_RIGHT;
        }
        if (i == 1) {
            return ORIENTATION_PORTRAIT;
        }
        if (i != 8) {
            return i != 9 ? ORIENTATION_PORTRAIT : ORIENTATION_PORTRAIT_UPSIDE;
        }
        return ORIENTATION_LANDSCAPE_LEFT;
    }

    public static a fromInt(int i) {
        if (i == 0) {
            return ORIENTATION_PORTRAIT;
        }
        if (i == 1) {
            return ORIENTATION_LANDSCAPE_RIGHT;
        }
        if (i != 2) {
            return i != 3 ? ORIENTATION_UNKNOWN : ORIENTATION_LANDSCAPE_LEFT;
        }
        return ORIENTATION_PORTRAIT_UPSIDE;
    }

    public int intValue() {
        return this.llIIlIlIIl;
    }

    public boolean isHorizontal() {
        return this.IllIIIllII;
    }

    public boolean isVertical() {
        return this.IlIllIlIIl;
    }

    public a rotate180() {
        return fromInt((this.llIIlIlIIl + 2) % 4);
    }

    public a rotate90Clockwise() {
        return fromInt((this.llIIlIlIIl + 3) % 4);
    }

    public a rotate90CounterClockwise() {
        return fromInt((this.llIIlIlIIl + 1) % 4);
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = this.llIIlIlIIl;
        if (i == 0) {
            return "Portrait";
        }
        if (i == 1) {
            return "Landscape right";
        }
        if (i != 2) {
            return i != 3 ? "Unknown" : "Landscape left";
        }
        return "Inverse portrait";
    }
}
