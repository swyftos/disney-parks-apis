package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$CustomError extends GeneratedMessageLite<SessionRecordingV1$CustomError, a> implements l1 {
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 3;
    private static final SessionRecordingV1$CustomError DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 4;
    public static final int MESSAGE_FIELD_NUMBER = 1;
    private static volatile y1<SessionRecordingV1$CustomError> PARSER = null;
    public static final int RELATIVE_TIME_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 5;
    private int bitField0_;
    private long relativeTime_;
    private long unixTimestampMs_;
    private b1<String, String> customAttributes_ = b1.i();
    private String message_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String errorSource_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$CustomError, a> implements l1 {
        public Map<String, String> u() {
            return Collections.unmodifiableMap(((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).g());
        }

        public a v(Map<String, String> map) {
            i();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).h().putAll(map);
            return this;
        }

        public a w(String str) {
            i();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).l(str);
            return this;
        }

        public a x(String str) {
            i();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).m(str);
            return this;
        }

        public a y(long j) {
            i();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).n(j);
            return this;
        }

        public a z(long j) {
            i();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).o(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$CustomError.DEFAULT_INSTANCE);
        }
    }

    public static final class b {
        static final z0<String, String> a;

        static {
            e3.b bVar = e3.b.STRING;
            a = z0.d(bVar, ResidentOffersDataFactory.EMPTY_STRING, bVar, ResidentOffersDataFactory.EMPTY_STRING);
        }
    }

    static {
        SessionRecordingV1$CustomError sessionRecordingV1$CustomError = new SessionRecordingV1$CustomError();
        DEFAULT_INSTANCE = sessionRecordingV1$CustomError;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$CustomError.class, sessionRecordingV1$CustomError);
    }

    private SessionRecordingV1$CustomError() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> h() {
        return j();
    }

    private b1<String, String> i() {
        return this.customAttributes_;
    }

    private b1<String, String> j() {
        if (!this.customAttributes_.n()) {
            this.customAttributes_ = this.customAttributes_.r();
        }
        return this.customAttributes_;
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(long j) {
        this.relativeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$CustomError();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0000\u0000\u0001Ȉ\u0002\u0003\u00032\u0004ለ\u0000\u0005\u0003", new Object[]{"bitField0_", "message_", "relativeTime_", "customAttributes_", b.a, "errorSource_", "unixTimestampMs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$CustomError> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$CustomError.class) {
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

    public Map<String, String> g() {
        return Collections.unmodifiableMap(i());
    }
}
