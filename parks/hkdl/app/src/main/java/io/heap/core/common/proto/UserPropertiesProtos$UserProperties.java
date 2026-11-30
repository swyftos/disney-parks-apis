package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class UserPropertiesProtos$UserProperties extends GeneratedMessageLite<UserPropertiesProtos$UserProperties, a> implements r0 {
    private static final UserPropertiesProtos$UserProperties DEFAULT_INSTANCE;
    public static final int ENV_ID_FIELD_NUMBER = 1;
    public static final int INITIAL_APPLICATION_FIELD_NUMBER = 5;
    public static final int INITIAL_DEVICE_FIELD_NUMBER = 4;
    public static final int INITIAL_SESSION_INFO_FIELD_NUMBER = 7;
    public static final int IP_OVERRIDE_FIELD_NUMBER = 10;
    public static final int LIBRARY_FIELD_NUMBER = 6;
    private static volatile y0<UserPropertiesProtos$UserProperties> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 3;
    public static final int SESSION_REPLAY_FIELD_NUMBER = 8;
    public static final int TIME_OVERRIDE_FIELD_NUMBER = 9;
    public static final int USER_ID_FIELD_NUMBER = 2;
    private int bitField0_;
    private CommonProtos$ApplicationInfo initialApplication_;
    private CommonProtos$DeviceInfo initialDevice_;
    private CommonProtos$SessionInfo initialSessionInfo_;
    private CommonProtos$LibraryInfo library_;
    private k0<String, CommonProtos$Value> properties_ = k0.h();
    private String envId_ = "";
    private String userId_ = "";
    private String sessionReplay_ = "";
    private String timeOverride_ = "";
    private String ipOverride_ = "";

    public static final class a extends GeneratedMessageLite.a<UserPropertiesProtos$UserProperties, a> implements r0 {
        /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
            super(UserPropertiesProtos$UserProperties.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
    }

    static {
        UserPropertiesProtos$UserProperties userPropertiesProtos$UserProperties = new UserPropertiesProtos$UserProperties();
        DEFAULT_INSTANCE = userPropertiesProtos$UserProperties;
        GeneratedMessageLite.registerDefaultInstance(UserPropertiesProtos$UserProperties.class, userPropertiesProtos$UserProperties);
    }

    private UserPropertiesProtos$UserProperties() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = f.a[eVar.ordinal()];
        f fVar = null;
        switch (i) {
            case 1:
                return new UserPropertiesProtos$UserProperties();
            case 2:
                return new a(fVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\n\n\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u00032\u0004ဉ\u0000\u0005ဉ\u0001\u0006ဉ\u0002\u0007ဉ\u0003\bȈ\tȈ\nȈ", new Object[]{"bitField0_", "envId_", "userId_", "properties_", b.a, "initialDevice_", "initialApplication_", "library_", "initialSessionInfo_", "sessionReplay_", "timeOverride_", "ipOverride_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<UserPropertiesProtos$UserProperties> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (UserPropertiesProtos$UserProperties.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
