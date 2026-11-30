package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$AssetHashes extends GeneratedMessageLite<SessionRecordingV1$AssetHashes, a> implements r0 {
    public static final int ASSET_HASHES_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$AssetHashes DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$AssetHashes> PARSER;
    private com.google.protobuf.z.i<SessionRecordingV1$AssetHash> assetHashes_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$AssetHashes, a> implements r0 {
        public a t(Iterable<? extends SessionRecordingV1$AssetHash> iterable) {
            k();
            ((SessionRecordingV1$AssetHashes) ((GeneratedMessageLite.a) this).b).c(iterable);
            return this;
        }

        public List<SessionRecordingV1$AssetHash> u() {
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
        com.google.protobuf.a.addAll(iterable, this.assetHashes_);
    }

    private void d() {
        com.google.protobuf.z.i<SessionRecordingV1$AssetHash> iVar = this.assetHashes_;
        if (iVar.l()) {
            return;
        }
        this.assetHashes_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    public static a g() {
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
                y0<SessionRecordingV1$AssetHashes> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$AssetHashes.class) {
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

    public List<SessionRecordingV1$AssetHash> e() {
        return this.assetHashes_;
    }
}
