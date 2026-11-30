package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$WebviewEvent extends GeneratedMessageLite<SessionRecordingV1$WebviewEvent, a> implements r0 {
    private static final SessionRecordingV1$WebviewEvent DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    private static volatile y0<SessionRecordingV1$WebviewEvent> PARSER = null;
    public static final int WEBVIEW_ID_FIELD_NUMBER = 1;
    private String event_ = C4Constants.LogDomain.DEFAULT;
    private long webviewId_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$WebviewEvent, a> implements r0 {
        public a t(String str) {
            k();
            ((SessionRecordingV1$WebviewEvent) ((GeneratedMessageLite.a) this).b).e(str);
            return this;
        }

        public a u(long j) {
            k();
            ((SessionRecordingV1$WebviewEvent) ((GeneratedMessageLite.a) this).b).g(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$WebviewEvent.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$WebviewEvent sessionRecordingV1$WebviewEvent = new SessionRecordingV1$WebviewEvent();
        DEFAULT_INSTANCE = sessionRecordingV1$WebviewEvent;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$WebviewEvent.class, sessionRecordingV1$WebviewEvent);
    }

    private SessionRecordingV1$WebviewEvent() {
    }

    public static a d() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        str.getClass();
        this.event_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(long j) {
        this.webviewId_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$WebviewEvent();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0010\u0002Ȉ", new Object[]{"webviewId_", "event_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$WebviewEvent> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$WebviewEvent.class) {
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
