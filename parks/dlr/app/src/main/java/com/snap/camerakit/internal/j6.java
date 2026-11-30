package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j6 extends sm1 {
    public static final int CONSTANT_FIELD_NUMBER = 6;
    private static final j6 DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 5;
    public static final int EXTERNAL_NAME_FIELD_NUMBER = 4;
    public static final int LOCATION_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONAL_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER;
    private boolean constant_;
    private int location_;
    private boolean optional_;
    private String name_ = Utils.Str.EMPTY_STRING;
    private String externalName_ = Utils.Str.EMPTY_STRING;
    private String defaultValue_ = Utils.Str.EMPTY_STRING;

    static {
        j6 j6Var = new j6();
        DEFAULT_INSTANCE = j6Var;
        sm1.j(j6.class, j6Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (wf5.a[lc1Var.ordinal()]) {
            case 1:
                return new j6();
            case 2:
                return new tp5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u0007\u0004Ȉ\u0005Ȉ\u0006\u0007", new Object[]{"name_", "location_", "optional_", "externalName_", "defaultValue_", "constant_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (j6.class) {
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

    public final boolean t() {
        return this.constant_;
    }

    public final String u() {
        return this.defaultValue_;
    }

    public final r96 v() {
        r96 r96Var;
        int i = this.location_;
        if (i == 0) {
            r96Var = r96.LOCATION_UNSET;
        } else if (i == 1) {
            r96Var = r96.QUERY;
        } else if (i != 2) {
            r96Var = i != 3 ? null : r96.PATH;
        } else {
            r96Var = r96.HEADER;
        }
        return r96Var == null ? r96.UNRECOGNIZED : r96Var;
    }

    public final String w() {
        return this.name_;
    }

    public final boolean x() {
        return this.optional_;
    }
}
