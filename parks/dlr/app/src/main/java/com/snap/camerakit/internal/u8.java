package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u8 extends sm1 {
    public static final int ACTIVATION_SOURCE_FIELD_NUMBER = 10;
    public static final int API_DESCRIPTORS_FIELD_NUMBER = 8;
    private static final u8 DEFAULT_INSTANCE;
    public static final int ENTRY_POINT_FIELD_NUMBER = 4;
    public static final int LAUNCH_PARAMS_FIELD_NUMBER = 7;
    public static final int LURES_FIELD_NUMBER = 2;
    public static final int OVERRIDEN_LAUNCH_TIME_FIELD_NUMBER = 11;
    private static volatile cs0 PARSER = null;
    public static final int PERSISTENT_STORE_FIELD_NUMBER = 6;
    public static final int RENDER_CONFIG_FIELD_NUMBER = 9;
    public static final int SNAPPABLE_FIELD_NUMBER = 1;
    public static final int USER_DATA_FIELD_NUMBER = 5;
    public static final int USER_ID_FIELD_NUMBER = 3;
    private static final dn4 apiDescriptors_converter_ = new k85();
    private int activationSource_;
    private int apiDescriptorsMemoizedSerializedSize;
    private int entryPoint_;
    private mo4 launchParams_;
    private i74 lures_;
    private nk4 overridenLaunchTime_;
    private nm1 persistentStore_;
    private int renderConfig_;
    private yf2 snappable_;
    private dc0 userData_;
    private String userId_ = Utils.Str.EMPTY_STRING;
    private va4 apiDescriptors_ = q61.d;

    static {
        u8 u8Var = new u8();
        DEFAULT_INSTANCE = u8Var;
        sm1.j(u8.class, u8Var);
    }

    public static void s(u8 u8Var, d dVar) {
        u8Var.getClass();
        u8Var.entryPoint_ = dVar.a();
    }

    public static void t(u8 u8Var, dc0 dc0Var) {
        u8Var.getClass();
        u8Var.userData_ = dc0Var;
    }

    public static void u(u8 u8Var, nm1 nm1Var) {
        u8Var.getClass();
        u8Var.persistentStore_ = nm1Var;
    }

    public static void v(u8 u8Var, mo4 mo4Var) {
        u8Var.getClass();
        u8Var.launchParams_ = mo4Var;
    }

    public static h26 x() {
        return (h26) DEFAULT_INSTANCE.n();
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (ly4.a[lc1Var.ordinal()]) {
            case 1:
                return new u8();
            case 2:
                return new h26();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0001\u0000\u0001\t\u0002\t\u0003Ȉ\u0004\f\u0005\t\u0006\t\u0007\t\b,\t\f\n\f\u000b\t", new Object[]{"snappable_", "lures_", "userId_", "entryPoint_", "userData_", "persistentStore_", "launchParams_", "apiDescriptors_", "renderConfig_", "activationSource_", "overridenLaunchTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (u8.class) {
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
