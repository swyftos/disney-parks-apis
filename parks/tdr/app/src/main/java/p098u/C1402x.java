package p098u;

import p123z0.e;

/* JADX INFO: renamed from: u.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DynamicRange.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1402x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1402x f20153c = new C1402x(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1402x f20154d = new C1402x(1, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1402x f20155e = new C1402x(2, 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1402x f20156f = new C1402x(3, 10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1402x f20157g = new C1402x(4, 10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1402x f20158h = new C1402x(5, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1402x f20159i = new C1402x(6, 10);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1402x f20160j = new C1402x(6, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20162b;

    public C1402x(int i5, int i6) {
        this.f20161a = i5;
        this.f20162b = i6;
    }

    private static String c(int i5) {
        switch (i5) {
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
        return this.f20162b;
    }

    public int b() {
        return this.f20161a;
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
        if (obj instanceof C1402x) {
            C1402x c1402x = (C1402x) obj;
            if (this.f20161a == c1402x.b() && this.f20162b == c1402x.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20162b ^ ((this.f20161a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.f20161a) + ", bitDepth=" + this.f20162b + "}";
    }
}
