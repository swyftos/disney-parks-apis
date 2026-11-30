package com.contentsquare.proto.mobilestacktrace.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.h;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class MobileStacktrace$CrashWrapped extends GeneratedMessageLite<MobileStacktrace$CrashWrapped, a> implements r0 {
    public static final int CRASH_FIELD_NUMBER = 2;
    public static final int CS_LOG_REQUEST_FIELD_NUMBER = 3;
    private static final MobileStacktrace$CrashWrapped DEFAULT_INSTANCE;
    private static volatile y0<MobileStacktrace$CrashWrapped> PARSER = null;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    private h crash_ = h.b;
    private boolean csLogRequest_;
    private long timestamp_;

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$CrashWrapped, a> implements r0 {
        private a() {
            super(MobileStacktrace$CrashWrapped.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$CrashWrapped mobileStacktrace$CrashWrapped = new MobileStacktrace$CrashWrapped();
        DEFAULT_INSTANCE = mobileStacktrace$CrashWrapped;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$CrashWrapped.class, mobileStacktrace$CrashWrapped);
    }

    private MobileStacktrace$CrashWrapped() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$CrashWrapped();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0003\u0002\n\u0003\u0007", new Object[]{"timestamp_", "crash_", "csLogRequest_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<MobileStacktrace$CrashWrapped> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (MobileStacktrace$CrashWrapped.class) {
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
