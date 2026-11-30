package com.contentsquare.proto.mobilestacktrace.v1;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: classes13.dex */
public final class MobileStacktrace$ReactNativeThreadReport extends GeneratedMessageLite<MobileStacktrace$ReactNativeThreadReport, a> implements l1 {
    public static final int APP_INFO_FIELD_NUMBER = 1;
    private static final MobileStacktrace$ReactNativeThreadReport DEFAULT_INSTANCE;
    public static final int EXCEPTION_FIELD_NUMBER = 2;
    public static final int MAPPING_FILE_ID_FIELD_NUMBER = 5;
    private static volatile y1<MobileStacktrace$ReactNativeThreadReport> PARSER = null;
    public static final int THREADS_FIELD_NUMBER = 3;
    public static final int TIMESTAMP_FIELD_NUMBER = 4;
    private AppInfo appInfo_;
    private int bitField0_;
    private Exception exception_;
    private long timestamp_;
    private m0.j<Thread> threads_ = GeneratedMessageLite.emptyProtobufList();
    private String mappingFileId_ = ResidentOffersDataFactory.EMPTY_STRING;

    public static final class AppInfo extends GeneratedMessageLite<AppInfo, a> implements l1 {
        public static final int BUILD_NUMBER_FIELD_NUMBER = 1;
        private static final AppInfo DEFAULT_INSTANCE;
        public static final int JS_VERSION_FIELD_NUMBER = 2;
        public static final int PACKAGE_NAME_FIELD_NUMBER = 3;
        private static volatile y1<AppInfo> PARSER = null;
        public static final int VERSION_FIELD_NUMBER = 4;
        private int bitField0_;
        private String buildNumber_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String jsVersion_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String packageName_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String version_ = ResidentOffersDataFactory.EMPTY_STRING;

        public static final class a extends GeneratedMessageLite.a<AppInfo, a> implements l1 {
            private a() {
                super(AppInfo.DEFAULT_INSTANCE);
            }
        }

        static {
            AppInfo appInfo = new AppInfo();
            DEFAULT_INSTANCE = appInfo;
            GeneratedMessageLite.registerDefaultInstance(AppInfo.class, appInfo);
        }

        private AppInfo() {
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new AppInfo();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002ለ\u0000\u0003Ȉ\u0004Ȉ", new Object[]{"bitField0_", "buildNumber_", "jsVersion_", "packageName_", "version_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y1<AppInfo> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (AppInfo.class) {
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

    public static final class Exception extends GeneratedMessageLite<Exception, a> implements l1 {
        private static final Exception DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 1;
        public static final int FRAMES_FIELD_NUMBER = 2;
        private static volatile y1<Exception> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 3;
        private String description_ = ResidentOffersDataFactory.EMPTY_STRING;
        private m0.j<Frame> frames_ = GeneratedMessageLite.emptyProtobufList();
        private String type_ = ResidentOffersDataFactory.EMPTY_STRING;

        public static final class a extends GeneratedMessageLite.a<Exception, a> implements l1 {
            private a() {
                super(Exception.DEFAULT_INSTANCE);
            }
        }

        static {
            Exception exception = new Exception();
            DEFAULT_INSTANCE = exception;
            GeneratedMessageLite.registerDefaultInstance(Exception.class, exception);
        }

        private Exception() {
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = e.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new Exception();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ", new Object[]{"description_", "frames_", Frame.class, "type_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y1<Exception> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (Exception.class) {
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
        public static final int COLUMN_FIELD_NUMBER = 1;
        public static final int C_CONTEXT_LINE_FIELD_NUMBER = 6;
        private static final Frame DEFAULT_INSTANCE;
        public static final int FILE_FIELD_NUMBER = 2;
        public static final int FRAME_ID_FIELD_NUMBER = 3;
        public static final int LINE_NUMBER_FIELD_NUMBER = 4;
        public static final int METHOD_NAME_FIELD_NUMBER = 5;
        private static volatile y1<Frame> PARSER;
        private int bitField0_;
        private int column_;
        private int frameId_;
        private int lineNumber_;
        private String file_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String methodName_ = ResidentOffersDataFactory.EMPTY_STRING;
        private String cContextLine_ = ResidentOffersDataFactory.EMPTY_STRING;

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
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u000b\u0004\u000b\u0005Ȉ\u0006ለ\u0000", new Object[]{"bitField0_", "column_", "file_", "frameId_", "lineNumber_", "methodName_", "cContextLine_"});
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

    public static final class a extends GeneratedMessageLite.a<MobileStacktrace$ReactNativeThreadReport, a> implements l1 {
        private a() {
            super(MobileStacktrace$ReactNativeThreadReport.DEFAULT_INSTANCE);
        }
    }

    static {
        MobileStacktrace$ReactNativeThreadReport mobileStacktrace$ReactNativeThreadReport = new MobileStacktrace$ReactNativeThreadReport();
        DEFAULT_INSTANCE = mobileStacktrace$ReactNativeThreadReport;
        GeneratedMessageLite.registerDefaultInstance(MobileStacktrace$ReactNativeThreadReport.class, mobileStacktrace$ReactNativeThreadReport);
    }

    private MobileStacktrace$ReactNativeThreadReport() {
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = e.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new MobileStacktrace$ReactNativeThreadReport();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004\u0003\u0005ለ\u0002", new Object[]{"bitField0_", "appInfo_", "exception_", "threads_", Thread.class, "timestamp_", "mappingFileId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y1<MobileStacktrace$ReactNativeThreadReport> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (MobileStacktrace$ReactNativeThreadReport.class) {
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
