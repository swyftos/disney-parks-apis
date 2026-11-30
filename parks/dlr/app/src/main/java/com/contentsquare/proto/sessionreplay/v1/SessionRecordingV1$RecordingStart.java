package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$RecordingStart extends GeneratedMessageLite<SessionRecordingV1$RecordingStart, a> implements l1 {
    private static final SessionRecordingV1$RecordingStart DEFAULT_INSTANCE;
    public static final int IS_NEW_SESSION_FIELD_NUMBER = 3;
    private static volatile y1<SessionRecordingV1$RecordingStart> PARSER = null;
    public static final int START_REASON_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private boolean isNewSession_;
    private int startReason_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$RecordingStart, a> implements l1 {
        public a u(boolean z) {
            i();
            ((SessionRecordingV1$RecordingStart) ((GeneratedMessageLite.a) this).b).f(z);
            return this;
        }

        public a v(b bVar) {
            i();
            ((SessionRecordingV1$RecordingStart) ((GeneratedMessageLite.a) this).b).g(bVar);
            return this;
        }

        public a w(long j) {
            i();
            ((SessionRecordingV1$RecordingStart) ((GeneratedMessageLite.a) this).b).h(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$RecordingStart.DEFAULT_INSTANCE);
        }
    }

    public enum b implements m0.c {
        START_REASON_UNSPECIFIED(0),
        START_REASON_REGULAR(1),
        START_REASON_FORCED(2),
        UNRECOGNIZED(-1);

        public static final int START_REASON_FORCED_VALUE = 2;
        public static final int START_REASON_REGULAR_VALUE = 1;
        public static final int START_REASON_UNSPECIFIED_VALUE = 0;
        private static final m0.d<b> internalValueMap = new a();
        private final int value;

        public class a implements m0.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$RecordingStart$b$b, reason: collision with other inner class name */
        public static final class C0133b implements m0.e {
            static final m0.e a = new C0133b();

            private C0133b() {
            }

            public boolean a(int i) {
                return b.forNumber(i) != null;
            }
        }

        b(int i) {
            this.value = i;
        }

        public static b forNumber(int i) {
            if (i == 0) {
                return START_REASON_UNSPECIFIED;
            }
            if (i == 1) {
                return START_REASON_REGULAR;
            }
            if (i != 2) {
                return null;
            }
            return START_REASON_FORCED;
        }

        public static m0.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static m0.e internalGetVerifier() {
            return C0133b.a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        SessionRecordingV1$RecordingStart sessionRecordingV1$RecordingStart = new SessionRecordingV1$RecordingStart();
        DEFAULT_INSTANCE = sessionRecordingV1$RecordingStart;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$RecordingStart.class, sessionRecordingV1$RecordingStart);
    }

    private SessionRecordingV1$RecordingStart() {
    }

    public static a e() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        this.isNewSession_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(b bVar) {
        this.startReason_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$RecordingStart();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0003\u0002\f\u0003\u0007", new Object[]{"unixTimestampMs_", "startReason_", "isNewSession_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$RecordingStart> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$RecordingStart.class) {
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
