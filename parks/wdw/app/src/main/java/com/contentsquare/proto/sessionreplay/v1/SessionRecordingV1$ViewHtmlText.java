package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$ViewHtmlText extends GeneratedMessageLite<SessionRecordingV1$ViewHtmlText, a> implements l1 {
    public static final int CONTENT_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$ViewHtmlText DEFAULT_INSTANCE;
    public static final int FONT_NAMES_FIELD_NUMBER = 3;
    public static final int NUMBER_OF_LINES_FIELD_NUMBER = 2;
    private static volatile y1<SessionRecordingV1$ViewHtmlText> PARSER;
    private String content_ = ResidentOffersDataFactory.EMPTY_STRING;
    private m0.j<String> fontNames_ = GeneratedMessageLite.emptyProtobufList();
    private int numberOfLines_;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$ViewHtmlText, a> implements l1 {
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
                y1<SessionRecordingV1$ViewHtmlText> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$ViewHtmlText.class) {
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
