package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$InsertionMutation extends GeneratedMessageLite<SessionRecordingV1$InsertionMutation, a> implements r0 {
    private static final SessionRecordingV1$InsertionMutation DEFAULT_INSTANCE;
    public static final int INDEX_IN_PARENT_FIELD_NUMBER = 3;
    public static final int PARENT_VIEW_ID_FIELD_NUMBER = 2;
    private static volatile y0<SessionRecordingV1$InsertionMutation> PARSER = null;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int VIEW_FIELD_NUMBER = 4;
    private int bitField0_;
    private int indexInParent_;
    private long parentViewId_;
    private long unixTimestampMs_;
    private SessionRecordingV1$View view_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$InsertionMutation, a> implements r0 {
        public a t(int i) {
            k();
            ((SessionRecordingV1$InsertionMutation) ((GeneratedMessageLite.a) this).b).h(i);
            return this;
        }

        public a u(long j) {
            k();
            ((SessionRecordingV1$InsertionMutation) ((GeneratedMessageLite.a) this).b).i(j);
            return this;
        }

        public a v(long j) {
            k();
            ((SessionRecordingV1$InsertionMutation) ((GeneratedMessageLite.a) this).b).j(j);
            return this;
        }

        public a w(SessionRecordingV1$View sessionRecordingV1$View) {
            k();
            ((SessionRecordingV1$InsertionMutation) ((GeneratedMessageLite.a) this).b).k(sessionRecordingV1$View);
            return this;
        }

        private a() {
            super(SessionRecordingV1$InsertionMutation.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$InsertionMutation sessionRecordingV1$InsertionMutation = new SessionRecordingV1$InsertionMutation();
        DEFAULT_INSTANCE = sessionRecordingV1$InsertionMutation;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$InsertionMutation.class, sessionRecordingV1$InsertionMutation);
    }

    private SessionRecordingV1$InsertionMutation() {
    }

    public static a g() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i) {
        this.bitField0_ |= 2;
        this.indexInParent_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j) {
        this.bitField0_ |= 1;
        this.parentViewId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(SessionRecordingV1$View sessionRecordingV1$View) {
        sessionRecordingV1$View.getClass();
        this.view_ = sessionRecordingV1$View;
        this.bitField0_ |= 4;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$InsertionMutation();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0003\u0002တ\u0000\u0003ဋ\u0001\u0004ဉ\u0002", new Object[]{"bitField0_", "unixTimestampMs_", "parentViewId_", "indexInParent_", "view_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$InsertionMutation> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$InsertionMutation.class) {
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
