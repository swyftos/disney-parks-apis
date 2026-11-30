package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class EVProtos$BoundingBox extends GeneratedMessageLite<EVProtos$BoundingBox, a> implements r0 {
    private static final EVProtos$BoundingBox DEFAULT_INSTANCE;
    private static volatile y0<EVProtos$BoundingBox> PARSER = null;
    public static final int POSITION_FIELD_NUMBER = 1;
    public static final int SIZE_FIELD_NUMBER = 2;
    private int bitField0_;
    private EVProtos$Point position_;
    private EVProtos$Dimensions size_;

    public static final class a extends GeneratedMessageLite.a<EVProtos$BoundingBox, a> implements r0 {
        /* synthetic */ a(b bVar) {
            this();
        }

        private a() {
            super(EVProtos$BoundingBox.DEFAULT_INSTANCE);
        }
    }

    static {
        EVProtos$BoundingBox eVProtos$BoundingBox = new EVProtos$BoundingBox();
        DEFAULT_INSTANCE = eVProtos$BoundingBox;
        GeneratedMessageLite.registerDefaultInstance(EVProtos$BoundingBox.class, eVProtos$BoundingBox);
    }

    private EVProtos$BoundingBox() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = b.a[eVar.ordinal()];
        b bVar2 = null;
        switch (i) {
            case 1:
                return new EVProtos$BoundingBox();
            case 2:
                return new a(bVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "position_", "size_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<EVProtos$BoundingBox> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (EVProtos$BoundingBox.class) {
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
