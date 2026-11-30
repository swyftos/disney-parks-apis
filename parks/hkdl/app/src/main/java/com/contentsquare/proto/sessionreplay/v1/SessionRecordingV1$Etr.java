package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$Etr extends GeneratedMessageLite<SessionRecordingV1$Etr, a> implements r0 {
    private static final SessionRecordingV1$Etr DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0<SessionRecordingV1$Etr> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 2;
    private String name_ = C4Constants.LogDomain.DEFAULT;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$Etr, a> implements r0 {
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
                y0<SessionRecordingV1$Etr> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$Etr.class) {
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
