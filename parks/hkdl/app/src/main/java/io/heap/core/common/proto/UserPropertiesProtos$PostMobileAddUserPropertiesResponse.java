package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class UserPropertiesProtos$PostMobileAddUserPropertiesResponse extends GeneratedMessageLite<UserPropertiesProtos$PostMobileAddUserPropertiesResponse, a> implements r0 {
    private static final UserPropertiesProtos$PostMobileAddUserPropertiesResponse DEFAULT_INSTANCE;
    private static volatile y0<UserPropertiesProtos$PostMobileAddUserPropertiesResponse> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private String status_ = "";

    public static final class a extends GeneratedMessageLite.a<UserPropertiesProtos$PostMobileAddUserPropertiesResponse, a> implements r0 {
        /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
            super(UserPropertiesProtos$PostMobileAddUserPropertiesResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        UserPropertiesProtos$PostMobileAddUserPropertiesResponse userPropertiesProtos$PostMobileAddUserPropertiesResponse = new UserPropertiesProtos$PostMobileAddUserPropertiesResponse();
        DEFAULT_INSTANCE = userPropertiesProtos$PostMobileAddUserPropertiesResponse;
        GeneratedMessageLite.registerDefaultInstance(UserPropertiesProtos$PostMobileAddUserPropertiesResponse.class, userPropertiesProtos$PostMobileAddUserPropertiesResponse);
    }

    private UserPropertiesProtos$PostMobileAddUserPropertiesResponse() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = f.a[eVar.ordinal()];
        f fVar = null;
        switch (i) {
            case 1:
                return new UserPropertiesProtos$PostMobileAddUserPropertiesResponse();
            case 2:
                return new a(fVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"status_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<UserPropertiesProtos$PostMobileAddUserPropertiesResponse> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (UserPropertiesProtos$PostMobileAddUserPropertiesResponse.class) {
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
