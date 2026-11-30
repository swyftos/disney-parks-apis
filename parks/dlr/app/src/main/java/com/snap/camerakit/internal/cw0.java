package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cw0 extends sm1 {
    private static final cw0 DEFAULT_INSTANCE;
    public static final int EXTENSIONS_FIELD_NUMBER = 6;
    private static volatile cs0 PARSER = null;
    public static final int RENDERER_FIELD_NUMBER = 2;
    public static final int SHADER_VERSION_FIELD_NUMBER = 4;
    public static final int SHADING_LANGUAGE_VERSION_FIELD_NUMBER = 5;
    public static final int VENDOR_FIELD_NUMBER = 3;
    public static final int VERSION_FIELD_NUMBER = 1;
    private String version_ = Utils.Str.EMPTY_STRING;
    private String renderer_ = Utils.Str.EMPTY_STRING;
    private String vendor_ = Utils.Str.EMPTY_STRING;
    private String shaderVersion_ = Utils.Str.EMPTY_STRING;
    private String shadingLanguageVersion_ = Utils.Str.EMPTY_STRING;
    private String extensions_ = Utils.Str.EMPTY_STRING;

    static {
        cw0 cw0Var = new cw0();
        DEFAULT_INSTANCE = cw0Var;
        sm1.j(cw0.class, cw0Var);
    }

    public static jl0 G() {
        return (jl0) DEFAULT_INSTANCE.n();
    }

    public static void s(cw0 cw0Var, String str) {
        cw0Var.getClass();
        str.getClass();
        cw0Var.version_ = str;
    }

    public static void t(cw0 cw0Var, String str) {
        cw0Var.getClass();
        str.getClass();
        cw0Var.renderer_ = str;
    }

    public static void u(cw0 cw0Var, String str) {
        cw0Var.getClass();
        str.getClass();
        cw0Var.vendor_ = str;
    }

    public static void v(cw0 cw0Var, String str) {
        cw0Var.getClass();
        str.getClass();
        cw0Var.shaderVersion_ = str;
    }

    public static void w(cw0 cw0Var, String str) {
        cw0Var.getClass();
        str.getClass();
        cw0Var.shadingLanguageVersion_ = str;
    }

    public static void x(cw0 cw0Var, String str) {
        cw0Var.getClass();
        str.getClass();
        cw0Var.extensions_ = str;
    }

    public static cw0 z() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.extensions_;
    }

    public final String B() {
        return this.renderer_;
    }

    public final String C() {
        return this.shaderVersion_;
    }

    public final String D() {
        return this.shadingLanguageVersion_;
    }

    public final String E() {
        return this.vendor_;
    }

    public final String F() {
        return this.version_;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (qp1.a[lc1Var.ordinal()]) {
            case 1:
                return new cw0();
            case 2:
                return new jl0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ", new Object[]{"version_", "renderer_", "vendor_", "shaderVersion_", "shadingLanguageVersion_", "extensions_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (cw0.class) {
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
}
