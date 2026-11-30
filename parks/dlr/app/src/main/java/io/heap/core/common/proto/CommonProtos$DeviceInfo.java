package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class CommonProtos$DeviceInfo extends GeneratedMessageLite<CommonProtos$DeviceInfo, a> implements l1 {
    public static final int ADVERTISER_ID_FIELD_NUMBER = 7;
    public static final int CARRIER_FIELD_NUMBER = 5;
    private static final CommonProtos$DeviceInfo DEFAULT_INSTANCE;
    public static final int MODEL_FIELD_NUMBER = 1;
    private static volatile y1<CommonProtos$DeviceInfo> PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 4;
    public static final int UACH_FIELD_NUMBER = 13;
    public static final int USER_AGENT_FIELD_NUMBER = 3;
    public static final int VENDOR_ID_FIELD_NUMBER = 6;
    private int bitField0_;
    private int type_;
    private CommonProtos$UserAgentClientHintsInfo uach_;
    private String model_ = Utils.Str.EMPTY_STRING;
    private String platform_ = Utils.Str.EMPTY_STRING;
    private String userAgent_ = Utils.Str.EMPTY_STRING;
    private String carrier_ = Utils.Str.EMPTY_STRING;
    private String vendorId_ = Utils.Str.EMPTY_STRING;
    private String advertiserId_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<CommonProtos$DeviceInfo, a> implements l1 {
        /* synthetic */ a(io.heap.core.common.proto.a aVar) {
            this();
        }

        private a() {
            super(CommonProtos$DeviceInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        CommonProtos$DeviceInfo commonProtos$DeviceInfo = new CommonProtos$DeviceInfo();
        DEFAULT_INSTANCE = commonProtos$DeviceInfo;
        GeneratedMessageLite.registerDefaultInstance(CommonProtos$DeviceInfo.class, commonProtos$DeviceInfo);
    }

    private CommonProtos$DeviceInfo() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = io.heap.core.common.proto.a.a[eVar.ordinal()];
        io.heap.core.common.proto.a aVar = null;
        switch (i) {
            case 1:
                return new CommonProtos$DeviceInfo();
            case 2:
                return new a(aVar);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\r\b\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ለ\u0000\u0004\f\u0005ለ\u0001\u0006ለ\u0002\u0007ለ\u0003\rဉ\u0004", new Object[]{"bitField0_", "model_", "platform_", "userAgent_", "type_", "carrier_", "vendorId_", "advertiserId_", "uach_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<CommonProtos$DeviceInfo> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (CommonProtos$DeviceInfo.class) {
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
