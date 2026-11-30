package com.contentsquare.proto.mobilestacktrace.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;
import com.google.protobuf.z;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class MobileStacktrace$AndroidThreadReport extends GeneratedMessageLite<MobileStacktrace$AndroidThreadReport, a> implements r0 {
    public static final int APPLICATION_VERSION_FIELD_NUMBER = 2;
    private static final MobileStacktrace$AndroidThreadReport DEFAULT_INSTANCE;
    public static final int ERROR_STACKTRACE_FIELD_NUMBER = 4;
    public static final int MAPPING_VERSION_FIELD_NUMBER = 3;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
    private static volatile y0<MobileStacktrace$AndroidThreadReport> PARSER = null;
    public static final int THREADS_FIELD_NUMBER = 5;
    private int bitField0_;
    private ErrorStacktrace errorStacktrace_;
    private String packageName_ = "";
    private String applicationVersion_ = "";
    private String mappingVersion_ = "";
    private z.i<Thread> threads_ = GeneratedMessageLite.emptyProtobufList();

    public static final class ErrorStacktrace extends GeneratedMessageLite<ErrorStacktrace, a> implements r0 {
        public static final int CAUSE_FIELD_NUMBER = 4;
        private static final ErrorStacktrace DEFAULT_INSTANCE;
        public static final int EXCEPTION_FIELD_NUMBER = 3;
        public static final int FRAMES_FIELD_NUMBER = 5;
        public static final int OVERFLOW_COUNT_FIELD_NUMBER = 2;
        private static volatile y0<ErrorStacktrace> PARSER = null;
        public static final int THREAD_ID_FIELD_NUMBER = 1;
        private int bitField0_;
        private ErrorStacktrace cause_;
        private Throwable exception_;
        private z.i<Frame> frames_ = GeneratedMessageLite.emptyProtobufList();
        private int overflowCount_;
        private int threadId_;

        public static final class Throwable extends GeneratedMessageLite<Throwable, a> implements r0 {
            public static final int CLASS_FIELD_NUMBER = 2;
            private static final Throwable DEFAULT_INSTANCE;
            public static final int MESSAGE_FIELD_NUMBER = 1;
            private static volatile y0<Throwable> PARSER;
            private String message_ = "";
            private String class__ = "";

            public static final class a extends GeneratedMessageLite.a<Throwable, a> implements r0 {
                public a t(String str) {
                    k();
                    ((Throwable) ((GeneratedMessageLite.a) this).b).e(str);
                    return this;
                }

                public a u(String str) {
                    k();
                    ((Throwable) ((GeneratedMessageLite.a) this).b).g(str);
                    return this;
                }

                private a() {
                    super(Throwable.DEFAULT_INSTANCE);
                }
            }

            static {
                Throwable throwable = new Throwable();
                DEFAULT_INSTANCE = throwable;
                GeneratedMessageLite.registerDefaultInstance(Throwable.class, throwable);
            }

            private Throwable() {
            }

            public static a d() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e(String str) {
                str.getClass();
                this.class__ = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void g(String str) {
                str.getClass();
                this.message_ = str;
            }

            public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
                GeneratedMessageLite.b bVar;
                int i = e.a[eVar.ordinal()];
                switch (i) {
                    case 1:
                        return new Throwable();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"message_", "class__"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0<Throwable> y0Var = PARSER;
                        if (y0Var != null) {
                            return y0Var;
                        }
                        synchronized (Throwable.class) {
                            try {
                                bVar = PARSER;
                                if (bVar == null) {
                                    bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                    PARSER = bVar;
                                }
                            } catch (java.lang.Throwable th2) {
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

        public static final class a extends GeneratedMessageLite.a<ErrorStacktrace, a> implements r0 {
            public a t(Iterable<? extends Frame> iterable) {
                k();
                ((ErrorStacktrace) ((GeneratedMessageLite.a) this).b).h(iterable);
                return this;
            }

            public a u(ErrorStacktrace errorStacktrace) {
                k();
                ((ErrorStacktrace) ((GeneratedMessageLite.a) this).b).k(errorStacktrace);
                return this;
            }

            public a v(Throwable throwable) {
                k();
                ((ErrorStacktrace) ((GeneratedMessageLite.a) this).b).l(throwable);
                return this;
            }

            public a w(int i) {
                k();
                ((ErrorStacktrace) ((GeneratedMessageLite.a) this).b).m(i);
                return this;
            }

            public a x(int i) {
                k();
                ((ErrorStacktrace) ((GeneratedMessageLite.a) this).b).n(i);
                return this;
            }

            private a() {
                super(ErrorStacktrace.DEFAULT_INSTANCE);
            }
        }

        static {
            ErrorStacktrace errorStacktrace = new ErrorStacktrace();
            DEFAULT_INSTANCE = errorStacktrace;
            GeneratedMessageLite.registerDefaultInstance(ErrorStacktrace.class, errorStacktrace);
        }

        private ErrorStacktrace() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(Iterable<? extends Frame> iterable) {
            i();
            com.google.protobuf.a.addAll(iterable, this.frames_);
        }

        private void i() {
            z.i<Frame> iVar = this.frames_;
            if (iVar.l()) {
                return;
            }
            this.frames_ = GeneratedMessageLite.mutableCopy(iVar);
        }

        public static a j() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(ErrorStacktrace errorStacktrace) {
            errorStacktrace.getClass();
            this.cause_ = errorStacktrace;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(Throwable throwable) {
            throwable.getClass();
            this.exception_ = throwable;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(int i) {
            this.overflowCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(int i) {
            this.threadId_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new ErrorStacktrace();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u000b\u0002\u000b\u0003ဉ\u0000\u0004ဉ\u0001\u0005\u001b", new Object[]{"bitField0_", "threadId_", "overflowCount_", "exception_", "cause_", "frames_", Frame.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<ErrorStacktrace> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (ErrorStacktrace.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new GeneratedMessageLite.b(DEFAULT_INSTANCE);
                                PARSER = bVar;
                            }
                        } catch (java.lang.Throwable th2) {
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

    public static final class Frame extends GeneratedMessageLite<Frame, a> implements r0 {
        private static final Frame DEFAULT_INSTANCE;
        public static final int JAVA_FRAME_FIELD_NUMBER = 1;
        private static volatile y0<Frame> PARSER;
        private int frameCase_ = 0;
        private Object frame_;

        public static final class a extends GeneratedMessageLite.a<Frame, a> implements r0 {
            public a t(JavaFrame javaFrame) {
                k();
                ((Frame) ((GeneratedMessageLite.a) this).b).e(javaFrame);
                return this;
            }

            private a() {
                super(Frame.DEFAULT_INSTANCE);
            }
        }

        static {
            Frame frame = new Frame();
            DEFAULT_INSTANCE = frame;
            GeneratedMessageLite.registerDefaultInstance(Frame.class, frame);
        }

        private Frame() {
        }

        public static a d() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(JavaFrame javaFrame) {
            javaFrame.getClass();
            this.frame_ = javaFrame;
            this.frameCase_ = 1;
        }

        public JavaFrame c() {
            return this.frameCase_ == 1 ? (JavaFrame) this.frame_ : JavaFrame.j();
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Frame();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"frame_", "frameCase_", JavaFrame.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Frame> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Frame.class) {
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

    public static final class JavaFrame extends GeneratedMessageLite<JavaFrame, a> implements r0 {
        public static final int CLASS_FIELD_NUMBER = 3;
        public static final int C_FRAME_TYPE_FIELD_NUMBER = 6;
        private static final JavaFrame DEFAULT_INSTANCE;
        public static final int FILE_FIELD_NUMBER = 2;
        public static final int FRAME_ID_FIELD_NUMBER = 1;
        public static final int LINE_FIELD_NUMBER = 5;
        public static final int METHOD_FIELD_NUMBER = 4;
        private static volatile y0<JavaFrame> PARSER = null;
        public static final int REPEATED_COUNT_FIELD_NUMBER = 7;
        private int cFrameType_;
        private int frameId_;
        private int line_;
        private int repeatedCount_;
        private String file_ = "";
        private String class__ = "";
        private String method_ = "";

        public static final class a extends GeneratedMessageLite.a<JavaFrame, a> implements r0 {
            public a t(String str) {
                k();
                ((JavaFrame) ((GeneratedMessageLite.a) this).b).p(str);
                return this;
            }

            public a u(String str) {
                k();
                ((JavaFrame) ((GeneratedMessageLite.a) this).b).q(str);
                return this;
            }

            public a v(int i) {
                k();
                ((JavaFrame) ((GeneratedMessageLite.a) this).b).r(i);
                return this;
            }

            public a w(int i) {
                k();
                ((JavaFrame) ((GeneratedMessageLite.a) this).b).s(i);
                return this;
            }

            public a x(String str) {
                k();
                ((JavaFrame) ((GeneratedMessageLite.a) this).b).t(str);
                return this;
            }

            public a y(int i) {
                k();
                ((JavaFrame) ((GeneratedMessageLite.a) this).b).u(i);
                return this;
            }

            private a() {
                super(JavaFrame.DEFAULT_INSTANCE);
            }
        }

        static {
            JavaFrame javaFrame = new JavaFrame();
            DEFAULT_INSTANCE = javaFrame;
            GeneratedMessageLite.registerDefaultInstance(JavaFrame.class, javaFrame);
        }

        private JavaFrame() {
        }

        public static JavaFrame j() {
            return DEFAULT_INSTANCE;
        }

        public static a o() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(String str) {
            str.getClass();
            this.class__ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(String str) {
            str.getClass();
            this.file_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(int i) {
            this.frameId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(int i) {
            this.line_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(String str) {
            str.getClass();
            this.method_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(int i) {
            this.repeatedCount_ = i;
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new JavaFrame();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u000b\u0006\f\u0007\u000b", new Object[]{"frameId_", "file_", "class__", "method_", "line_", "cFrameType_", "repeatedCount_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<JavaFrame> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (JavaFrame.class) {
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

        public String i() {
            return this.class__;
        }

        public String k() {
            return this.file_;
        }

        public int l() {
            return this.line_;
        }

        public String m() {
            return this.method_;
        }

        public int n() {
            return this.repeatedCount_;
        }
    }

    public static final class Thread extends GeneratedMessageLite<Thread, a> implements r0 {
        private static final Thread DEFAULT_INSTANCE;
        public static final int FRAMES_FIELD_NUMBER = 3;
        private static volatile y0<Thread> PARSER = null;
        public static final int THREAD_ID_FIELD_NUMBER = 1;
        public static final int THREAD_NAME_FIELD_NUMBER = 2;
        private int threadId_;
        private String threadName_ = "";
        private z.i<Frame> frames_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.a<Thread, a> implements r0 {
            public a t(Iterable<? extends Frame> iterable) {
                k();
                ((Thread) ((GeneratedMessageLite.a) this).b).e(iterable);
                return this;
            }

            public a u(int i) {
                k();
                ((Thread) ((GeneratedMessageLite.a) this).b).i(i);
                return this;
            }

            public a v(String str) {
                k();
                ((Thread) ((GeneratedMessageLite.a) this).b).j(str);
                return this;
            }

            private a() {
                super(Thread.DEFAULT_INSTANCE);
            }
        }

        static {
            Thread thread = new Thread();
            DEFAULT_INSTANCE = thread;
            GeneratedMessageLite.registerDefaultInstance(Thread.class, thread);
        }

        private Thread() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(Iterable<? extends Frame> iterable) {
            g();
            com.google.protobuf.a.addAll(iterable, this.frames_);
        }

        private void g() {
            z.i<Frame> iVar = this.frames_;
            if (iVar.l()) {
                return;
            }
            this.frames_ = GeneratedMessageLite.mutableCopy(iVar);
        }

        public static a h() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(int i) {
            this.threadId_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(String str) {
            str.getClass();
            this.threadName_ = str;
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Thread();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003\u001b", new Object[]{"threadId_", "threadName_", "frames_", Frame.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<Thread> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (Thread.class) {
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

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$AndroidThreadReport, a> implements r0 {
        public a t(Iterable<? extends Thread> iterable) {
            k();
            ((MobileStacktrace$AndroidThreadReport) ((GeneratedMessageLite.a) this).b).h(iterable);
            return this;
        }

        public a u(String str) {
            k();
            ((MobileStacktrace$AndroidThreadReport) ((GeneratedMessageLite.a) this).b).k(str);
            return this;
        }

        public a v(ErrorStacktrace errorStacktrace) {
            k();
            ((MobileStacktrace$AndroidThreadReport) ((GeneratedMessageLite.a) this).b).l(errorStacktrace);
            return this;
        }

        public a w(String str) {
            k();
            ((MobileStacktrace$AndroidThreadReport) ((GeneratedMessageLite.a) this).b).m(str);
            return this;
        }

        public a x(String str) {
            k();
            ((MobileStacktrace$AndroidThreadReport) ((GeneratedMessageLite.a) this).b).n(str);
            return this;
        }

        private a() {
            super(MobileStacktrace$AndroidThreadReport.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$AndroidThreadReport mobileStacktrace$AndroidThreadReport = new MobileStacktrace$AndroidThreadReport();
        DEFAULT_INSTANCE = mobileStacktrace$AndroidThreadReport;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$AndroidThreadReport.class, mobileStacktrace$AndroidThreadReport);
    }

    private MobileStacktrace$AndroidThreadReport() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Iterable<? extends Thread> iterable) {
        i();
        com.google.protobuf.a.addAll(iterable, this.threads_);
    }

    private void i() {
        z.i<Thread> iVar = this.threads_;
        if (iVar.l()) {
            return;
        }
        this.threads_ = GeneratedMessageLite.mutableCopy(iVar);
    }

    public static a j() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        str.getClass();
        this.applicationVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(ErrorStacktrace errorStacktrace) {
        errorStacktrace.getClass();
        this.errorStacktrace_ = errorStacktrace;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str) {
        str.getClass();
        this.mappingVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str) {
        str.getClass();
        this.packageName_ = str;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$AndroidThreadReport();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004ဉ\u0000\u0005\u001b", new Object[]{"bitField0_", "packageName_", "applicationVersion_", "mappingVersion_", "errorStacktrace_", "threads_", Thread.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<MobileStacktrace$AndroidThreadReport> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (MobileStacktrace$AndroidThreadReport.class) {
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
