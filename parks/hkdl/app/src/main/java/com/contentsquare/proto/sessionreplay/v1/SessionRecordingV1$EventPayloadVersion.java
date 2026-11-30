package com.contentsquare.proto.sessionreplay.v1;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$EventPayloadVersion extends GeneratedMessageLite<SessionRecordingV1$EventPayloadVersion, a> implements r0 {
    private static final SessionRecordingV1$EventPayloadVersion DEFAULT_INSTANCE;
    private static volatile y0<SessionRecordingV1$EventPayloadVersion> PARSER = null;
    public static final int SCHEMA_VERSION_FIELD_NUMBER = 1;
    private String schemaVersion_ = C4Constants.LogDomain.DEFAULT;

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$EventPayloadVersion, a> implements r0 {
        private a() {
            super(SessionRecordingV1$EventPayloadVersion.DEFAULT_INSTANCE);
        }
    }

    static {
        SessionRecordingV1$EventPayloadVersion sessionRecordingV1$EventPayloadVersion = new SessionRecordingV1$EventPayloadVersion();
        DEFAULT_INSTANCE = sessionRecordingV1$EventPayloadVersion;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$EventPayloadVersion.class, sessionRecordingV1$EventPayloadVersion);
    }

    private SessionRecordingV1$EventPayloadVersion() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$EventPayloadVersion();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"schemaVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$EventPayloadVersion> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$EventPayloadVersion.class) {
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
