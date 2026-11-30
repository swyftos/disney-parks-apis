package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$RemovalMutation extends GeneratedMessageLite<SessionRecordingV1$RemovalMutation, a> implements l1 {
    private static final SessionRecordingV1$RemovalMutation DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$RemovalMutation> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int VIEW_ID_FIELD_NUMBER = 2;
    private long unixTimestampMs_;
    private long viewId_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$RemovalMutation, a> implements l1 {
        public a u(long j) {
            i();
            ((SessionRecordingV1$RemovalMutation) ((GeneratedMessageLite.a) this).b).e(j);
            return this;
        }

        public a v(long j) {
            i();
            ((SessionRecordingV1$RemovalMutation) ((GeneratedMessageLite.a) this).b).f(j);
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
    public void f(long j) {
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
                y1<SessionRecordingV1$RemovalMutation> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$RemovalMutation.class) {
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
