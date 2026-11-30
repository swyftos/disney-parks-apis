package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xs0 extends sm1 {
    public static final int BOLT_KEY_FIELD_NUMBER = 10;
    public static final int BOLT_URL_FIELD_NUMBER = 9;
    public static final int BOUNDING_RECT_FIELD_NUMBER = 3;
    public static final int CONTENT_COLLECTION_FIELD_NUMBER = 12;
    public static final int CREATION_TIME_FIELD_NUMBER = 16;
    public static final int DATA_POLICY_FIELD_NUMBER = 11;
    private static final xs0 DEFAULT_INSTANCE;
    public static final int DISPLAY_NAME_FIELD_NUMBER = 15;
    public static final int KEY_FIELD_NUMBER = 1;
    public static final int LABELS_FIELD_NUMBER = 14;
    public static final int OBJECT_TYPE_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int READ_PERMISSION_FIELD_NUMBER = 7;
    public static final int SCOPE_FIELD_NUMBER = 6;
    public static final int VALUE_FIELD_NUMBER = 13;
    public static final int WRITE_PERMISSION_FIELD_NUMBER = 8;
    public static final int X_FIELD_NUMBER = 4;
    public static final int Y_FIELD_NUMBER = 5;
    private cy3 boltKey_;
    private String boltUrl_;
    private wg2 boundingRect_;
    private wo contentCollection_;
    private nk4 creationTime_;
    private String dataPolicy_;
    private String displayName_;
    private String key_;
    private wo labels_;
    private int objectType_;
    private int readPermission_;
    private int scope_;
    private cy3 value_;
    private int writePermission_;
    private double x_;
    private double y_;

    static {
        xs0 xs0Var = new xs0();
        DEFAULT_INSTANCE = xs0Var;
        sm1.j(xs0.class, xs0Var);
    }

    public xs0() {
        wo woVar = wo.b;
        this.contentCollection_ = woVar;
        this.labels_ = woVar;
        this.key_ = Utils.Str.EMPTY_STRING;
        this.boltUrl_ = Utils.Str.EMPTY_STRING;
        a33 a33Var = cy3.b;
        this.boltKey_ = a33Var;
        this.dataPolicy_ = Utils.Str.EMPTY_STRING;
        this.value_ = a33Var;
        this.displayName_ = Utils.Str.EMPTY_STRING;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (on.a[lc1Var.ordinal()]) {
            case 1:
                return new xs0();
            case 2:
                return new dy();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0010\u0000\u0000\u0001\u0010\u0010\u0002\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\t\u0004\u0000\u0005\u0000\u0006\f\u0007\f\b\f\tȈ\n\n\u000bȈ\f2\r\n\u000e2\u000fȈ\u0010\t", new Object[]{"key_", "objectType_", "boundingRect_", "x_", "y_", "scope_", "readPermission_", "writePermission_", "boltUrl_", "boltKey_", "dataPolicy_", "contentCollection_", n80.a, "value_", "labels_", mi0.a, "displayName_", "creationTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (xs0.class) {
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
