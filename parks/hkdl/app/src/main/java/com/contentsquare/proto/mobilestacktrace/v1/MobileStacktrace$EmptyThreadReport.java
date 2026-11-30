package com.contentsquare.proto.mobilestacktrace.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class MobileStacktrace$EmptyThreadReport extends GeneratedMessageLite<MobileStacktrace$EmptyThreadReport, a> implements r0 {
    private static final MobileStacktrace$EmptyThreadReport DEFAULT_INSTANCE;
    private static volatile y0<MobileStacktrace$EmptyThreadReport> PARSER;

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$EmptyThreadReport, a> implements r0 {
        private a() {
            super(MobileStacktrace$EmptyThreadReport.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$EmptyThreadReport mobileStacktrace$EmptyThreadReport = new MobileStacktrace$EmptyThreadReport();
        DEFAULT_INSTANCE = mobileStacktrace$EmptyThreadReport;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$EmptyThreadReport.class, mobileStacktrace$EmptyThreadReport);
    }

    private MobileStacktrace$EmptyThreadReport() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$EmptyThreadReport();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<MobileStacktrace$EmptyThreadReport> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (MobileStacktrace$EmptyThreadReport.class) {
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
