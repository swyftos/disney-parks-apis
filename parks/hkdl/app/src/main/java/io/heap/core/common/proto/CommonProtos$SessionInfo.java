package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Timestamp;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CommonProtos$SessionInfo extends GeneratedMessageLite<CommonProtos$SessionInfo, a> implements r0 {
    private static final CommonProtos$SessionInfo DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int INITIAL_PAGEVIEW_INFO_FIELD_NUMBER = 6;
    private static volatile y0<CommonProtos$SessionInfo> PARSER = null;
    public static final int REFERRER_FIELD_NUMBER = 3;
    public static final int SEARCH_KEYWORD_FIELD_NUMBER = 4;
    public static final int TIME_FIELD_NUMBER = 2;
    public static final int UTM_FIELD_NUMBER = 5;
    private int bitField0_;
    private CommonProtos$PageviewInfo initialPageviewInfo_;
    private Timestamp time_;
    private CommonProtos$Utm utm_;
    private String id_ = "";
    private String referrer_ = "";
    private String searchKeyword_ = "";

    public static final class a extends GeneratedMessageLite.a<CommonProtos$SessionInfo, a> implements r0 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$SessionInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        CommonProtos$SessionInfo commonProtos$SessionInfo = new CommonProtos$SessionInfo();
        DEFAULT_INSTANCE = commonProtos$SessionInfo;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$SessionInfo.class, commonProtos$SessionInfo);
    }

    private CommonProtos$SessionInfo() {
    }

    public static CommonProtos$SessionInfo b() {
        return DEFAULT_INSTANCE;
    }

    public String c() {
        return this.id_;
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$SessionInfo();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ለ\u0001\u0004ለ\u0002\u0005ဉ\u0003\u0006ဉ\u0004", new Object[]{"bitField0_", "id_", "time_", "referrer_", "searchKeyword_", "utm_", "initialPageviewInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<CommonProtos$SessionInfo> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (CommonProtos$SessionInfo.class) {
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
