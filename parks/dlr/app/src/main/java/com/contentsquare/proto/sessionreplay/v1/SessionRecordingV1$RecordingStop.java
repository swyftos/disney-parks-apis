package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$RecordingStop extends GeneratedMessageLite<SessionRecordingV1$RecordingStop, a> implements l1 {
    private static final SessionRecordingV1$RecordingStop DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$RecordingStop> PARSER = null;
    public static final int STOP_REASON_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int stopReason_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$RecordingStop, a> implements l1 {
        private a() {
            super(SessionRecordingV1$RecordingStop.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$RecordingStop sessionRecordingV1$RecordingStop = new SessionRecordingV1$RecordingStop();
        DEFAULT_INSTANCE = sessionRecordingV1$RecordingStop;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$RecordingStop.class, sessionRecordingV1$RecordingStop);
    }

    private SessionRecordingV1$RecordingStop() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$RecordingStop();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0003\u0002\f", new Object[]{"unixTimestampMs_", "stopReason_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$RecordingStop> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$RecordingStop.class) {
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
