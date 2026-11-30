package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$CustomError extends GeneratedMessageLite<SessionRecordingV1$CustomError, a> implements r0 {
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 3;
    private static final SessionRecordingV1$CustomError DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 4;
    public static final int MESSAGE_FIELD_NUMBER = 1;
    private static volatile y0<SessionRecordingV1$CustomError> PARSER = null;
    public static final int RELATIVE_TIME_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 5;
    private int bitField0_;
    private long relativeTime_;
    private long unixTimestampMs_;
    private k0<String, String> customAttributes_ = k0.h();
    private String message_ = C4Constants.LogDomain.DEFAULT;
    private String errorSource_ = C4Constants.LogDomain.DEFAULT;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$CustomError, a> implements r0 {
        public Map<String, String> t() {
            return Collections.unmodifiableMap(((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).h());
        }

        public a u(Map<String, String> map) {
            k();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).i().putAll(map);
            return this;
        }

        public a v(String str) {
            k();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).m(str);
            return this;
        }

        public a w(String str) {
            k();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).n(str);
            return this;
        }

        public a x(long j) {
            k();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).o(j);
            return this;
        }

        public a y(long j) {
            k();
            ((SessionRecordingV1$CustomError) ((GeneratedMessageLite.a) this).b).p(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$CustomError.DEFAULT_INSTANCE);
        }
    }

    public static final class b {
        static final j0<String, String> a;

        static {
            s1.b bVar = s1.b.STRING;
            a = j0.d(bVar, C4Constants.LogDomain.DEFAULT, bVar, C4Constants.LogDomain.DEFAULT);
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
    public Map<String, String> i() {
        return k();
    }

    private k0<String, String> j() {
        return this.customAttributes_;
    }

    private k0<String, String> k() {
        if (!this.customAttributes_.m()) {
            this.customAttributes_ = this.customAttributes_.p();
        }
        return this.customAttributes_;
    }

    public static a l() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(long j) {
        this.relativeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(long j) {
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
                y0<SessionRecordingV1$CustomError> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$CustomError.class) {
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

    public Map<String, String> h() {
        return Collections.unmodifiableMap(j());
    }
}
