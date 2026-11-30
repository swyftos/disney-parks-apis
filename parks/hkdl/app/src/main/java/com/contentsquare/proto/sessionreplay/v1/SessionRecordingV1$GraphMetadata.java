package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$GraphMetadata extends GeneratedMessageLite<SessionRecordingV1$GraphMetadata, a> implements r0 {
    public static final int CLASS_NAME_FIELD_NUMBER = 1;
    private static final SessionRecordingV1$GraphMetadata DEFAULT_INSTANCE;
    public static final int INCREMENTAL_PATH_FIELD_NUMBER = 2;
    private static volatile y0<SessionRecordingV1$GraphMetadata> PARSER = null;
    public static final int RELIABLE_PATH_FIELD_NUMBER = 3;
    private int bitField0_;
    private String className_ = C4Constants.LogDomain.DEFAULT;
    private String incrementalPath_ = C4Constants.LogDomain.DEFAULT;
    private String reliablePath_ = C4Constants.LogDomain.DEFAULT;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$GraphMetadata, a> implements r0 {
        public a t(String str) {
            k();
            ((SessionRecordingV1$GraphMetadata) ((GeneratedMessageLite.a) this).b).e(str);
            return this;
        }

        public a u(String str) {
            k();
            ((SessionRecordingV1$GraphMetadata) ((GeneratedMessageLite.a) this).b).g(str);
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
    public void g(String str) {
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
                y0<SessionRecordingV1$GraphMetadata> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$GraphMetadata.class) {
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
