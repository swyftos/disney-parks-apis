package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class EVProtos$Point extends GeneratedMessageLite<EVProtos$Point, a> implements l1 {
    private static final EVProtos$Point DEFAULT_INSTANCE;
    private static volatile y1<EVProtos$Point> PARSER = null;
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private int x_;
    private int y_;

    public static final class a extends GeneratedMessageLite.a<EVProtos$Point, a> implements l1 {
        /* synthetic */ a(b bVar) {
            this();
        }

        private a() {
            super(EVProtos$Point.DEFAULT_INSTANCE);
        }
    }

    static {
        EVProtos$Point eVProtos$Point = new EVProtos$Point();
        DEFAULT_INSTANCE = eVProtos$Point;
        GeneratedMessageLite.registerDefaultInstance(EVProtos$Point.class, eVProtos$Point);
    }

    private EVProtos$Point() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = b.a[eVar.ordinal()];
        b bVar2 = null;
        switch (i) {
            case 1:
                return new EVProtos$Point();
            case 2:
                return new a(bVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004", new Object[]{"x_", "y_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<EVProtos$Point> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (EVProtos$Point.class) {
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
