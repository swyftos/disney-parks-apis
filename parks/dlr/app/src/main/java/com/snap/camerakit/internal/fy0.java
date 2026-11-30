package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fy0 extends sm1 {
    public static final int CLIENT_SEQUENCE_ID_FIELD_NUMBER = 9;
    private static final fy0 DEFAULT_INSTANCE;
    public static final int IP_ADDRESS_FIELD_NUMBER = 4;
    public static final int IS_APP_PRERELEASE_FIELD_NUMBER = 15;
    public static final int IS_FROM_REACT_NATIVE_PLUGIN_FIELD_NUMBER = 19;
    public static final int KIT_APP_ID_FIELD_NUMBER = 16;
    public static final int KIT_CLIENT_TIMESTAMP_MILLIS_FIELD_NUMBER = 8;
    public static final int KIT_PLUGIN_TYPE_FIELD_NUMBER = 18;
    public static final int KIT_SESSION_ID_FIELD_NUMBER = 17;
    public static final int KIT_USER_AGENT_FIELD_NUMBER = 3;
    public static final int KIT_VARIANT_FIELD_NUMBER = 6;
    public static final int KIT_VARIANT_VERSION_FIELD_NUMBER = 7;
    public static final int LOCALE_FIELD_NUMBER = 2;
    public static final int MAX_CLIENT_SEQUENCE_ID_ON_INSTANCE_FIELD_NUMBER = 10;
    public static final int OAUTH_CLIENT_ID_FIELD_NUMBER = 1;
    public static final int OS_MINOR_VERSION_FIELD_NUMBER = 5;
    private static volatile cs0 PARSER = null;
    public static final int RUNNING_IN_SIMULATOR_FIELD_NUMBER = 14;
    public static final int RUNNING_IN_TESTS_FIELD_NUMBER = 13;
    public static final int RUNNING_WITH_DEBUGGER_ATTACHED_FIELD_NUMBER = 12;
    public static final int TARGET_ARCHITECTURE_FIELD_NUMBER = 11;
    private long clientSequenceId_;
    private boolean isAppPrerelease_;
    private boolean isFromReactNativePlugin_;
    private long kitClientTimestampMillis_;
    private int kitPluginType_;
    private int kitVariant_;
    private long maxClientSequenceIdOnInstance_;
    private boolean runningInSimulator_;
    private boolean runningInTests_;
    private boolean runningWithDebuggerAttached_;
    private String oauthClientId_ = Utils.Str.EMPTY_STRING;
    private String locale_ = Utils.Str.EMPTY_STRING;
    private String kitUserAgent_ = Utils.Str.EMPTY_STRING;
    private String ipAddress_ = Utils.Str.EMPTY_STRING;
    private String osMinorVersion_ = Utils.Str.EMPTY_STRING;
    private String kitVariantVersion_ = Utils.Str.EMPTY_STRING;
    private String targetArchitecture_ = Utils.Str.EMPTY_STRING;
    private String kitAppId_ = Utils.Str.EMPTY_STRING;
    private String kitSessionId_ = Utils.Str.EMPTY_STRING;

    static {
        fy0 fy0Var = new fy0();
        DEFAULT_INSTANCE = fy0Var;
        sm1.j(fy0.class, fy0Var);
    }

    public static void s(fy0 fy0Var, long j) {
        fy0Var.kitClientTimestampMillis_ = j;
    }

    public static void t(fy0 fy0Var, ds1 ds1Var) {
        fy0Var.getClass();
        fy0Var.kitVariant_ = ds1Var.a();
    }

    public static void u(fy0 fy0Var, String str) {
        fy0Var.getClass();
        fy0Var.kitVariantVersion_ = str;
    }

    public static void v(fy0 fy0Var, String str) {
        fy0Var.getClass();
        str.getClass();
        fy0Var.locale_ = str;
    }

    public static fy0 x() {
        return DEFAULT_INSTANCE;
    }

    public static co0 z() {
        return (co0) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (sd0.a[lc1Var.ordinal()]) {
            case 1:
                return new fy0();
            case 2:
                return new co0();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0013\u0000\u0000\u0001\u0013\u0013\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\f\u0007Ȉ\b\u0003\t\u0003\n\u0003\u000bȈ\f\u0007\r\u0007\u000e\u0007\u000f\u0007\u0010Ȉ\u0011Ȉ\u0012\f\u0013\u0007", new Object[]{"oauthClientId_", "locale_", "kitUserAgent_", "ipAddress_", "osMinorVersion_", "kitVariant_", "kitVariantVersion_", "kitClientTimestampMillis_", "clientSequenceId_", "maxClientSequenceIdOnInstance_", "targetArchitecture_", "runningWithDebuggerAttached_", "runningInTests_", "runningInSimulator_", "isAppPrerelease_", "kitAppId_", "kitSessionId_", "kitPluginType_", "isFromReactNativePlugin_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (fy0.class) {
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

    public final long y() {
        return this.kitClientTimestampMillis_;
    }
}
