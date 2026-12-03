package K0;

/* JADX INFO: compiled from: VideoSize.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class L {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f1731e = new L(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f1732f = N0.G.y0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f1733g = N0.G.y0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f1734h = N0.G.y0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f1735i = N0.G.y0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1739d;

    public L(int i5, int i6) {
        this(i5, i6, 0, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            L l5 = (L) obj;
            if (this.f1736a == l5.f1736a && this.f1737b == l5.f1737b && this.f1738c == l5.f1738c && this.f1739d == l5.f1739d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((217 + this.f1736a) * 31) + this.f1737b) * 31) + this.f1738c) * 31) + Float.floatToRawIntBits(this.f1739d);
    }

    public L(int i5, int i6, int i7, float f5) {
        this.f1736a = i5;
        this.f1737b = i6;
        this.f1738c = i7;
        this.f1739d = f5;
    }
}
