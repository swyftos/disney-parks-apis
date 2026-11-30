package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class UserPropertiesProtos$PostMobileAddUserPropertiesResponse extends GeneratedMessageLite<UserPropertiesProtos$PostMobileAddUserPropertiesResponse, a> implements l1 {
    private static final UserPropertiesProtos$PostMobileAddUserPropertiesResponse DEFAULT_INSTANCE;
    private static volatile y1<UserPropertiesProtos$PostMobileAddUserPropertiesResponse> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    private String status_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<UserPropertiesProtos$PostMobileAddUserPropertiesResponse, a> implements l1 {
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
                y1<UserPropertiesProtos$PostMobileAddUserPropertiesResponse> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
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
