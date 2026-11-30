package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$EndOfScreenView extends GeneratedMessageLite<SessionRecordingV1$EndOfScreenView, a> implements r0 {
    private static final SessionRecordingV1$EndOfScreenView DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$EndOfScreenView> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$EndOfScreenView, a> implements r0 {
        public a t(long j) {
            k();
            ((SessionRecordingV1$EndOfScreenView) ((GeneratedMessageLite.a) this).b).d(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$EndOfScreenView.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$EndOfScreenView sessionRecordingV1$EndOfScreenView = new SessionRecordingV1$EndOfScreenView();
        DEFAULT_INSTANCE = sessionRecordingV1$EndOfScreenView;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$EndOfScreenView.class, sessionRecordingV1$EndOfScreenView);
    }

    private SessionRecordingV1$EndOfScreenView() {
    }

    public static a c() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$EndOfScreenView();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0003", new Object[]{"unixTimestampMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$EndOfScreenView> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$EndOfScreenView.class) {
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
