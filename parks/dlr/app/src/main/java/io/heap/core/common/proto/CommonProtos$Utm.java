package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class CommonProtos$Utm extends GeneratedMessageLite<CommonProtos$Utm, a> implements l1 {
    public static final int CAMPAIGN_FIELD_NUMBER = 5;
    public static final int CONTENT_FIELD_NUMBER = 4;
    private static final CommonProtos$Utm DEFAULT_INSTANCE;
    public static final int MEDIUM_FIELD_NUMBER = 2;
    private static volatile y1<CommonProtos$Utm> PARSER = null;
    public static final int SOURCE_FIELD_NUMBER = 1;
    public static final int TERM_FIELD_NUMBER = 3;
    private String source_ = Utils.Str.EMPTY_STRING;
    private String medium_ = Utils.Str.EMPTY_STRING;
    private String term_ = Utils.Str.EMPTY_STRING;
    private String content_ = Utils.Str.EMPTY_STRING;
    private String campaign_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<CommonProtos$Utm, a> implements l1 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$Utm.DEFAULT_INSTANCE);
        }
    }

    static {
        CommonProtos$Utm commonProtos$Utm = new CommonProtos$Utm();
        DEFAULT_INSTANCE = commonProtos$Utm;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$Utm.class, commonProtos$Utm);
    }

    private CommonProtos$Utm() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$Utm();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"source_", "medium_", "term_", "content_", "campaign_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<CommonProtos$Utm> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (CommonProtos$Utm.class) {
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
