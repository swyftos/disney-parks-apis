package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$Crash extends GeneratedMessageLite<SessionRecordingV1$Crash, a> implements l1 {
    public static final int CRASH_ID_FIELD_NUMBER = 2;
    private static final SessionRecordingV1$Crash DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 4;
    private static volatile y1<SessionRecordingV1$Crash> PARSER = null;
    public static final int RELATIVE_TIME_FIELD_NUMBER = 3;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int bitField0_;
    private long crashId_;
    private String errorSource_ = ResidentOffersDataFactory.EMPTY_STRING;
    private long relativeTime_;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$Crash, a> implements l1 {
        public a u(long j) {
            i();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).g(j);
            return this;
        }

        public a v(String str) {
            i();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).h(str);
            return this;
        }

        public a w(long j) {
            i();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).i(j);
            return this;
        }

        public a x(long j) {
            i();
            ((SessionRecordingV1$Crash) ((GeneratedMessageLite.a) this).b).j(j);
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

    public static a f() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(long j) {
        this.crashId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j) {
        this.relativeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j) {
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
                y1<SessionRecordingV1$Crash> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$Crash.class) {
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
