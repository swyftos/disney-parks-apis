package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CommonProtos$ApplicationInfo extends GeneratedMessageLite<CommonProtos$ApplicationInfo, a> implements r0 {
    private static final CommonProtos$ApplicationInfo DEFAULT_INSTANCE;
    public static final int IDENTIFIER_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0<CommonProtos$ApplicationInfo> PARSER = null;
    public static final int VERSION_STRING_FIELD_NUMBER = 3;
    private int bitField0_;
    private String name_ = "";
    private String identifier_ = "";
    private String versionString_ = "";

    public static final class a extends GeneratedMessageLite.a<CommonProtos$ApplicationInfo, a> implements r0 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$ApplicationInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        CommonProtos$ApplicationInfo commonProtos$ApplicationInfo = new CommonProtos$ApplicationInfo();
        DEFAULT_INSTANCE = commonProtos$ApplicationInfo;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$ApplicationInfo.class, commonProtos$ApplicationInfo);
    }

    private CommonProtos$ApplicationInfo() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$ApplicationInfo();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002", new Object[]{"bitField0_", "name_", "identifier_", "versionString_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<CommonProtos$ApplicationInfo> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (CommonProtos$ApplicationInfo.class) {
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
