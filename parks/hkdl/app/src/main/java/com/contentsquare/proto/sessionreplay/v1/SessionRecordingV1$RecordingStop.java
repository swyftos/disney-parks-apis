package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$RecordingStop extends GeneratedMessageLite<SessionRecordingV1$RecordingStop, a> implements r0 {
    private static final SessionRecordingV1$RecordingStop DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$RecordingStop> PARSER = null;
    public static final int STOP_REASON_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int stopReason_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$RecordingStop, a> implements r0 {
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
                y0<SessionRecordingV1$RecordingStop> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$RecordingStop.class) {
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
