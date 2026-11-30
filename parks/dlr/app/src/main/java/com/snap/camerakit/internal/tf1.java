package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tf1 extends sm1 {
    public static final int BATTERY_INFO_FIELD_NUMBER = 9;
    public static final int CAMERA_KIT_INFO_FIELD_NUMBER = 2;
    public static final int CPU_INFO_FIELD_NUMBER = 4;
    private static final tf1 DEFAULT_INSTANCE;
    public static final int DEVICE_INFO_FIELD_NUMBER = 8;
    public static final int DISPLAY_INFO_FIELD_NUMBER = 5;
    public static final int LOG_FIELD_NUMBER = 20;
    public static final int MEMORY_INFO_FIELD_NUMBER = 6;
    public static final int NETWORK_INFO_FIELD_NUMBER = 10;
    public static final int OPEN_GL_INFO_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int RECORDED_AT_FIELD_NUMBER = 1;
    public static final int STORAGE_INFO_FIELD_NUMBER = 7;
    private nk4 recordedAt_;
    private int valueCase_ = 0;
    private Object value_;

    static {
        tf1 tf1Var = new tf1();
        DEFAULT_INSTANCE = tf1Var;
        sm1.j(tf1.class, tf1Var);
    }

    public static void A(tf1 tf1Var, cw0 cw0Var) {
        tf1Var.getClass();
        tf1Var.value_ = cw0Var;
        tf1Var.valueCase_ = 3;
    }

    public static void B(tf1 tf1Var, q92 q92Var) {
        tf1Var.getClass();
        tf1Var.value_ = q92Var;
        tf1Var.valueCase_ = 9;
    }

    public static void C(tf1 tf1Var, xj2 xj2Var) {
        tf1Var.getClass();
        tf1Var.value_ = xj2Var;
        tf1Var.valueCase_ = 7;
    }

    public static void D(tf1 tf1Var, y33 y33Var) {
        tf1Var.getClass();
        tf1Var.value_ = y33Var;
        tf1Var.valueCase_ = 2;
    }

    public static void E(tf1 tf1Var, wo3 wo3Var) {
        tf1Var.getClass();
        tf1Var.value_ = wo3Var;
        tf1Var.valueCase_ = 4;
    }

    public static void F(tf1 tf1Var, t94 t94Var) {
        tf1Var.getClass();
        tf1Var.value_ = t94Var;
        tf1Var.valueCase_ = 8;
    }

    public static void G(tf1 tf1Var, nk4 nk4Var) {
        tf1Var.getClass();
        tf1Var.recordedAt_ = nk4Var;
    }

    public static void H(tf1 tf1Var, vv4 vv4Var) {
        tf1Var.getClass();
        tf1Var.value_ = vv4Var;
        tf1Var.valueCase_ = 5;
    }

    public static void I(tf1 tf1Var, wz5 wz5Var) {
        tf1Var.getClass();
        tf1Var.value_ = wz5Var;
        tf1Var.valueCase_ = 20;
    }

    public static r51 w() {
        return (r51) DEFAULT_INSTANCE.n();
    }

    public static tf1 x(byte[] bArr) {
        return (tf1) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static void y(tf1 tf1Var, g6 g6Var) {
        tf1Var.getClass();
        tf1Var.value_ = g6Var;
        tf1Var.valueCase_ = 6;
    }

    public static void z(tf1 tf1Var, lb0 lb0Var) {
        tf1Var.getClass();
        tf1Var.value_ = lb0Var;
        tf1Var.valueCase_ = 10;
    }

    public final q92 K() {
        return this.valueCase_ == 9 ? (q92) this.value_ : q92.w();
    }

    public final y33 L() {
        return this.valueCase_ == 2 ? (y33) this.value_ : y33.z();
    }

    public final wo3 M() {
        return this.valueCase_ == 4 ? (wo3) this.value_ : wo3.w();
    }

    public final t94 N() {
        return this.valueCase_ == 8 ? (t94) this.value_ : t94.z();
    }

    public final vv4 O() {
        return this.valueCase_ == 5 ? (vv4) this.value_ : vv4.y();
    }

    public final wz5 P() {
        return this.valueCase_ == 20 ? (wz5) this.value_ : wz5.w();
    }

    public final g6 Q() {
        return this.valueCase_ == 6 ? (g6) this.value_ : g6.x();
    }

    public final lb0 R() {
        return this.valueCase_ == 10 ? (lb0) this.value_ : lb0.v();
    }

    public final cw0 S() {
        return this.valueCase_ == 3 ? (cw0) this.value_ : cw0.z();
    }

    public final nk4 T() {
        nk4 nk4Var = this.recordedAt_;
        return nk4Var == null ? nk4.v() : nk4Var;
    }

    public final xj2 U() {
        return this.valueCase_ == 7 ? (xj2) this.value_ : xj2.x();
    }

    public final boolean V() {
        return this.valueCase_ == 9;
    }

    public final boolean W() {
        return this.valueCase_ == 2;
    }

    public final boolean X() {
        return this.valueCase_ == 4;
    }

    public final boolean Y() {
        return this.valueCase_ == 8;
    }

    public final boolean Z() {
        return this.valueCase_ == 5;
    }

    public final boolean a0() {
        return this.valueCase_ == 20;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new tf1();
            case 2:
                return new r51();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\u0014\u000b\u0000\u0000\u0000\u0001\t\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u0014<\u0000", new Object[]{"value_", "valueCase_", "recordedAt_", y33.class, cw0.class, wo3.class, vv4.class, g6.class, xj2.class, t94.class, q92.class, lb0.class, wz5.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (tf1.class) {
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

    public final boolean s() {
        return this.valueCase_ == 6;
    }

    public final boolean t() {
        return this.valueCase_ == 10;
    }

    public final boolean u() {
        return this.valueCase_ == 3;
    }

    public final boolean v() {
        return this.valueCase_ == 7;
    }
}
