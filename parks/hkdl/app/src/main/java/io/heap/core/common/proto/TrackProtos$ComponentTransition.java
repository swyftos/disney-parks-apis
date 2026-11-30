package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;
import com.google.protobuf.z;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$ComponentTransition extends GeneratedMessageLite<TrackProtos$ComponentTransition, a> implements r0 {
    private static final TrackProtos$ComponentTransition DEFAULT_INSTANCE;
    public static final int INVISIBLE_TO_VISIBLE_FIELD_NUMBER = 1;
    private static volatile y0<TrackProtos$ComponentTransition> PARSER = null;
    public static final int VISIBLE_TO_INVISIBLE_FIELD_NUMBER = 2;
    private z.i<TrackProtos$ElementNode> invisibleToVisible_ = GeneratedMessageLite.emptyProtobufList();
    private z.i<TrackProtos$ElementNode> visibleToInvisible_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<TrackProtos$ComponentTransition, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$ComponentTransition.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$ComponentTransition trackProtos$ComponentTransition = new TrackProtos$ComponentTransition();
        DEFAULT_INSTANCE = trackProtos$ComponentTransition;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$ComponentTransition.class, trackProtos$ComponentTransition);
    }

    private TrackProtos$ComponentTransition() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$ComponentTransition();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"invisibleToVisible_", TrackProtos$ElementNode.class, "visibleToInvisible_", TrackProtos$ElementNode.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$ComponentTransition> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$ComponentTransition.class) {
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
