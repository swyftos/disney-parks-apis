package com.contentsquare.proto.mobilestacktrace.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class MobileStacktrace$FlutterThreadReport extends GeneratedMessageLite<MobileStacktrace$FlutterThreadReport, a> implements l1 {
    public static final int APP_INFO_FIELD_NUMBER = 1;
    public static final int CONTEXT_FIELD_NUMBER = 4;
    private static final MobileStacktrace$FlutterThreadReport DEFAULT_INSTANCE;
    public static final int EXCEPTION_FIELD_NUMBER = 2;
    public static final int LIBRARY_FIELD_NUMBER = 5;
    private static volatile y1<MobileStacktrace$FlutterThreadReport> PARSER = null;
    public static final int SUMMARY_FIELD_NUMBER = 6;
    public static final int THREADS_FIELD_NUMBER = 3;
    public static final int TIMESTAMP_FIELD_NUMBER = 7;
    private FlutterAppInfo appInfo_;
    private int bitField0_;
    private FlutterException exception_;
    private long timestamp_;
    private m0.j<Thread> threads_ = GeneratedMessageLite.emptyProtobufList();
    private String context_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String library_ = ResidentOffersDataFactory.EMPTY_STRING;
    private String summary_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class FlutterAppInfo extends GeneratedMessageLite<FlutterAppInfo, a> implements l1 {
        public static final int BUILD_NUMBER_FIELD_NUMBER = 3;
        private static final FlutterAppInfo DEFAULT_INSTANCE;
        public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
        private static volatile y1<FlutterAppInfo> PARSER = null;
        public static final int PUB_NAME_FIELD_NUMBER = 5;
        public static final int SYMBOL_FILE_ID_FIELD_NUMBER = 4;
        public static final int VERSION_FIELD_NUMBER = 2;
        private int bitField0_;
        private String packageName_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String version_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String buildNumber_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String symbolFileId_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String pubName_ = ResidentOffersDataFactory.EMPTY_STRING;

        public static final class a extends GeneratedMessageLite.a<FlutterAppInfo, a> implements l1 {
            private a() {
                super(FlutterAppInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            FlutterAppInfo flutterAppInfo = new FlutterAppInfo();
            DEFAULT_INSTANCE = flutterAppInfo;
            GeneratedMessageLite.registerDefaultInstance(FlutterAppInfo.class, flutterAppInfo);
        }

        private FlutterAppInfo() {
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new FlutterAppInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004ለ\u0000\u0005Ȉ", new Object[]{"bitField0_", "packageName_", "version_", "buildNumber_", "symbolFileId_", "pubName_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y1<FlutterAppInfo> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (FlutterAppInfo.class) {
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

    public static final class FlutterException extends GeneratedMessageLite<FlutterException, a> implements l1 {
        private static final FlutterException DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 2;
        public static final int FRAMES_FIELD_NUMBER = 3;
        private static volatile y1<FlutterException> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 1;
        private String type_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String description_ = ResidentOffersDataFactory.EMPTY_STRING;
        private m0.j<Frame> frames_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.a<FlutterException, a> implements l1 {
            private a() {
                super(FlutterException.DEFAULT_INSTANCE);
            }
        }

        static {
            FlutterException flutterException = new FlutterException();
            DEFAULT_INSTANCE = flutterException;
            GeneratedMessageLite.registerDefaultInstance(FlutterException.class, flutterException);
        }

        private FlutterException() {
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new FlutterException();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b", new Object[]{"type_", "description_", "frames_", Frame.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y1<FlutterException> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (FlutterException.class) {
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

    public static final class Frame extends GeneratedMessageLite<Frame, a> implements l1 {
        public static final int CLASS_NAME_FIELD_NUMBER = 5;
        public static final int COLUMN_FIELD_NUMBER = 2;
        public static final int C_FRAME_TYPE_FIELD_NUMBER = 11;
        private static final Frame DEFAULT_INSTANCE;
        public static final int IS_CONSTRUCTOR_FIELD_NUMBER = 3;
        public static final int LINE_FIELD_NUMBER = 1;
        public static final int METHOD_FIELD_NUMBER = 4;
        public static final int NUMBER_FIELD_NUMBER = 10;
        public static final int PACKAGE_FIELD_NUMBER = 6;
        public static final int PACKAGE_PATH_FIELD_NUMBER = 7;
        public static final int PACKAGE_SCHEME_FIELD_NUMBER = 8;
        private static volatile y1<Frame> PARSER = null;
        public static final int SOURCE_FIELD_NUMBER = 9;
        private int bitField0_;
        private int cFrameType_;
        private int column_;
        private boolean isConstructor_;
        private int line_;
        private int number_;
        private String method_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String className_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String package_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String packagePath_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String packageScheme_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String source_ = ResidentOffersDataFactory.EMPTY_STRING;

        public static final class a extends GeneratedMessageLite.a<Frame, a> implements l1 {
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

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Frame();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u0007\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\n\u000b\u000bဌ\u0000", new Object[]{"bitField0_", "line_", "column_", "isConstructor_", "method_", "className_", "package_", "packagePath_", "packageScheme_", "source_", "number_", "cFrameType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y1<Frame> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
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

    public static final class Thread extends GeneratedMessageLite<Thread, a> implements l1 {
        private static final Thread DEFAULT_INSTANCE;
        public static final int FRAMES_FIELD_NUMBER = 1;
        private static volatile y1<Thread> PARSER;
        private m0.j<Frame> frames_ = GeneratedMessageLite.emptyProtobufList();

        public static final class a extends GeneratedMessageLite.a<Thread, a> implements l1 {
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

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Thread();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"frames_", Frame.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y1<Thread> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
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

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$FlutterThreadReport, a> implements l1 {
        private a() {
            super(MobileStacktrace$FlutterThreadReport.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$FlutterThreadReport mobileStacktrace$FlutterThreadReport = new MobileStacktrace$FlutterThreadReport();
        DEFAULT_INSTANCE = mobileStacktrace$FlutterThreadReport;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$FlutterThreadReport.class, mobileStacktrace$FlutterThreadReport);
    }

    private MobileStacktrace$FlutterThreadReport() {
    }

    public static MobileStacktrace$FlutterThreadReport c(byte[] bArr) {
        return (MobileStacktrace$FlutterThreadReport) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public long b() {
        return this.timestamp_;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$FlutterThreadReport();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u0003", new Object[]{"bitField0_", "appInfo_", "exception_", "threads_", Thread.class, "context_", "library_", "summary_", "timestamp_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<MobileStacktrace$FlutterThreadReport> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (MobileStacktrace$FlutterThreadReport.class) {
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
