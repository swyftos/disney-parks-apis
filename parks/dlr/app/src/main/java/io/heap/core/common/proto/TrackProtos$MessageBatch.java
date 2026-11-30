package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class TrackProtos$MessageBatch extends GeneratedMessageLite<TrackProtos$MessageBatch, a> implements l1 {
    private static final TrackProtos$MessageBatch DEFAULT_INSTANCE;
    public static final int EVENTS_FIELD_NUMBER = 1;
    public static final int IP_OVERRIDE_FIELD_NUMBER = 2;
    private static volatile y1<TrackProtos$MessageBatch> PARSER = null;
    public static final int TIME_OVERRIDE_FIELD_NUMBER = 3;
    private m0.j<TrackProtos$Message> events_ = GeneratedMessageLite.emptyProtobufList();
    private String ipOverride_ = Utils.Str.EMPTY_STRING;
    private boolean timeOverride_;

    public static final class a extends GeneratedMessageLite.a<TrackProtos$MessageBatch, a> implements l1 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$MessageBatch.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$MessageBatch trackProtos$MessageBatch = new TrackProtos$MessageBatch();
        DEFAULT_INSTANCE = trackProtos$MessageBatch;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$MessageBatch.class, trackProtos$MessageBatch);
    }

    private TrackProtos$MessageBatch() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$MessageBatch();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002Ȉ\u0003\u0007", new Object[]{"events_", TrackProtos$Message.class, "ipOverride_", "timeOverride_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<TrackProtos$MessageBatch> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (TrackProtos$MessageBatch.class) {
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
