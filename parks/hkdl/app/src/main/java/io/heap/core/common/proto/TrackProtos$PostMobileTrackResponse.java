package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$PostMobileTrackResponse extends GeneratedMessageLite<TrackProtos$PostMobileTrackResponse, a> implements r0 {
    private static final TrackProtos$PostMobileTrackResponse DEFAULT_INSTANCE;
    private static volatile y0<TrackProtos$PostMobileTrackResponse> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 1;
    private String status_ = "";

    public static final class a extends GeneratedMessageLite.a<TrackProtos$PostMobileTrackResponse, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$PostMobileTrackResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$PostMobileTrackResponse trackProtos$PostMobileTrackResponse = new TrackProtos$PostMobileTrackResponse();
        DEFAULT_INSTANCE = trackProtos$PostMobileTrackResponse;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$PostMobileTrackResponse.class, trackProtos$PostMobileTrackResponse);
    }

    private TrackProtos$PostMobileTrackResponse() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$PostMobileTrackResponse();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"status_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$PostMobileTrackResponse> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$PostMobileTrackResponse.class) {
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
