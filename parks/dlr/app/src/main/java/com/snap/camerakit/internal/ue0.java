package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ue0 extends sm1 {
    public static final int CAMERA_FACING_PREFERENCE_FIELD_NUMBER = 6;
    public static final int CONTENT_FIELD_NUMBER = 4;
    private static final ue0 DEFAULT_INSTANCE;
    public static final int FEATURE_METADATA_FIELD_NUMBER = 7;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int IS_THIRD_PARTY_FIELD_NUMBER = 5;
    public static final int LENS_CREATOR_FIELD_NUMBER = 8;
    public static final int NAME_FIELD_NUMBER = 2;
    private static volatile cs0 PARSER = null;
    public static final int SCANNABLE_FIELD_NUMBER = 9;
    public static final int VENDOR_DATA_FIELD_NUMBER = 3;
    private int cameraFacingPreference_;
    private la5 content_;
    private boolean isThirdParty_;
    private hu1 lensCreator_;
    private nt scannable_;
    private wo vendorData_ = wo.b;
    private String id_ = Utils.Str.EMPTY_STRING;
    private String name_ = Utils.Str.EMPTY_STRING;
    private b75 featureMetadata_ = mz.d;

    static {
        ue0 ue0Var = new ue0();
        DEFAULT_INSTANCE = ue0Var;
        sm1.j(ue0.class, ue0Var);
    }

    public static ue0 s(byte[] bArr) {
        return (ue0) sm1.f(DEFAULT_INSTANCE, bArr);
    }

    public static ue0 w() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.name_;
    }

    public final nt B() {
        nt ntVar = this.scannable_;
        return ntVar == null ? nt.t() : ntVar;
    }

    public final Map C() {
        return Collections.unmodifiableMap(this.vendorData_);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (zc2.a[lc1Var.ordinal()]) {
            case 1:
                return new ue0();
            case 2:
                return new gn2();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0001\u0001\u0000\u0001Ȉ\u0002Ȉ\u00032\u0004\t\u0005\u0007\u0006\f\u0007\u001b\b\t\t\t", new Object[]{"id_", "name_", "vendorData_", x40.a, "content_", "isThirdParty_", "cameraFacingPreference_", "featureMetadata_", xj5.class, "lensCreator_", "scannable_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (ue0.class) {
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

    public final f73 u() {
        f73 f73Var;
        int i = this.cameraFacingPreference_;
        if (i == 0) {
            f73Var = f73.CAMERA_FACING_UNSET;
        } else if (i != 1) {
            f73Var = i != 2 ? null : f73.CAMERA_FACING_BACK;
        } else {
            f73Var = f73.CAMERA_FACING_FRONT;
        }
        return f73Var == null ? f73.UNRECOGNIZED : f73Var;
    }

    public final la5 v() {
        la5 la5Var = this.content_;
        return la5Var == null ? la5.v() : la5Var;
    }

    public final b75 x() {
        return this.featureMetadata_;
    }

    public final String y() {
        return this.id_;
    }

    public final boolean z() {
        return this.isThirdParty_;
    }
}
