package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ok extends sm1 {
    public static final int ASSET_CHECKSUM_FIELD_NUMBER = 5;
    public static final int ASSET_URL_FIELD_NUMBER = 4;
    private static final ok DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int REQUEST_TIMING_FIELD_NUMBER = 3;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int requestTiming_;
    private int type_;
    private String id_ = Utils.Str.EMPTY_STRING;
    private String assetUrl_ = Utils.Str.EMPTY_STRING;
    private String assetChecksum_ = Utils.Str.EMPTY_STRING;

    static {
        ok okVar = new ok();
        DEFAULT_INSTANCE = okVar;
        sm1.j(ok.class, okVar);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ba5.a[lc1Var.ordinal()]) {
            case 1:
                return new ok();
            case 2:
                return new ck5();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\f\u0004Ȉ\u0005Ȉ", new Object[]{"type_", "id_", "requestTiming_", "assetUrl_", "assetChecksum_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (ok.class) {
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

    public final String t() {
        return this.assetChecksum_;
    }

    public final String u() {
        return this.assetUrl_;
    }

    public final String v() {
        return this.id_;
    }

    public final y36 w() {
        y36 y36Var;
        int i = this.requestTiming_;
        if (i == 0) {
            y36Var = y36.PRELOAD_UNSET;
        } else if (i != 1) {
            y36Var = i != 2 ? null : y36.REQUIRED;
        } else {
            y36Var = y36.ON_DEMAND;
        }
        return y36Var == null ? y36.UNRECOGNIZED : y36Var;
    }

    public final ka x() {
        ka kaVar;
        int i = this.type_;
        if (i != 0) {
            kaVar = i != 1 ? null : ka.ASSET;
        } else {
            kaVar = ka.DEVICE_DEPENDENT_ASSET_UNSET;
        }
        return kaVar == null ? ka.UNRECOGNIZED : kaVar;
    }
}
