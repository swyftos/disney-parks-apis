package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$PostMobileTrackRequest extends GeneratedMessageLite<TrackProtos$PostMobileTrackRequest, a> implements r0 {
    private static final TrackProtos$PostMobileTrackRequest DEFAULT_INSTANCE;
    public static final int MESSAGE_BATCH_FIELD_NUMBER = 1;
    private static volatile y0<TrackProtos$PostMobileTrackRequest> PARSER;
    private int bitField0_;
    private TrackProtos$MessageBatch messageBatch_;

    public static final class a extends GeneratedMessageLite.a<TrackProtos$PostMobileTrackRequest, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$PostMobileTrackRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$PostMobileTrackRequest trackProtos$PostMobileTrackRequest = new TrackProtos$PostMobileTrackRequest();
        DEFAULT_INSTANCE = trackProtos$PostMobileTrackRequest;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$PostMobileTrackRequest.class, trackProtos$PostMobileTrackRequest);
    }

    private TrackProtos$PostMobileTrackRequest() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$PostMobileTrackRequest();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "messageBatch_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$PostMobileTrackRequest> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$PostMobileTrackRequest.class) {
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
