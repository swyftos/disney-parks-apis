package p261u;

import p314y0.e;

/* JADX INFO: renamed from: u.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRange.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C5151x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C5151x f54834c = new C5151x(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C5151x f54835d = new C5151x(1, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C5151x f54836e = new C5151x(2, 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C5151x f54837f = new C5151x(3, 10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C5151x f54838g = new C5151x(4, 10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C5151x f54839h = new C5151x(5, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C5151x f54840i = new C5151x(6, 10);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C5151x f54841j = new C5151x(6, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54843b;

    public C5151x(int i10, int i11) {
        this.f54842a = i10;
        this.f54843b = i11;
    }

    private static String c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.f54843b;
    }

    public int b() {
        return this.f54842a;
    }

    public boolean d() {
        return e() && b() != 1 && a() == 10;
    }

    public boolean e() {
        return (b() == 0 || b() == 2 || a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5151x) {
            C5151x c5151x = (C5151x) obj;
            if (this.f54842a == c5151x.b() && this.f54843b == c5151x.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f54843b ^ ((this.f54842a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.f54842a) + ", bitDepth=" + this.f54843b + "}";
    }
}
