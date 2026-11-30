package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$AppStateChange extends GeneratedMessageLite<SessionRecordingV1$AppStateChange, a> implements r0 {
    private static final SessionRecordingV1$AppStateChange DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$AppStateChange> PARSER = null;
    public static final int STATE_TRANSITION_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int stateTransition_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$AppStateChange, a> implements r0 {
        public a t(b bVar) {
            k();
            ((SessionRecordingV1$AppStateChange) ((GeneratedMessageLite.a) this).b).e(bVar);
            return this;
        }

        public a u(long j) {
            k();
            ((SessionRecordingV1$AppStateChange) ((GeneratedMessageLite.a) this).b).g(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$AppStateChange.DEFAULT_INSTANCE);
        }
    }

    public enum b implements com.google.protobuf.z.c {
        TRANSITION_UNSPECIFIED(0),
        TRANSITION_INACTIVE(1),
        TRANSITION_BACKGROUND(2),
        TRANSITION_FOREGROUND(3),
        TRANSITION_ACTIVE(4),
        UNRECOGNIZED(-1);

        public static final int TRANSITION_ACTIVE_VALUE = 4;
        public static final int TRANSITION_BACKGROUND_VALUE = 2;
        public static final int TRANSITION_FOREGROUND_VALUE = 3;
        public static final int TRANSITION_INACTIVE_VALUE = 1;
        public static final int TRANSITION_UNSPECIFIED_VALUE = 0;
        private static final com.google.protobuf.z.d<b> internalValueMap = new a();
        private final int value;

        public class a implements com.google.protobuf.z.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$AppStateChange$b$b, reason: collision with other inner class name */
        public static final class C0004b implements com.google.protobuf.z.e {
            static final com.google.protobuf.z.e a = new C0004b();

            private C0004b() {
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
                return TRANSITION_UNSPECIFIED;
            }
            if (i == 1) {
                return TRANSITION_INACTIVE;
            }
            if (i == 2) {
                return TRANSITION_BACKGROUND;
            }
            if (i == 3) {
                return TRANSITION_FOREGROUND;
            }
            if (i != 4) {
                return null;
            }
            return TRANSITION_ACTIVE;
        }

        public static com.google.protobuf.z.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.z.e internalGetVerifier() {
            return C0004b.a;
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
        SessionRecordingV1$AppStateChange sessionRecordingV1$AppStateChange = new SessionRecordingV1$AppStateChange();
        DEFAULT_INSTANCE = sessionRecordingV1$AppStateChange;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$AppStateChange.class, sessionRecordingV1$AppStateChange);
    }

    private SessionRecordingV1$AppStateChange() {
    }

    public static a d() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(b bVar) {
        this.stateTransition_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$AppStateChange();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0003\u0002\f", new Object[]{"unixTimestampMs_", "stateTransition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$AppStateChange> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$AppStateChange.class) {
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
