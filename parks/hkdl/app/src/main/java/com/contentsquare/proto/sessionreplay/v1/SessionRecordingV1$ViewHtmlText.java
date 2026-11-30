package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$ViewHtmlText extends GeneratedMessageLite<SessionRecordingV1$ViewHtmlText, a> implements r0 {
    public static final int CONTENT_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$ViewHtmlText DEFAULT_INSTANCE;
    public static final int FONT_NAMES_FIELD_NUMBER = 3;
    public static final int NUMBER_OF_LINES_FIELD_NUMBER = 2;
    private static volatile y0<SessionRecordingV1$ViewHtmlText> PARSER;
    private String content_ = C4Constants.LogDomain.DEFAULT;
    private com.google.protobuf.z.i<String> fontNames_ = GeneratedMessageLite.emptyProtobufList();
    private int numberOfLines_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$ViewHtmlText, a> implements r0 {
        private a() {
            super(SessionRecordingV1$ViewHtmlText.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$ViewHtmlText sessionRecordingV1$ViewHtmlText = new SessionRecordingV1$ViewHtmlText();
        DEFAULT_INSTANCE = sessionRecordingV1$ViewHtmlText;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$ViewHtmlText.class, sessionRecordingV1$ViewHtmlText);
    }

    private SessionRecordingV1$ViewHtmlText() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$ViewHtmlText();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u000b\u0003Ț", new Object[]{"content_", "numberOfLines_", "fontNames_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$ViewHtmlText> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$ViewHtmlText.class) {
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
