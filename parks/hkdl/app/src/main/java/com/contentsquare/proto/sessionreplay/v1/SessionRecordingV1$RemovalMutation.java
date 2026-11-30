package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$RemovalMutation extends GeneratedMessageLite<SessionRecordingV1$RemovalMutation, a> implements r0 {
    private static final SessionRecordingV1$RemovalMutation DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$RemovalMutation> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int VIEW_ID_FIELD_NUMBER = 2;
    private long unixTimestampMs_;
    private long viewId_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$RemovalMutation, a> implements r0 {
        public a t(long j) {
            k();
            ((SessionRecordingV1$RemovalMutation) ((GeneratedMessageLite.a) this).b).e(j);
            return this;
        }

        public a u(long j) {
            k();
            ((SessionRecordingV1$RemovalMutation) ((GeneratedMessageLite.a) this).b).g(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$RemovalMutation.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$RemovalMutation sessionRecordingV1$RemovalMutation = new SessionRecordingV1$RemovalMutation();
        DEFAULT_INSTANCE = sessionRecordingV1$RemovalMutation;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$RemovalMutation.class, sessionRecordingV1$RemovalMutation);
    }

    private SessionRecordingV1$RemovalMutation() {
    }

    public static a d() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(long j) {
        this.viewId_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$RemovalMutation();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0003\u0002\u0010", new Object[]{"unixTimestampMs_", "viewId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$RemovalMutation> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$RemovalMutation.class) {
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
