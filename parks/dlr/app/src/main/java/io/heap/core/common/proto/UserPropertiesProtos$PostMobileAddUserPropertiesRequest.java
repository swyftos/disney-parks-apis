package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class UserPropertiesProtos$PostMobileAddUserPropertiesRequest extends GeneratedMessageLite<UserPropertiesProtos$PostMobileAddUserPropertiesRequest, a> implements l1 {
    private static final UserPropertiesProtos$PostMobileAddUserPropertiesRequest DEFAULT_INSTANCE;
    private static volatile y1<UserPropertiesProtos$PostMobileAddUserPropertiesRequest> PARSER = null;
    public static final int USER_PROPERTIES_FIELD_NUMBER = 1;
    private int bitField0_;
    private UserPropertiesProtos$UserProperties userProperties_;

    public static final class a extends GeneratedMessageLite.a<UserPropertiesProtos$PostMobileAddUserPropertiesRequest, a> implements l1 {
        /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
            super(UserPropertiesProtos$PostMobileAddUserPropertiesRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        UserPropertiesProtos$PostMobileAddUserPropertiesRequest userPropertiesProtos$PostMobileAddUserPropertiesRequest = new UserPropertiesProtos$PostMobileAddUserPropertiesRequest();
        DEFAULT_INSTANCE = userPropertiesProtos$PostMobileAddUserPropertiesRequest;
        GeneratedMessageLite.registerDefaultInstance(UserPropertiesProtos$PostMobileAddUserPropertiesRequest.class, userPropertiesProtos$PostMobileAddUserPropertiesRequest);
    }

    private UserPropertiesProtos$PostMobileAddUserPropertiesRequest() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = f.a[eVar.ordinal()];
        f fVar = null;
        switch (i) {
            case 1:
                return new UserPropertiesProtos$PostMobileAddUserPropertiesRequest();
            case 2:
                return new a(fVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "userProperties_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<UserPropertiesProtos$PostMobileAddUserPropertiesRequest> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (UserPropertiesProtos$PostMobileAddUserPropertiesRequest.class) {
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
