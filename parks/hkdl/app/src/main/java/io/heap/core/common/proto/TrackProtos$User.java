package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$User extends GeneratedMessageLite<TrackProtos$User, a> implements r0 {
    private static final TrackProtos$User DEFAULT_INSTANCE;
    public static final int IDENTITY_FIELD_NUMBER = 2;
    public static final int ID_FIELD_NUMBER = 1;
    public static final int INITIAL_PAGEVIEW_INFO_FIELD_NUMBER = 6;
    public static final int INITIAL_REFERRER_FIELD_NUMBER = 3;
    public static final int INITIAL_SEARCH_KEYWORD_FIELD_NUMBER = 4;
    public static final int INITIAL_UTM_FIELD_NUMBER = 5;
    private static volatile y0<TrackProtos$User> PARSER = null;
    public static final int PROPERTIES_FIELD_NUMBER = 7;
    private int bitField0_;
    private CommonProtos$PageviewInfo initialPageviewInfo_;
    private CommonProtos$Utm initialUtm_;
    private k0<String, CommonProtos$Value> properties_ = k0.h();
    private String id_ = "";
    private String identity_ = "";
    private String initialReferrer_ = "";
    private String initialSearchKeyword_ = "";

    public static final class a extends GeneratedMessageLite.a<TrackProtos$User, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$User.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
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
                y0<TrackProtos$User> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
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
