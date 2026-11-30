package io.heap.core.common.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;
import com.google.protobuf.z;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class TrackProtos$Event extends GeneratedMessageLite<TrackProtos$Event, b> implements r0 {
    public static final int APP_VISIBILITY_STATE_FIELD_NUMBER = 20;
    public static final int COMPONENT_TRANSITION_FIELD_NUMBER = 4;
    public static final int CUSTOM_FIELD_NUMBER = 1;
    private static final TrackProtos$Event DEFAULT_INSTANCE;
    public static final int INTERACTION_FIELD_NUMBER = 2;
    public static final int NOTIFICATION_INTERACTION_FIELD_NUMBER = 5;
    private static volatile y0<TrackProtos$Event> PARSER = null;
    public static final int VERSION_CHANGE_FIELD_NUMBER = 3;
    private int appVisibilityState_;
    private int bitField0_;
    private int kindCase_ = 0;
    private Object kind_;

    public static final class Custom extends GeneratedMessageLite<Custom, a> implements r0 {
        private static final Custom DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        private static volatile y0<Custom> PARSER = null;
        public static final int PROPERTIES_FIELD_NUMBER = 2;
        public static final int SOURCE_PROPERTIES_FIELD_NUMBER = 3;
        private k0<String, CommonProtos$Value> properties_ = k0.h();
        private k0<String, CommonProtos$Value> sourceProperties_ = k0.h();
        private String name_ = "";

        public static final class a extends GeneratedMessageLite.a<Custom, a> implements r0 {
            /* synthetic */ a(e eVar) {
                this();
            }

            private a() {
                super(Custom.DEFAULT_INSTANCE);
            }
        }

        private static final class b {
            static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
        }

        private static final class c {
            static final j0<String, CommonProtos$Value> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, CommonProtos$Value.b());
        }

        static {
            Custom custom = new Custom();
            DEFAULT_INSTANCE = custom;
            GeneratedMessageLite.registerDefaultInstance(Custom.class, custom);
        }

        private Custom() {
        }

        protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            e eVar2 = null;
            switch (i) {
                case 1:
                    return new Custom();
                case 2:
                    return new a(eVar2);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0002\u0000\u0000\u0001Ȉ\u00022\u00032", new Object[]{"name_", "properties_", b.a, "sourceProperties_", c.a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Custom> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Custom.class) {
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

    public enum a implements z.c {
        APP_VISIBILITY_UNKNOWN_UNSPECIFIED(0),
        APP_VISIBILITY_BACKGROUNDED(1),
        APP_VISIBILITY_FOREGROUNDED(2),
        UNRECOGNIZED(-1);

        public static final int APP_VISIBILITY_BACKGROUNDED_VALUE = 1;
        public static final int APP_VISIBILITY_FOREGROUNDED_VALUE = 2;
        public static final int APP_VISIBILITY_UNKNOWN_UNSPECIFIED_VALUE = 0;
        private static final z.d<a> internalValueMap = new C0035a();
        private final int value;

        /* JADX INFO: renamed from: io.heap.core.common.proto.TrackProtos$Event$a$a, reason: collision with other inner class name */
        class C0035a implements z.d<a> {
            C0035a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a findValueByNumber(int i) {
                return a.forNumber(i);
            }
        }

        private static final class b implements z.e {
            static final z.e a = new b();

            private b() {
            }

            public boolean a(int i) {
                return a.forNumber(i) != null;
            }
        }

        a(int i) {
            this.value = i;
        }

        public static a forNumber(int i) {
            if (i == 0) {
                return APP_VISIBILITY_UNKNOWN_UNSPECIFIED;
            }
            if (i == 1) {
                return APP_VISIBILITY_BACKGROUNDED;
            }
            if (i != 2) {
                return null;
            }
            return APP_VISIBILITY_FOREGROUNDED;
        }

        public static z.d<a> internalGetValueMap() {
            return internalValueMap;
        }

        public static z.e internalGetVerifier() {
            return b.a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static a valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class b extends GeneratedMessageLite.a<TrackProtos$Event, b> implements r0 {
        /* synthetic */ b(e eVar) {
            this();
        }

        private b() {
            super(TrackProtos$Event.DEFAULT_INSTANCE);
        }
    }

    static {
        TrackProtos$Event trackProtos$Event = new TrackProtos$Event();
        DEFAULT_INSTANCE = trackProtos$Event;
        GeneratedMessageLite.registerDefaultInstance(TrackProtos$Event.class, trackProtos$Event);
    }

    private TrackProtos$Event() {
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        e eVar2 = null;
        switch (i) {
            case 1:
                return new TrackProtos$Event();
            case 2:
                return new b(eVar2);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0014\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0014ဌ\u0000", new Object[]{"kind_", "kindCase_", "bitField0_", Custom.class, TrackProtos$Interaction.class, TrackProtos$VersionChange.class, TrackProtos$ComponentTransition.class, TrackProtos$NotificationInteraction.class, "appVisibilityState_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<TrackProtos$Event> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (TrackProtos$Event.class) {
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
