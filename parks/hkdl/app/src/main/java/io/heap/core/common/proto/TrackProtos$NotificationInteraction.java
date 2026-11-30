package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$NotificationInteraction extends GeneratedMessageLite<TrackProtos$NotificationInteraction, a> implements r0 {
    public static final int ACTION_FIELD_NUMBER = 4;
    public static final int BODY_TEXT_FIELD_NUMBER = 3;
    public static final int CATEGORY_FIELD_NUMBER = 5;
    public static final int COMPONENT_OR_CLASS_NAME_FIELD_NUMBER = 6;
    private static final TrackProtos$NotificationInteraction DEFAULT_INSTANCE;
    private static volatile y0<TrackProtos$NotificationInteraction> PARSER = null;
    public static final int SOURCE_FIELD_NUMBER = 1;
    public static final int TITLE_TEXT_FIELD_NUMBER = 2;
    private int bitField0_;
    private int source_;
    private String titleText_ = "";
    private String bodyText_ = "";
    private String action_ = "";
    private String category_ = "";
    private String componentOrClassName_ = "";

    public static final class a extends GeneratedMessageLite.a<TrackProtos$NotificationInteraction, a> implements r0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        private a() {
            super(TrackProtos$NotificationInteraction.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$NotificationInteraction trackProtos$NotificationInteraction = new TrackProtos$NotificationInteraction();
        DEFAULT_INSTANCE = trackProtos$NotificationInteraction;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$NotificationInteraction.class, trackProtos$NotificationInteraction);
    }

    private TrackProtos$NotificationInteraction() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$NotificationInteraction();
            case 2:
                return new a(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0002ለ\u0000\u0003ለ\u0001\u0004ለ\u0002\u0005ለ\u0003\u0006ለ\u0004", new Object[]{"bitField0_", "source_", "titleText_", "bodyText_", "action_", "category_", "componentOrClassName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$NotificationInteraction> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$NotificationInteraction.class) {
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
