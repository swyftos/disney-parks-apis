package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$AssetHashes extends GeneratedMessageLite<SessionRecordingV1$AssetHashes, a> implements l1 {
    public static final int ASSET_HASHES_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$AssetHashes DEFAULT_INSTANCE;
    private static volatile y1<SessionRecordingV1$AssetHashes> PARSER;
    private m0.j<SessionRecordingV1$AssetHash> assetHashes_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$AssetHashes, a> implements l1 {
        public a u(Iterable<? extends SessionRecordingV1$AssetHash> iterable) {
            i();
            ((SessionRecordingV1$AssetHashes) ((GeneratedMessageLite.a) this).b).c(iterable);
            return this;
        }

        public List<SessionRecordingV1$AssetHash> v() {
            return Collections.unmodifiableList(((SessionRecordingV1$AssetHashes) ((GeneratedMessageLite.a) this).b).e());
        }

        private a() {
            super(SessionRecordingV1$AssetHashes.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$AssetHashes sessionRecordingV1$AssetHashes = new SessionRecordingV1$AssetHashes();
        DEFAULT_INSTANCE = sessionRecordingV1$AssetHashes;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$AssetHashes.class, sessionRecordingV1$AssetHashes);
    }

    private SessionRecordingV1$AssetHashes() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Iterable<? extends SessionRecordingV1$AssetHash> iterable) {
        d();
        com.google.protobuf.b.addAll(iterable, this.assetHashes_);
    }

    private void d() {
        m0.j<SessionRecordingV1$AssetHash> jVar = this.assetHashes_;
        if (jVar.isModifiable()) {
            return;
        }
        this.assetHashes_ = GeneratedMessageLite.mutableCopy(jVar);
    }

    public static a f() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$AssetHashes();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"assetHashes_", SessionRecordingV1$AssetHash.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<SessionRecordingV1$AssetHashes> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$AssetHashes.class) {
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

    public List<SessionRecordingV1$AssetHash> e() {
        return this.assetHashes_;
    }
}
