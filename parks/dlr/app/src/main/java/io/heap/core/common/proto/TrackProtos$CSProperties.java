package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class TrackProtos$CSProperties extends GeneratedMessageLite<TrackProtos$CSProperties, a> implements l1 {
    public static final int CSPID_FIELD_NUMBER = 1;
    public static final int CSPVID_FIELD_NUMBER = 2;
    public static final int CSSN_FIELD_NUMBER = 3;
    public static final int CSTS_FIELD_NUMBER = 4;
    public static final int CSUU_FIELD_NUMBER = 5;
    private static final TrackProtos$CSProperties DEFAULT_INSTANCE;
    private static volatile y1<TrackProtos$CSProperties> PARSER;
    private String cspid_ = Utils.Str.EMPTY_STRING;
    private String cspvid_ = Utils.Str.EMPTY_STRING;
    private String cssn_ = Utils.Str.EMPTY_STRING;
    private String csts_ = Utils.Str.EMPTY_STRING;
    private String csuu_ = Utils.Str.EMPTY_STRING;

    public static final class a extends GeneratedMessageLite.a<TrackProtos$CSProperties, a> implements l1 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$CSProperties.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$CSProperties trackProtos$CSProperties = new TrackProtos$CSProperties();
        DEFAULT_INSTANCE = trackProtos$CSProperties;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$CSProperties.class, trackProtos$CSProperties);
    }

    private TrackProtos$CSProperties() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$CSProperties();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"cspid_", "cspvid_", "cssn_", "csts_", "csuu_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<TrackProtos$CSProperties> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (TrackProtos$CSProperties.class) {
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
