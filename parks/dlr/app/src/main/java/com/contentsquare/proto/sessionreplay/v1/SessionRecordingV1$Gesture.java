package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$Gesture extends GeneratedMessageLite<SessionRecordingV1$Gesture, a> implements l1 {
    private static final SessionRecordingV1$Gesture DEFAULT_INSTANCE;
    public static final int DRAG_FIELD_NUMBER = 5;
    public static final int FLICK_FIELD_NUMBER = 6;
    public static final int LONG_PRESS_FIELD_NUMBER = 4;
    private static volatile y1<SessionRecordingV1$Gesture> PARSER = null;
    public static final int TAP_FIELD_NUMBER = 3;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 2;
    public static final int VIEW_ID_FIELD_NUMBER = 1;
    private int gestureCase_ = 0;
    private Object gesture_;
    private long unixTimestampMs_;
    private long viewId_;

    public static final class Drag extends GeneratedMessageLite<Drag, a> implements l1 {
        private static final Drag DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 1;
        private static volatile y1<Drag> PARSER;
        private int direction_;

        public static final class a extends GeneratedMessageLite.a<Drag, a> implements l1 {
            public a u(b bVar) {
                i();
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
                    y1<Drag> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (Drag.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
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

    public static final class Flick extends GeneratedMessageLite<Flick, a> implements l1 {
        private static final Flick DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 1;
        private static volatile y1<Flick> PARSER;
        private int direction_;

        public static final class a extends GeneratedMessageLite.a<Flick, a> implements l1 {
            public a u(b bVar) {
                i();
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
                    y1<Flick> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (Flick.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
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

    public static final class LongPress extends GeneratedMessageLite<LongPress, a> implements l1 {
        private static final LongPress DEFAULT_INSTANCE;
        private static volatile y1<LongPress> PARSER;

        public static final class a extends GeneratedMessageLite.a<LongPress, a> implements l1 {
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
                    y1<LongPress> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (LongPress.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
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

    public static final class Tap extends GeneratedMessageLite<Tap, a> implements l1 {
        private static final Tap DEFAULT_INSTANCE;
        private static volatile y1<Tap> PARSER = null;
        public static final int X_FIELD_NUMBER = 1;
        public static final int Y_FIELD_NUMBER = 2;
        private int x_;
        private int y_;

        public static final class a extends GeneratedMessageLite.a<Tap, a> implements l1 {
            public a u(int i) {
                i();
                ((Tap) ((GeneratedMessageLite.a) this).b).e(i);
                return this;
            }

            public a v(int i) {
                i();
                ((Tap) ((GeneratedMessageLite.a) this).b).f(i);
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
        public void f(int i) {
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
                    y1<Tap> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (Tap.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (Throwable th2) {
                            throw th2;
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

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$Gesture, a> implements l1 {
        public a u(Drag drag) {
            i();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).i(drag);
            return this;
        }

        public a v(Flick flick) {
            i();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).j(flick);
            return this;
        }

        public a w(LongPress longPress) {
            i();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).k(longPress);
            return this;
        }

        public a x(Tap tap) {
            i();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).l(tap);
            return this;
        }

        public a y(long j) {
            i();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).m(j);
            return this;
        }

        public a z(long j) {
            i();
            ((SessionRecordingV1$Gesture) ((GeneratedMessageLite.a) this).b).n(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$Gesture.DEFAULT_INSTANCE);
        }
    }

    public enum b implements m0.c {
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
        private static final m0.d<b> internalValueMap = new a();
        private final int value;

        public class a implements m0.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Gesture$b$b, reason: collision with other inner class name */
        public static final class C0131b implements m0.e {
            static final m0.e a = new C0131b();

            private C0131b() {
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

        public static m0.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static m0.e internalGetVerifier() {
            return C0131b.a;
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

    public static a h() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Drag drag) {
        drag.getClass();
        this.gesture_ = drag;
        this.gestureCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Flick flick) {
        flick.getClass();
        this.gesture_ = flick;
        this.gestureCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(LongPress longPress) {
        longPress.getClass();
        this.gesture_ = longPress;
        this.gestureCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(Tap tap) {
        tap.getClass();
        this.gesture_ = tap;
        this.gestureCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(long j) {
        this.unixTimestampMs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(long j) {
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
                y1<SessionRecordingV1$Gesture> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$Gesture.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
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
