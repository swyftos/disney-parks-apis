package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$MoveMutation extends GeneratedMessageLite<SessionRecordingV1$MoveMutation, a> implements l1 {
    private static final SessionRecordingV1$MoveMutation DEFAULT_INSTANCE;
    public static final int INDEX_IN_PARENT_FIELD_NUMBER = 4;
    public static final int NEW_PARENT_VIEW_ID_FIELD_NUMBER = 3;
    private static volatile y1<SessionRecordingV1$MoveMutation> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int VIEW_ID_FIELD_NUMBER = 2;
    private int indexInParent_;
    private long newParentViewId_;
    private long unixTimestampMs_;
    private long viewId_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$MoveMutation, a> implements l1 {
        private a() {
            super(SessionRecordingV1$MoveMutation.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$MoveMutation sessionRecordingV1$MoveMutation = new SessionRecordingV1$MoveMutation();
        DEFAULT_INSTANCE = sessionRecordingV1$MoveMutation;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$MoveMutation.class, sessionRecordingV1$MoveMutation);
    }

    private SessionRecordingV1$MoveMutation() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$MoveMutation();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0003\u0002\u0010\u0003\u0010\u0004\u000b", new Object[]{"unixTimestampMs_", "viewId_", "newParentViewId_", "indexInParent_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$MoveMutation> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$MoveMutation.class) {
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
