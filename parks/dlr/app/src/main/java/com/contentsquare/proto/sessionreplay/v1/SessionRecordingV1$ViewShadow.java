package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$ViewShadow extends GeneratedMessageLite<SessionRecordingV1$ViewShadow, a> implements l1 {
    private static final SessionRecordingV1$ViewShadow DEFAULT_INSTANCE;
    public static final int OFFSET_X_FIELD_NUMBER = 1;
    public static final int OFFSET_Y_FIELD_NUMBER = 2;
    public static final int OPACITY_FIELD_NUMBER = 3;
    private static volatile y1<SessionRecordingV1$ViewShadow> PARSER = null;
    public static final int RADIUS_FIELD_NUMBER = 4;
    private float offsetX_;
    private float offsetY_;
    private float opacity_;
    private float radius_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$ViewShadow, a> implements l1 {
        private a() {
            super(SessionRecordingV1$ViewShadow.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$ViewShadow sessionRecordingV1$ViewShadow = new SessionRecordingV1$ViewShadow();
        DEFAULT_INSTANCE = sessionRecordingV1$ViewShadow;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$ViewShadow.class, sessionRecordingV1$ViewShadow);
    }

    private SessionRecordingV1$ViewShadow() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$ViewShadow();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0001\u0002\u0001\u0003\u0001\u0004\u0001", new Object[]{"offsetX_", "offsetY_", "opacity_", "radius_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$ViewShadow> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$ViewShadow.class) {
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
