package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$RecordingStart extends GeneratedMessageLite<SessionRecordingV1$RecordingStart, a> implements r0 {
    private static final SessionRecordingV1$RecordingStart DEFAULT_INSTANCE;
    public static final int IS_NEW_SESSION_FIELD_NUMBER = 3;
    private static volatile y0<SessionRecordingV1$RecordingStart> PARSER = null;
    public static final int START_REASON_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private boolean isNewSession_;
    private int startReason_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$RecordingStart, a> implements r0 {
        public a t(boolean z) {
            k();
            ((SessionRecordingV1$RecordingStart) ((GeneratedMessageLite.a) this).b).g(z);
            return this;
        }

        public a u(b bVar) {
            k();
            ((SessionRecordingV1$RecordingStart) ((GeneratedMessageLite.a) this).b).h(bVar);
            return this;
        }

        public a v(long j) {
            k();
            ((SessionRecordingV1$RecordingStart) ((GeneratedMessageLite.a) this).b).i(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$RecordingStart.DEFAULT_INSTANCE);
        }
    }

    public enum b implements com.google.protobuf.z.c {
        START_REASON_UNSPECIFIED(0),
        START_REASON_REGULAR(1),
        START_REASON_FORCED(2),
        UNRECOGNIZED(-1);

        public static final int START_REASON_FORCED_VALUE = 2;
        public static final int START_REASON_REGULAR_VALUE = 1;
        public static final int START_REASON_UNSPECIFIED_VALUE = 0;
        private static final com.google.protobuf.z.d<b> internalValueMap = new a();
        private final int value;

        public class a implements com.google.protobuf.z.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$RecordingStart$b$b, reason: collision with other inner class name */
        public static final class C0008b implements com.google.protobuf.z.e {
            static final com.google.protobuf.z.e a = new C0008b();

            private C0008b() {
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

        public static com.google.protobuf.z.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.z.e internalGetVerifier() {
            return C0008b.a;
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
    public void g(boolean z) {
        this.isNewSession_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(b bVar) {
        this.startReason_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j) {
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
                y0<SessionRecordingV1$RecordingStart> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$RecordingStart.class) {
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
