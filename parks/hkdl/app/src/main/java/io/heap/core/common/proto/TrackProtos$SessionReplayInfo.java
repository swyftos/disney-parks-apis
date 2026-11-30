package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Timestamp;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$SessionReplayInfo extends GeneratedMessageLite<TrackProtos$SessionReplayInfo, a> implements r0 {
    private static final TrackProtos$SessionReplayInfo DEFAULT_INSTANCE;
    private static volatile y0<TrackProtos$SessionReplayInfo> PARSER = null;
    public static final int PLATFORM_FIELD_NUMBER = 1;
    public static final int TIME_FIELD_NUMBER = 2;
    public static final int URL_METADATA_FIELD_NUMBER = 3;
    private int bitField0_;
    private int platform_;
    private Timestamp time_;
    private k0<String, CommonProtos$Value> urlMetadata_ = k0.h();

    public static final class a extends GeneratedMessageLite.a<TrackProtos$SessionReplayInfo, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$SessionReplayInfo.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
    }

    static {
        TrackProtos$SessionReplayInfo trackProtos$SessionReplayInfo = new TrackProtos$SessionReplayInfo();
        DEFAULT_INSTANCE = trackProtos$SessionReplayInfo;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$SessionReplayInfo.class, trackProtos$SessionReplayInfo);
    }

    private TrackProtos$SessionReplayInfo() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$SessionReplayInfo();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0001\u0000\u0000\u0001\f\u0002ဉ\u0000\u00032", new Object[]{"bitField0_", "platform_", "time_", "urlMetadata_", b.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$SessionReplayInfo> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$SessionReplayInfo.class) {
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
