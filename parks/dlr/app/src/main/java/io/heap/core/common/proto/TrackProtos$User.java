package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.b1;
import com.google.protobuf.e3;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.google.protobuf.z0;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class TrackProtos$User extends GeneratedMessageLite<TrackProtos$User, a> implements l1 {
    private static final TrackProtos$User DEFAULT_INSTANCE;
    public static final int IDENTITY_FIELD_NUMBER = 2;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int INITIAL_PAGEVIEW_INFO_FIELD_NUMBER = 6;
    public static final int INITIAL_REFERRER_FIELD_NUMBER = 3;
    public static final int INITIAL_SEARCH_KEYWORD_FIELD_NUMBER = 4;
    public static final int INITIAL_UTM_FIELD_NUMBER = 5;
    private static volatile y1<TrackProtos$User> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 7;
    private int bitField0_;
    private CommonProtos$PageviewInfo initialPageviewInfo_;
    private CommonProtos$Utm initialUtm_;
    private b1<String, CommonProtos$Value> properties_ = b1.i();
    private String id_ = Utils.Str.EMPTY_STRING;
    private String identity_ = Utils.Str.EMPTY_STRING;
    private String initialReferrer_ = Utils.Str.EMPTY_STRING;
    private String initialSearchKeyword_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<TrackProtos$User, a> implements l1 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$User.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final z0<String, CommonProtos$Value> a = z0.d(e3.b.STRING, Utils.Str.EMPTY_STRING, e3.b.MESSAGE, CommonProtos$Value.b());
    }

    static {
        TrackProtos$User trackProtos$User = new TrackProtos$User();
        DEFAULT_INSTANCE = trackProtos$User;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$User.class, trackProtos$User);
    }

    private TrackProtos$User() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$User();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ለ\u0000\u0004ለ\u0001\u0005ဉ\u0002\u0006ဉ\u0003\u00072", new Object[]{"bitField0_", "id_", "identity_", "initialReferrer_", "initialSearchKeyword_", "initialUtm_", "initialPageviewInfo_", "properties_", b.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<TrackProtos$User> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (TrackProtos$User.class) {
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
