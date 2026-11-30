package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$EventPayloadVersion extends GeneratedMessageLite<SessionRecordingV1$EventPayloadVersion, a> implements l1 {
    private static final SessionRecordingV1$EventPayloadVersion DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$EventPayloadVersion> PARSER = null;
    public static final int SCHEMA_VERSION_FIELD_NUMBER = 1;
    private String schemaVersion_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$EventPayloadVersion, a> implements l1 {
        private a() {
            super(SessionRecordingV1$EventPayloadVersion.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$EventPayloadVersion sessionRecordingV1$EventPayloadVersion = new SessionRecordingV1$EventPayloadVersion();
        DEFAULT_INSTANCE = sessionRecordingV1$EventPayloadVersion;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$EventPayloadVersion.class, sessionRecordingV1$EventPayloadVersion);
    }

    private SessionRecordingV1$EventPayloadVersion() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$EventPayloadVersion();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"schemaVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$EventPayloadVersion> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$EventPayloadVersion.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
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
