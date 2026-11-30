package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$GraphMetadata extends GeneratedMessageLite<SessionRecordingV1$GraphMetadata, a> implements l1 {
    public static final int CLASS_NAME_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$GraphMetadata DEFAULT_INSTANCE;
    public static final int INCREMENTAL_PATH_FIELD_NUMBER = 2;
    private static volatile y1<SessionRecordingV1$GraphMetadata> PARSER = null;
    public static final int RELIABLE_PATH_FIELD_NUMBER = 3;
    private int bitField0_;
    private String className_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String incrementalPath_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String reliablePath_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$GraphMetadata, a> implements l1 {
        public a u(String str) {
            i();
            ((SessionRecordingV1$GraphMetadata) ((GeneratedMessageLite.a) this).b).e(str);
            return this;
        }

        public a v(String str) {
            i();
            ((SessionRecordingV1$GraphMetadata) ((GeneratedMessageLite.a) this).b).f(str);
            return this;
        }

        private a() {
            super(SessionRecordingV1$GraphMetadata.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$GraphMetadata sessionRecordingV1$GraphMetadata = new SessionRecordingV1$GraphMetadata();
        DEFAULT_INSTANCE = sessionRecordingV1$GraphMetadata;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$GraphMetadata.class, sessionRecordingV1$GraphMetadata);
    }

    private SessionRecordingV1$GraphMetadata() {
    }

    public static a d() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        str.getClass();
        this.className_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        str.getClass();
        this.incrementalPath_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$GraphMetadata();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ለ\u0000", new Object[]{"bitField0_", "className_", "incrementalPath_", "reliablePath_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$GraphMetadata> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$GraphMetadata.class) {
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
