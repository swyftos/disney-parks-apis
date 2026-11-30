package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$JsError extends GeneratedMessageLite<SessionRecordingV1$JsError, a> implements r0 {
    public static final int COL_NUMBER_FIELD_NUMBER = 5;
    private static final SessionRecordingV1$JsError DEFAULT_INSTANCE;
    public static final int ERROR_SOURCE_FIELD_NUMBER = 6;
    public static final int FILENAME_FIELD_NUMBER = 3;
    public static final int LINE_NUMBER_FIELD_NUMBER = 4;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    public static final int PAGE_URL_FIELD_NUMBER = 8;
    private static volatile y0<SessionRecordingV1$JsError> PARSER = null;
    public static final int RELATIVE_TIME_FIELD_NUMBER = 1;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 7;
    private int bitField0_;
    private int colNumber_;
    private int lineNumber_;
    private long relativeTime_;
    private long unixTimestampMs_;
    private String message_ = C4Constants.LogDomain.DEFAULT;
    private String filename_ = C4Constants.LogDomain.DEFAULT;
    private String errorSource_ = C4Constants.LogDomain.DEFAULT;
    private String pageUrl_ = C4Constants.LogDomain.DEFAULT;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$JsError, a> implements r0 {
        public a C(long j) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).s(j);
            return this;
        }

        public a t(int i) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).l(i);
            return this;
        }

        public a u(String str) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).m(str);
            return this;
        }

        public a v(String str) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).n(str);
            return this;
        }

        public a w(int i) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).o(i);
            return this;
        }

        public a x(String str) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).p(str);
            return this;
        }

        public a y(String str) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).q(str);
            return this;
        }

        public a z(long j) {
            k();
            ((SessionRecordingV1$JsError) ((GeneratedMessageLite.a) this).b).r(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$JsError.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$JsError sessionRecordingV1$JsError = new SessionRecordingV1$JsError();
        DEFAULT_INSTANCE = sessionRecordingV1$JsError;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$JsError.class, sessionRecordingV1$JsError);
    }

    private SessionRecordingV1$JsError() {
    }

    public static a k() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i) {
        this.colNumber_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.errorSource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.filename_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i) {
        this.lineNumber_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.pageUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(long j) {
        this.relativeTime_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$JsError();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u0003\u0002Ȉ\u0003ለ\u0000\u0004\u000b\u0005\u000b\u0006ለ\u0001\u0007\u0003\bለ\u0002", new Object[]{"bitField0_", "relativeTime_", "message_", "filename_", "lineNumber_", "colNumber_", "errorSource_", "unixTimestampMs_", "pageUrl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$JsError> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$JsError.class) {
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
