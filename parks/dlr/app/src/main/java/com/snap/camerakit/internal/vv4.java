package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vv4 extends sm1 {
    private static final vv4 DEFAULT_INSTANCE;
    public static final int DENSITY_DPI_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int RESOLUTION_FIELD_NUMBER = 3;
    public static final int ROTATION_DEGREES_FIELD_NUMBER = 5;
    public static final int SIZE_INCHES_FIELD_NUMBER = 2;
    public static final int TAG_FIELD_NUMBER = 1;
    private int densityDpi_;
    private uz1 resolution_;
    private int rotationDegrees_;
    private float sizeInches_;
    private String tag_ = Utils.Str.EMPTY_STRING;

    static {
        vv4 vv4Var = new vv4();
        DEFAULT_INSTANCE = vv4Var;
        sm1.j(vv4.class, vv4Var);
    }

    public static am4 E() {
        return (am4) DEFAULT_INSTANCE.n();
    }

    public static void s(vv4 vv4Var, float f) {
        vv4Var.sizeInches_ = f;
    }

    public static void t(vv4 vv4Var, int i) {
        vv4Var.densityDpi_ = i;
    }

    public static void u(vv4 vv4Var, uz1 uz1Var) {
        vv4Var.getClass();
        vv4Var.resolution_ = uz1Var;
    }

    public static void v(vv4 vv4Var, String str) {
        vv4Var.getClass();
        vv4Var.tag_ = str;
    }

    public static void w(vv4 vv4Var, int i) {
        vv4Var.rotationDegrees_ = i;
    }

    public static vv4 y() {
        return DEFAULT_INSTANCE;
    }

    public final uz1 A() {
        uz1 uz1Var = this.resolution_;
        return uz1Var == null ? uz1.v() : uz1Var;
    }

    public final int B() {
        return this.rotationDegrees_;
    }

    public final float C() {
        return this.sizeInches_;
    }

    public final String D() {
        return this.tag_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new vv4();
            case 2:
                return new am4();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\u0001\u0003\t\u0004\u000b\u0005\u000b", new Object[]{"tag_", "sizeInches_", "resolution_", "densityDpi_", "rotationDegrees_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (vv4.class) {
                    try {
                        l21Var = PARSER;
                        if (l21Var == null) {
                            l21Var = new l21(DEFAULT_INSTANCE);
                            PARSER = l21Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return l21Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final int z() {
        return this.densityDpi_;
    }
}
