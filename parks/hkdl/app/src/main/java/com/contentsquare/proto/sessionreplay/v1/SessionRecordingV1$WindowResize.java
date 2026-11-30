package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$WindowResize extends GeneratedMessageLite<SessionRecordingV1$WindowResize, a> implements r0 {
    private static final SessionRecordingV1$WindowResize DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    private static volatile y0<SessionRecordingV1$WindowResize> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private int height_;
    private long unixTimestampMs_;
    private int width_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$WindowResize, a> implements r0 {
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
                y0<SessionRecordingV1$WindowResize> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$WindowResize.class) {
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
