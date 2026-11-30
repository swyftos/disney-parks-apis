package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uo3 extends sm1 {
    public static final int APP_ID_FIELD_NUMBER = 9;
    public static final int APP_VENDOR_UUID_FIELD_NUMBER = 12;
    public static final int CAMERA_KIT_FLAVOR_FIELD_NUMBER = 8;
    public static final int CAMERA_KIT_VERSION_FIELD_NUMBER = 5;
    private static final uo3 DEFAULT_INSTANCE;
    public static final int DEVICE_CLUSTER_FIELD_NUMBER = 4;
    public static final int DEVICE_CONNECTIVITY_FIELD_NUMBER = 10;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 7;
    public static final int EXTENSION_NAME_FIELD_NUMBER = 2;
    public static final int EXTENSION_VERSION_FIELD_NUMBER = 3;
    public static final int KIT_EVENT_BASE_FIELD_NUMBER = 1;
    public static final int LENS_CORE_VERSION_FIELD_NUMBER = 6;
    private static volatile cs0 PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 11;
    private int cameraKitFlavor_;
    private long deviceCluster_;
    private int deviceConnectivity_;
    private fy0 kitEventBase_;
    private String extensionName_ = Utils.Str.EMPTY_STRING;
    private String extensionVersion_ = Utils.Str.EMPTY_STRING;
    private String cameraKitVersion_ = Utils.Str.EMPTY_STRING;
    private String lensCoreVersion_ = Utils.Str.EMPTY_STRING;
    private String deviceModel_ = Utils.Str.EMPTY_STRING;
    private String appId_ = Utils.Str.EMPTY_STRING;
    private String sessionId_ = Utils.Str.EMPTY_STRING;
    private String appVendorUuid_ = Utils.Str.EMPTY_STRING;

    static {
        uo3 uo3Var = new uo3();
        DEFAULT_INSTANCE = uo3Var;
        sm1.j(uo3.class, uo3Var);
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (x33.a[lc1Var.ordinal()]) {
            case 1:
                return new uo3();
            case 2:
                return new yd3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004\u0003\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\f\tȈ\n\f\u000bȈ\fȈ", new Object[]{"kitEventBase_", "extensionName_", "extensionVersion_", "deviceCluster_", "cameraKitVersion_", "lensCoreVersion_", "deviceModel_", "cameraKitFlavor_", "appId_", "deviceConnectivity_", "sessionId_", "appVendorUuid_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (uo3.class) {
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
