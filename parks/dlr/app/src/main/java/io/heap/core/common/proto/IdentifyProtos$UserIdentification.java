package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.r2;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class IdentifyProtos$UserIdentification extends GeneratedMessageLite<IdentifyProtos$UserIdentification, a> implements l1 {
    private static final IdentifyProtos$UserIdentification DEFAULT_INSTANCE;
    public static final int ENV_ID_FIELD_NUMBER = 1;
    public static final int IDENTITY_FIELD_NUMBER = 3;
    public static final int IP_OVERRIDE_FIELD_NUMBER = 6;
    public static final int LIBRARY_FIELD_NUMBER = 5;
    private static volatile y1<IdentifyProtos$UserIdentification> PARSER = null;
    public static final int TIME_FIELD_NUMBER = 4;
    public static final int TIME_OVERRIDE_FIELD_NUMBER = 7;
    public static final int USER_ID_FIELD_NUMBER = 2;
    private int bitField0_;
    private CommonProtos$LibraryInfo library_;
    private boolean timeOverride_;
    private r2 time_;
    private String envId_ = Utils.Str.EMPTY_STRING;
    private String userId_ = Utils.Str.EMPTY_STRING;
    private String identity_ = Utils.Str.EMPTY_STRING;
    private String ipOverride_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<IdentifyProtos$UserIdentification, a> implements l1 {
        /* synthetic */ a(d dVar) {
            this();
        }

        private a() {
            super(IdentifyProtos$UserIdentification.DEFAULT_INSTANCE);
        }
    }

    static {
        IdentifyProtos$UserIdentification identifyProtos$UserIdentification = new IdentifyProtos$UserIdentification();
        DEFAULT_INSTANCE = identifyProtos$UserIdentification;
        GeneratedMessageLite.registerDefaultInstance(IdentifyProtos$UserIdentification.class, identifyProtos$UserIdentification);
    }

    private IdentifyProtos$UserIdentification() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = d.a[eVar.ordinal()];
        d dVar = null;
        switch (i) {
            case 1:
                return new IdentifyProtos$UserIdentification();
            case 2:
                return new a(dVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004ဉ\u0000\u0005ဉ\u0001\u0006Ȉ\u0007\u0007", new Object[]{"bitField0_", "envId_", "userId_", "identity_", "time_", "library_", "ipOverride_", "timeOverride_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<IdentifyProtos$UserIdentification> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (IdentifyProtos$UserIdentification.class) {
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
