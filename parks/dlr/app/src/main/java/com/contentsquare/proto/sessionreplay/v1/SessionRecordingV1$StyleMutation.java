package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$StyleMutation extends GeneratedMessageLite<SessionRecordingV1$StyleMutation, a> implements l1 {
    private static final SessionRecordingV1$StyleMutation DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$StyleMutation> PARSER = null;
    public static final int STYLE_CHANGES_FIELD_NUMBER = 3;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    public static final int VIEW_ID_FIELD_NUMBER = 2;
    private int bitField0_;
    private SessionRecordingV1$ViewStyle styleChanges_;
    private long unixTimestampMs_;
    private long viewId_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$StyleMutation, a> implements l1 {
        public a u(SessionRecordingV1$ViewStyle sessionRecordingV1$ViewStyle) {
            i();
            ((SessionRecordingV1$StyleMutation) ((GeneratedMessageLite.a) this).b).f(sessionRecordingV1$ViewStyle);
            return this;
        }

        public a v(long j) {
            i();
            ((SessionRecordingV1$StyleMutation) ((GeneratedMessageLite.a) this).b).g(j);
            return this;
        }

        public a w(long j) {
            i();
            ((SessionRecordingV1$StyleMutation) ((GeneratedMessageLite.a) this).b).h(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$StyleMutation.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$StyleMutation sessionRecordingV1$StyleMutation = new SessionRecordingV1$StyleMutation();
        DEFAULT_INSTANCE = sessionRecordingV1$StyleMutation;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$StyleMutation.class, sessionRecordingV1$StyleMutation);
    }

    private SessionRecordingV1$StyleMutation() {
    }

    public static a e() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(SessionRecordingV1$ViewStyle sessionRecordingV1$ViewStyle) {
        sessionRecordingV1$ViewStyle.getClass();
        this.styleChanges_ = sessionRecordingV1$ViewStyle;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(long j) {
        this.viewId_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$StyleMutation();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0003\u0002\u0010\u0003ဉ\u0000", new Object[]{"bitField0_", "unixTimestampMs_", "viewId_", "styleChanges_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$StyleMutation> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$StyleMutation.class) {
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
