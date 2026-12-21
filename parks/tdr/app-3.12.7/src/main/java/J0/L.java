package J0;

/* JADX INFO: compiled from: VideoSize.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class L {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f3286e = new L(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3287f = M0.G.y0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f3288g = M0.G.y0(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3289h = M0.G.y0(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3290i = M0.G.y0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3294d;

    public L(int i10, int i11) {
        this(i10, i11, 0, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            L l10 = (L) obj;
            if (this.f3291a == l10.f3291a && this.f3292b == l10.f3292b && this.f3293c == l10.f3293c && this.f3294d == l10.f3294d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((217 + this.f3291a) * 31) + this.f3292b) * 31) + this.f3293c) * 31) + Float.floatToRawIntBits(this.f3294d);
    }

    public L(int i10, int i11, int i12, float f10) {
        this.f3291a = i10;
        this.f3292b = i11;
        this.f3293c = i12;
        this.f3294d = f10;
    }
}
