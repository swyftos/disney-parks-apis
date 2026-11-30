package com.contentsquare.proto.sessionreplay.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class SessionRecordingV1$AssetHash extends GeneratedMessageLite<SessionRecordingV1$AssetHash, a> implements l1 {
    public static final int ASSET_ID_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$AssetHash DEFAULT_INSTANCE;
    public static final int HASH_FIELD_NUMBER = 2;
    private static volatile y1<SessionRecordingV1$AssetHash> PARSER;
    private String assetId_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String hash_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$AssetHash, a> implements l1 {
        public a u(String str) {
            i();
            ((SessionRecordingV1$AssetHash) ((GeneratedMessageLite.a) this).b).e(str);
            return this;
        }

        public a v(String str) {
            i();
            ((SessionRecordingV1$AssetHash) ((GeneratedMessageLite.a) this).b).f(str);
            return this;
        }

        private a() {
            super(SessionRecordingV1$AssetHash.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$AssetHash sessionRecordingV1$AssetHash = new SessionRecordingV1$AssetHash();
        DEFAULT_INSTANCE = sessionRecordingV1$AssetHash;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$AssetHash.class, sessionRecordingV1$AssetHash);
    }

    private SessionRecordingV1$AssetHash() {
    }

    public static a d() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        str.getClass();
        this.assetId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        str.getClass();
        this.hash_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$AssetHash();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"assetId_", "hash_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$AssetHash> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$AssetHash.class) {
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
