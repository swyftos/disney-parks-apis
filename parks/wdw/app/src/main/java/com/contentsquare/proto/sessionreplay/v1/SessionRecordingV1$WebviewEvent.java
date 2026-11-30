package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$WebviewEvent extends GeneratedMessageLite<SessionRecordingV1$WebviewEvent, a> implements l1 {
    private static final SessionRecordingV1$WebviewEvent DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    private static volatile y1<SessionRecordingV1$WebviewEvent> PARSER = null;
    public static final int WEBVIEW_ID_FIELD_NUMBER = 1;
    private String event_ = ResidentOffersDataFactory.EMPTY_STRING;
    private long webviewId_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$WebviewEvent, a> implements l1 {
        public a u(String str) {
            i();
            ((SessionRecordingV1$WebviewEvent) ((GeneratedMessageLite.a) this).b).e(str);
            return this;
        }

        public a v(long j) {
            i();
            ((SessionRecordingV1$WebviewEvent) ((GeneratedMessageLite.a) this).b).f(j);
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
    public void f(long j) {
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
                y1<SessionRecordingV1$WebviewEvent> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$WebviewEvent.class) {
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
