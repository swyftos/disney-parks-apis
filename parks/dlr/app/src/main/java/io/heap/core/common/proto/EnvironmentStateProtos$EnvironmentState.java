package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class EnvironmentStateProtos$EnvironmentState extends GeneratedMessageLite<EnvironmentStateProtos$EnvironmentState, a> implements l1 {
    public static final int ACTIVE_SESSION_FIELD_NUMBER = 5;
    public static final int ACTIVE_UNATTRIBUTED_PAGEVIEW_FIELD_NUMBER = 8;
    private static final EnvironmentStateProtos$EnvironmentState DEFAULT_INSTANCE;
    public static final int ENV_ID_FIELD_NUMBER = 1;
    public static final int IDENTITY_FIELD_NUMBER = 3;
    public static final int LAST_OBSERVED_VERSION_FIELD_NUMBER = 7;
    private static volatile y1<EnvironmentStateProtos$EnvironmentState> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 4;
    public static final int SESSION_EXPIRATION_DATE_FIELD_NUMBER = 6;
    public static final int USER_ID_FIELD_NUMBER = 2;
    private CommonProtos$SessionInfo activeSession_;
    private CommonProtos$PageviewInfo activeUnattributedPageview_;
    private int bitField0_;
    private CommonProtos$ApplicationInfo lastObservedVersion_;
    private long sessionExpirationDate_;
    private b1<String, String> properties_ = b1.i();
    private String envId_ = Utils.Str.EMPTY_STRING;
    private String userId_ = Utils.Str.EMPTY_STRING;
    private String identity_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<EnvironmentStateProtos$EnvironmentState, a> implements l1 {
        /* synthetic */ a(c cVar) {
            this();
        }

        private a() {
            super(EnvironmentStateProtos$EnvironmentState.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, Utils.Str.EMPTY_STRING, bVar, Utils.Str.EMPTY_STRING);
        }
    }

    static {
        EnvironmentStateProtos$EnvironmentState environmentStateProtos$EnvironmentState = new EnvironmentStateProtos$EnvironmentState();
        DEFAULT_INSTANCE = environmentStateProtos$EnvironmentState;
        GeneratedMessageLite.registerDefaultInstance(EnvironmentStateProtos$EnvironmentState.class, environmentStateProtos$EnvironmentState);
    }

    private EnvironmentStateProtos$EnvironmentState() {
    }

    public CommonProtos$SessionInfo b() {
        CommonProtos$SessionInfo commonProtos$SessionInfo = this.activeSession_;
        return commonProtos$SessionInfo == null ? CommonProtos$SessionInfo.b() : commonProtos$SessionInfo;
    }

    public String c() {
        return this.envId_;
    }

    public String d() {
        return this.identity_;
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = c.a[eVar.ordinal()];
        c cVar = null;
        switch (i) {
            case 1:
                return new EnvironmentStateProtos$EnvironmentState();
            case 2:
                return new a(cVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0001\u0000\u0000\u0001Ȉ\u0002ለ\u0000\u0003ለ\u0001\u00042\u0005ဉ\u0002\u0006ဂ\u0003\u0007ဉ\u0004\bဉ\u0005", new Object[]{"bitField0_", "envId_", "userId_", "identity_", "properties_", b.a, "activeSession_", "sessionExpirationDate_", "lastObservedVersion_", "activeUnattributedPageview_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<EnvironmentStateProtos$EnvironmentState> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (EnvironmentStateProtos$EnvironmentState.class) {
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

    public long e() {
        return this.sessionExpirationDate_;
    }

    public boolean f() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean g() {
        return (this.bitField0_ & 1) != 0;
    }

    public String getUserId() {
        return this.userId_;
    }
}
