package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class em3 extends sm1 {
    private static final em3 DEFAULT_INSTANCE;
    public static final int LABEL_FILTERS_FIELD_NUMBER = 6;
    public static final int OBJECT_TYPE_FIELD_NUMBER = 3;
    private static volatile cs0 PARSER = null;
    public static final int POINT_FIELD_NUMBER = 1;
    public static final int RECT_FIELD_NUMBER = 2;
    public static final int SCOPE_FIELD_NUMBER = 4;
    public static final int SORT_FIELD_NUMBER = 5;
    private int objectType_;
    private int scope_;
    private Object shape_;
    private fx5 sort_;
    private int shapeCase_ = 0;
    private b75 labelFilters_ = mz.d;

    static {
        em3 em3Var = new em3();
        DEFAULT_INSTANCE = em3Var;
        sm1.j(em3.class, em3Var);
    }

    public static em3 s(byte[] bArr) {
        return (em3) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static em3 u() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (on.a[lc1Var.ordinal()]) {
            case 1:
                return new em3();
            case 2:
                return new fb3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003\u0004\u0004\f\u0005\t\u0006\u001b", new Object[]{"shape_", "shapeCase_", xw1.class, wg2.class, "objectType_", "scope_", "sort_", "labelFilters_", h13.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (em3.class) {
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
