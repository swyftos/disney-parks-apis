package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$Crash extends GeneratedMessageLite<SessionRecordingV1$Crash, a> implements r0 {
    public static final int CRASH_ID_FIELD_NUMBER = 2;
    private static final SessionRecordingV1$Crash DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 4;
    private static volatile y0<SessionRecordingV1$Crash> PARSER = null;
    public static final int RELATIVE_TIME_FIELD_NUMBER = 3;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int bitField0_;
    private long crashId_;
    private String errorSource_ = C4Constants.LogDomain.DEFAULT;
    private long relativeTime_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$Crash, a> implements r0 {
        public a t(long j) {
            k();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).h(j);
            return this;
        }

        public a u(String str) {
            k();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).i(str);
            return this;
        }

        public a v(long j) {
            k();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).j(j);
            return this;
        }

        public a w(long j) {
            k();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).k(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$Crash.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$Crash sessionRecordingV1$Crash = new SessionRecordingV1$Crash();
        DEFAULT_INSTANCE = sessionRecordingV1$Crash;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$Crash.class, sessionRecordingV1$Crash);
    }

    private SessionRecordingV1$Crash() {
    }

    public static a g() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(long j) {
        this.crashId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j) {
        this.relativeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$Crash();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0003\u0002\u0003\u0003\u0003\u0004ለ\u0000", new Object[]{"bitField0_", "unixTimestampMs_", "crashId_", "relativeTime_", "errorSource_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$Crash> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$Crash.class) {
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
