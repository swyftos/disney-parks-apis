package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$EventPayload extends GeneratedMessageLite<SessionRecordingV1$EventPayload, a> implements r0 {
    private static final SessionRecordingV1$EventPayload DEFAULT_INSTANCE;
    public static final int EVENTS_FIELD_NUMBER = 2;
    private static volatile y0<SessionRecordingV1$EventPayload> PARSER = null;
    public static final int POSITION_FIELD_NUMBER = 3;
    public static final int SCHEMA_VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private int position_;
    private String schemaVersion_ = C4Constants.LogDomain.DEFAULT;
    private com.google.protobuf.z.i<SessionRecordingV1$Event> events_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$EventPayload, a> implements r0 {
        public a t(SessionRecordingV1$Event sessionRecordingV1$Event) {
            k();
            ((SessionRecordingV1$EventPayload) ((GeneratedMessageLite.a) this).b).e(sessionRecordingV1$Event);
            return this;
        }

        public a u(b bVar) {
            k();
            ((SessionRecordingV1$EventPayload) ((GeneratedMessageLite.a) this).b).i(bVar);
            return this;
        }

        public a v(String str) {
            k();
            ((SessionRecordingV1$EventPayload) ((GeneratedMessageLite.a) this).b).j(str);
            return this;
        }

        private a() {
            super(SessionRecordingV1$EventPayload.DEFAULT_INSTANCE);
        }
    }

    public enum b implements com.google.protobuf.z.c {
        POSITION_ABSOLUTE(0),
        POSITION_RELATIVE(1),
        UNRECOGNIZED(-1);

        public static final int POSITION_ABSOLUTE_VALUE = 0;
        public static final int POSITION_RELATIVE_VALUE = 1;
        private static final com.google.protobuf.z.d<b> internalValueMap = new a();
        private final int value;

        public class a implements com.google.protobuf.z.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$EventPayload$b$b, reason: collision with other inner class name */
        public static final class C0005b implements com.google.protobuf.z.e {
            static final com.google.protobuf.z.e a = new C0005b();

            private C0005b() {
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
                return POSITION_ABSOLUTE;
            }
            if (i != 1) {
                return null;
            }
            return POSITION_RELATIVE;
        }

        public static com.google.protobuf.z.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.z.e internalGetVerifier() {
            return C0005b.a;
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
        SessionRecordingV1$EventPayload sessionRecordingV1$EventPayload = new SessionRecordingV1$EventPayload();
        DEFAULT_INSTANCE = sessionRecordingV1$EventPayload;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$EventPayload.class, sessionRecordingV1$EventPayload);
    }

    private SessionRecordingV1$EventPayload() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(SessionRecordingV1$Event sessionRecordingV1$Event) {
        sessionRecordingV1$Event.getClass();
        g();
        this.events_.add(sessionRecordingV1$Event);
    }

    private void g() {
        com.google.protobuf.z.i<SessionRecordingV1$Event> iVar = this.events_;
        if (iVar.l()) {
            return;
        }
        this.events_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    public static a h() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(b bVar) {
        this.position_ = bVar.getNumber();
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) {
        str.getClass();
        this.schemaVersion_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$EventPayload();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003ဌ\u0000", new Object[]{"bitField0_", "schemaVersion_", "events_", SessionRecordingV1$Event.class, "position_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$EventPayload> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$EventPayload.class) {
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
