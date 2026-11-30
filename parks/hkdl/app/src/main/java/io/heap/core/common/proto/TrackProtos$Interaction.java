package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;
import com.google.protobuf.z;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$Interaction extends GeneratedMessageLite<TrackProtos$Interaction, a> implements r0 {
    public static final int BUILTIN_FIELD_NUMBER = 3;
    public static final int CALLBACK_NAME_FIELD_NUMBER = 1;
    public static final int CUSTOM_FIELD_NUMBER = 2;
    private static final TrackProtos$Interaction DEFAULT_INSTANCE;
    public static final int HIERARCHY_FIELD_NUMBER = 4;
    public static final int NODES_FIELD_NUMBER = 5;
    private static volatile y0<TrackProtos$Interaction> PARSER = null;
    public static final int SOURCE_PROPERTIES_FIELD_NUMBER = 6;
    private int bitField0_;
    private Object kind_;
    private int kindCase_ = 0;
    private k0<String, CommonProtos$Value> sourceProperties_ = k0.h();
    private String callbackName_ = "";
    private String hierarchy_ = "";
    private z.i<TrackProtos$ElementNode> nodes_ = GeneratedMessageLite.emptyProtobufList();

    public static final class a extends GeneratedMessageLite.a<TrackProtos$Interaction, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$Interaction.DEFAULT_INSTANCE);
        }
    }

    private static final class b {
        static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
    }

    static {
        TrackProtos$Interaction trackProtos$Interaction = new TrackProtos$Interaction();
        DEFAULT_INSTANCE = trackProtos$Interaction;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$Interaction.class, trackProtos$Interaction);
    }

    private TrackProtos$Interaction() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$Interaction();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0006\u0006\u0001\u0001\u0000\u0001ለ\u0000\u0002Ȼ\u0000\u0003?\u0000\u0004ለ\u0001\u0005\u001b\u00062", new Object[]{"kind_", "kindCase_", "bitField0_", "callbackName_", "hierarchy_", "nodes_", TrackProtos$ElementNode.class, "sourceProperties_", b.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$Interaction> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$Interaction.class) {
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
