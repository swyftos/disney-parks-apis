package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$Etr extends GeneratedMessageLite<SessionRecordingV1$Etr, a> implements l1 {
    private static final SessionRecordingV1$Etr DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y1<SessionRecordingV1$Etr> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 2;
    private String name_ = ResidentOffersDataFactory.EMPTY_STRING;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$Etr, a> implements l1 {
        private a() {
            super(SessionRecordingV1$Etr.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$Etr sessionRecordingV1$Etr = new SessionRecordingV1$Etr();
        DEFAULT_INSTANCE = sessionRecordingV1$Etr;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$Etr.class, sessionRecordingV1$Etr);
    }

    private SessionRecordingV1$Etr() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$Etr();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0003", new Object[]{"name_", "unixTimestampMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$Etr> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$Etr.class) {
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
