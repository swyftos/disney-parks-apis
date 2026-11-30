package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class CommonProtos$UserAgentClientHintsInfo extends GeneratedMessageLite<CommonProtos$UserAgentClientHintsInfo, a> implements r0 {
    public static final int BROWSER_VERSION_FIELD_NUMBER = 2;
    private static final CommonProtos$UserAgentClientHintsInfo DEFAULT_INSTANCE;
    public static final int MODEL_FIELD_NUMBER = 3;
    private static volatile y0<CommonProtos$UserAgentClientHintsInfo> PARSER = null;
    public static final int PLATFORM_VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private String platformVersion_ = "";
    private String browserVersion_ = "";
    private String model_ = "";

    public static final class a extends GeneratedMessageLite.a<CommonProtos$UserAgentClientHintsInfo, a> implements r0 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$UserAgentClientHintsInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        CommonProtos$UserAgentClientHintsInfo commonProtos$UserAgentClientHintsInfo = new CommonProtos$UserAgentClientHintsInfo();
        DEFAULT_INSTANCE = commonProtos$UserAgentClientHintsInfo;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$UserAgentClientHintsInfo.class, commonProtos$UserAgentClientHintsInfo);
    }

    private CommonProtos$UserAgentClientHintsInfo() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$UserAgentClientHintsInfo();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ለ\u0000", new Object[]{"bitField0_", "platformVersion_", "browserVersion_", "model_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<CommonProtos$UserAgentClientHintsInfo> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (CommonProtos$UserAgentClientHintsInfo.class) {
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
