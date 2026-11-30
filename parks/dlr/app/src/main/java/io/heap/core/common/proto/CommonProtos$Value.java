package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class CommonProtos$Value extends GeneratedMessageLite<CommonProtos$Value, a> implements l1 {
    private static final CommonProtos$Value DEFAULT_INSTANCE;
    private static volatile y1<CommonProtos$Value> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 1;
    private String string_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<CommonProtos$Value, a> implements l1 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$Value.DEFAULT_INSTANCE);
        }
    }

    static {
        CommonProtos$Value commonProtos$Value = new CommonProtos$Value();
        DEFAULT_INSTANCE = commonProtos$Value;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$Value.class, commonProtos$Value);
    }

    private CommonProtos$Value() {
    }

    public static CommonProtos$Value b() {
        return DEFAULT_INSTANCE;
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$Value();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"string_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<CommonProtos$Value> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (CommonProtos$Value.class) {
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
