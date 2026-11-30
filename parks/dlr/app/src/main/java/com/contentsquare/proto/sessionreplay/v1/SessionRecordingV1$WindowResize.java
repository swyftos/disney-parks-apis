package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$WindowResize extends GeneratedMessageLite<SessionRecordingV1$WindowResize, a> implements l1 {
    private static final SessionRecordingV1$WindowResize DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    private static volatile y1<SessionRecordingV1$WindowResize> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private int height_;
    private long unixTimestampMs_;
    private int width_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$WindowResize, a> implements l1 {
        private a() {
            super(SessionRecordingV1$WindowResize.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$WindowResize sessionRecordingV1$WindowResize = new SessionRecordingV1$WindowResize();
        DEFAULT_INSTANCE = sessionRecordingV1$WindowResize;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$WindowResize.class, sessionRecordingV1$WindowResize);
    }

    private SessionRecordingV1$WindowResize() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$WindowResize();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0003\u0002\u000b\u0003\u000b", new Object[]{"unixTimestampMs_", "width_", "height_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$WindowResize> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$WindowResize.class) {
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
