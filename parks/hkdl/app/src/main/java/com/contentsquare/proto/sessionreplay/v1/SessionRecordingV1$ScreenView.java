package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$ScreenView extends GeneratedMessageLite<SessionRecordingV1$ScreenView, a> implements r0 {
    private static final SessionRecordingV1$ScreenView DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$ScreenView> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private String title_ = C4Constants.LogDomain.DEFAULT;
    private long unixTimestampMs_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$ScreenView, a> implements r0 {
        public a t(long j) {
            k();
            ((SessionRecordingV1$ScreenView) ((GeneratedMessageLite.a) this).b).d(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$ScreenView.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$ScreenView sessionRecordingV1$ScreenView = new SessionRecordingV1$ScreenView();
        DEFAULT_INSTANCE = sessionRecordingV1$ScreenView;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$ScreenView.class, sessionRecordingV1$ScreenView);
    }

    private SessionRecordingV1$ScreenView() {
    }

    public static a c() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$ScreenView();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0003\u0002Ȉ", new Object[]{"unixTimestampMs_", "title_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$ScreenView> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$ScreenView.class) {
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
