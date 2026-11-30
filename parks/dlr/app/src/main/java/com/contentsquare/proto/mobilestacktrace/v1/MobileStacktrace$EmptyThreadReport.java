package com.contentsquare.proto.mobilestacktrace.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class MobileStacktrace$EmptyThreadReport extends GeneratedMessageLite<MobileStacktrace$EmptyThreadReport, a> implements l1 {
    private static final MobileStacktrace$EmptyThreadReport DEFAULT_INSTANCE;
    private static volatile y1<MobileStacktrace$EmptyThreadReport> PARSER;

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$EmptyThreadReport, a> implements l1 {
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
                y1<MobileStacktrace$EmptyThreadReport> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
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
