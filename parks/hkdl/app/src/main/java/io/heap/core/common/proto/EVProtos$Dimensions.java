package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class EVProtos$Dimensions extends GeneratedMessageLite<EVProtos$Dimensions, a> implements r0 {
    private static final EVProtos$Dimensions DEFAULT_INSTANCE;
    public static final int HEIGHT_FIELD_NUMBER = 2;
    private static volatile y0<EVProtos$Dimensions> PARSER = null;
    public static final int WIDTH_FIELD_NUMBER = 1;
    private int height_;
    private int width_;

    public static final class a extends GeneratedMessageLite.a<EVProtos$Dimensions, a> implements r0 {
        /* synthetic */ a(b bVar) {
            this();
        }

        private a() {
            super(EVProtos$Dimensions.DEFAULT_INSTANCE);
        }
    }

    static {
        EVProtos$Dimensions eVProtos$Dimensions = new EVProtos$Dimensions();
        DEFAULT_INSTANCE = eVProtos$Dimensions;
        GeneratedMessageLite.registerDefaultInstance(EVProtos$Dimensions.class, eVProtos$Dimensions);
    }

    private EVProtos$Dimensions() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = b.a[eVar.ordinal()];
        b bVar2 = null;
        switch (i) {
            case 1:
                return new EVProtos$Dimensions();
            case 2:
                return new a(bVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"width_", "height_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<EVProtos$Dimensions> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (EVProtos$Dimensions.class) {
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
