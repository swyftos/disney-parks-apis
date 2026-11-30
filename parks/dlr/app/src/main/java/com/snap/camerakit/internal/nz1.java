package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.bundle.BuildConfig;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nz1 extends sm1 {
    public static final int APP_ID_FIELD_NUMBER = 8;
    public static final int APP_VENDOR_UUID_FIELD_NUMBER = 11;
    public static final int CAMERA_KIT_ENVIRONMENT_FIELD_NUMBER = 13;
    public static final int CAMERA_KIT_FLAVOR_FIELD_NUMBER = 7;
    public static final int CAMERA_KIT_VARIANT_FIELD_NUMBER = 6;
    public static final int CAMERA_KIT_VERSION_FIELD_NUMBER = 3;
    private static final nz1 DEFAULT_INSTANCE;
    public static final int DEVICE_CLUSTER_FIELD_NUMBER = 2;
    public static final int DEVICE_CONNECTIVITY_FIELD_NUMBER = 9;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 5;
    public static final int KIT_EVENT_BASE_FIELD_NUMBER = 1;
    public static final int LENS_CORE_VERSION_FIELD_NUMBER = 4;
    private static volatile cs0 PARSER = null;
    public static final int PARTNER_UUID_FIELD_NUMBER = 14;
    public static final int RANKING_REQUEST_ID_FIELD_NUMBER = 12;
    public static final int SESSION_ID_FIELD_NUMBER = 10;
    private int cameraKitEnvironment_;
    private int cameraKitFlavor_;
    private int cameraKitVariant_;
    private long deviceCluster_;
    private int deviceConnectivity_;
    private fy0 kitEventBase_;
    private String cameraKitVersion_ = Utils.Str.EMPTY_STRING;
    private String lensCoreVersion_ = Utils.Str.EMPTY_STRING;
    private String deviceModel_ = Utils.Str.EMPTY_STRING;
    private String appId_ = Utils.Str.EMPTY_STRING;
    private String sessionId_ = Utils.Str.EMPTY_STRING;
    private String appVendorUuid_ = Utils.Str.EMPTY_STRING;
    private String rankingRequestId_ = Utils.Str.EMPTY_STRING;
    private String partnerUuid_ = Utils.Str.EMPTY_STRING;

    static {
        nz1 nz1Var = new nz1();
        DEFAULT_INSTANCE = nz1Var;
        sm1.j(nz1.class, nz1Var);
    }

    public static void A(nz1 nz1Var, String str) {
        nz1Var.getClass();
        str.getClass();
        nz1Var.sessionId_ = str;
    }

    public static void B(nz1 nz1Var, String str) {
        nz1Var.getClass();
        nz1Var.appVendorUuid_ = str;
    }

    public static void C(nz1 nz1Var, String str) {
        nz1Var.getClass();
        nz1Var.rankingRequestId_ = str;
    }

    public static void D(nz1 nz1Var, String str) {
        nz1Var.getClass();
        str.getClass();
        nz1Var.lensCoreVersion_ = str;
    }

    public static nz1 F() {
        return DEFAULT_INSTANCE;
    }

    public static pp1 H() {
        return (pp1) DEFAULT_INSTANCE.n();
    }

    public static void s(nz1 nz1Var) {
        nz1Var.getClass();
        nz1Var.cameraKitVersion_ = BuildConfig.VERSION_NAME;
    }

    public static void t(nz1 nz1Var, long j) {
        nz1Var.deviceCluster_ = j;
    }

    public static void u(nz1 nz1Var, fy0 fy0Var) {
        nz1Var.getClass();
        nz1Var.kitEventBase_ = fy0Var;
    }

    public static void v(nz1 nz1Var, j51 j51Var) {
        nz1Var.getClass();
        nz1Var.deviceConnectivity_ = j51Var.a();
    }

    public static void w(nz1 nz1Var, yf1 yf1Var) {
        nz1Var.getClass();
        nz1Var.cameraKitVariant_ = yf1Var.a();
    }

    public static void x(nz1 nz1Var, u55 u55Var) {
        nz1Var.getClass();
        nz1Var.cameraKitFlavor_ = u55Var.a();
    }

    public static void y(nz1 nz1Var, String str) {
        nz1Var.getClass();
        str.getClass();
        nz1Var.deviceModel_ = str;
    }

    public static void z(nz1 nz1Var, String str) {
        nz1Var.getClass();
        str.getClass();
        nz1Var.appId_ = str;
    }

    public final fy0 G() {
        fy0 fy0Var = this.kitEventBase_;
        return fy0Var == null ? fy0.x() : fy0Var;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (lf1.a[lc1Var.ordinal()]) {
            case 1:
                return new nz1();
            case 2:
                return new pp1();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001\t\u0002\u0003\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\f\u0007\f\bȈ\t\f\nȈ\u000bȈ\fȈ\r\f\u000eȈ", new Object[]{"kitEventBase_", "deviceCluster_", "cameraKitVersion_", "lensCoreVersion_", "deviceModel_", "cameraKitVariant_", "cameraKitFlavor_", "appId_", "deviceConnectivity_", "sessionId_", "appVendorUuid_", "rankingRequestId_", "cameraKitEnvironment_", "partnerUuid_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (nz1.class) {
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
