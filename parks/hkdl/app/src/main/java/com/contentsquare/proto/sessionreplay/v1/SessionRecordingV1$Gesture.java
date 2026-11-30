package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$Gesture extends GeneratedMessageLite<SessionRecordingV1$Gesture, a> implements r0 {
    private static final SessionRecordingV1$Gesture DEFAULT_INSTANCE;
    public static final int DRAG_FIELD_NUMBER = 5;
    public static final int FLICK_FIELD_NUMBER = 6;
    public static final int LONG_PRESS_FIELD_NUMBER = 4;
    private static volatile y0<SessionRecordingV1$Gesture> PARSER = null;
    public static final int TAP_FIELD_NUMBER = 3;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 2;
    public static final int VIEW_ID_FIELD_NUMBER = 1;
    private int gestureCase_ = 0;
    private Object gesture_;
    private long unixTimestampMs_;
    private long viewId_;

    public static final class Drag extends GeneratedMessageLite<Drag, a> implements r0 {
        private static final Drag DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 1;
        private static volatile y0<Drag> PARSER;
        private int direction_;

        public static final class a extends GeneratedMessageLite.a<Drag, a> implements r0 {
            public a t(b bVar) {
                k();
                ((Drag) ((GeneratedMessageLite.a) this).b).d(bVar);
                return this;
            }

            private a() {
                super(Drag.DEFAULT_INSTANCE);
            }
        }

        static {
            Drag drag = new Drag();
            DEFAULT_INSTANCE = drag;
            GeneratedMessageLite.registerDefaultInstance(Drag.class, drag);
        }

        private Drag() {
        }

        public static a c() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(b bVar) {
            this.direction_ = bVar.getNumber();
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = x.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Drag();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"direction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Drag> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Drag.class) {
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

    public static final class Flick extends GeneratedMessageLite<Flick, a> implements r0 {
        private static final Flick DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 1;
        private static volatile y0<Flick> PARSER;
        private int direction_;

        public static final class a extends GeneratedMessageLite.a<Flick, a> implements r0 {
            public a t(b bVar) {
                k();
                ((Flick) ((GeneratedMessageLite.a) this).b).d(bVar);
                return this;
            }

            private a() {
                super(Flick.DEFAULT_INSTANCE);
            }
        }

        static {
            Flick flick = new Flick();
            DEFAULT_INSTANCE = flick;
            GeneratedMessageLite.registerDefaultInstance(Flick.class, flick);
        }

        private Flick() {
        }

        public static a c() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(b bVar) {
            this.direction_ = bVar.getNumber();
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = x.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Flick();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"direction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Flick> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Flick.class) {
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

    public static final class LongPress extends GeneratedMessageLite<LongPress, a> implements r0 {
        private static final LongPress DEFAULT_INSTANCE;
        private static volatile y0<LongPress> PARSER;

        public static final class a extends GeneratedMessageLite.a<LongPress, a> implements r0 {
            private a() {
                super(LongPress.DEFAULT_INSTANCE);
            }
        }

        static {
            LongPress longPress = new LongPress();
            DEFAULT_INSTANCE = longPress;
            GeneratedMessageLite.registerDefaultInstance(LongPress.class, longPress);
        }

        private LongPress() {
        }

        public static a b() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = x.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new LongPress();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<LongPress> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (LongPress.class) {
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

    public static final class Tap extends GeneratedMessageLite<Tap, a> implements r0 {
        private static final Tap DEFAULT_INSTANCE;
        private static volatile y0<Tap> PARSER = null;
        public static final int X_FIELD_NUMBER = 1;
        public static final int Y_FIELD_NUMBER = 2;
        private int x_;
        private int y_;

        public static final class a extends GeneratedMessageLite.a<Tap, a> implements r0 {
            public a t(int i) {
                k();
                ((Tap) ((GeneratedMessageLite.a) this).b).e(i);
                return this;
            }

            public a u(int i) {
                k();
                ((Tap) ((GeneratedMessageLite.a) this).b).g(i);
                return this;
            }

            private a() {
                super(Tap.DEFAULT_INSTANCE);
            }
        }

        static {
            Tap tap = new Tap();
            DEFAULT_INSTANCE = tap;
            GeneratedMessageLite.registerDefaultInstance(Tap.class, tap);
        }

        private Tap() {
        }

        public static a d() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(int i) {
            this.x_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i) {
            this.y_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = x.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Tap();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000f\u0002\u000f", new Object[]{"x_", "y_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Tap> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Tap.class) {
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

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$Gesture, a> implements r0 {
        public a t(Drag drag) {
            k();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).j(drag);
            return this;
        }

        public a u(Flick flick) {
            k();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).k(flick);
            return this;
        }

        public a v(LongPress longPress) {
            k();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).l(longPress);
            return this;
        }

        public a w(Tap tap) {
            k();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).m(tap);
            return this;
        }

        public a x(long j) {
            k();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).n(j);
            return this;
        }

        public a y(long j) {
            k();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).o(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$Gesture.DEFAULT_INSTANCE);
        }
    }

    public enum b implements com.google.protobuf.z.c {
        DIRECTION_UNSPECIFIED(0),
        DIRECTION_UP(1),
        DIRECTION_DOWN(2),
        DIRECTION_LEFT(3),
        DIRECTION_RIGHT(4),
        UNRECOGNIZED(-1);

        public static final int DIRECTION_DOWN_VALUE = 2;
        public static final int DIRECTION_LEFT_VALUE = 3;
        public static final int DIRECTION_RIGHT_VALUE = 4;
        public static final int DIRECTION_UNSPECIFIED_VALUE = 0;
        public static final int DIRECTION_UP_VALUE = 1;
        private static final com.google.protobuf.z.d<b> internalValueMap = new a();
        private final int value;

        public class a implements com.google.protobuf.z.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Gesture$b$b, reason: collision with other inner class name */
        public static final class C0006b implements com.google.protobuf.z.e {
            static final com.google.protobuf.z.e a = new C0006b();

            private C0006b() {
            }

            public boolean a(int i) {
                return b.forNumber(i) != null;
            }
        }

        b(int i) {
            this.value = i;
        }

        public static b forNumber(int i) {
            if (i == 0) {
                return DIRECTION_UNSPECIFIED;
            }
            if (i == 1) {
                return DIRECTION_UP;
            }
            if (i == 2) {
                return DIRECTION_DOWN;
            }
            if (i == 3) {
                return DIRECTION_LEFT;
            }
            if (i != 4) {
                return null;
            }
            return DIRECTION_RIGHT;
        }

        public static com.google.protobuf.z.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.z.e internalGetVerifier() {
            return C0006b.a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        SessionRecordingV1$Gesture sessionRecordingV1$Gesture = new SessionRecordingV1$Gesture();
        DEFAULT_INSTANCE = sessionRecordingV1$Gesture;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$Gesture.class, sessionRecordingV1$Gesture);
    }

    private SessionRecordingV1$Gesture() {
    }

    public static a i() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Drag drag) {
        drag.getClass();
        this.gesture_ = drag;
        this.gestureCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(Flick flick) {
        flick.getClass();
        this.gesture_ = flick;
        this.gestureCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(LongPress longPress) {
        longPress.getClass();
        this.gesture_ = longPress;
        this.gestureCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Tap tap) {
        tap.getClass();
        this.gesture_ = tap;
        this.gestureCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(long j) {
        this.viewId_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$Gesture();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0010\u0002\u0003\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"gesture_", "gestureCase_", "viewId_", "unixTimestampMs_", Tap.class, LongPress.class, Drag.class, Flick.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$Gesture> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$Gesture.class) {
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
