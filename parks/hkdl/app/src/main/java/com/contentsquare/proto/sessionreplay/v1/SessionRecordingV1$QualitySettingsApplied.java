package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SessionRecordingV1$QualitySettingsApplied extends GeneratedMessageLite<SessionRecordingV1$QualitySettingsApplied, a> implements r0 {
    private static final SessionRecordingV1$QualitySettingsApplied DEFAULT_INSTANCE;
    public static final int NETWORK_VALUES_FIELD_NUMBER = 4;
    private static volatile y0<SessionRecordingV1$QualitySettingsApplied> PARSER = null;
    public static final int QUALITY_LEVELS_FIELD_NUMBER = 3;
    public static final int REASON_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int bitField0_;
    private NetworkValues networkValues_;
    private QualityLevels qualityLevels_;
    private int reason_;
    private long unixTimestampMs_;

    public static final class NetworkValues extends GeneratedMessageLite<NetworkValues, a> implements r0 {
        public static final int CURRENT_FIELD_NUMBER = 2;
        private static final NetworkValues DEFAULT_INSTANCE;
        private static volatile y0<NetworkValues> PARSER = null;
        public static final int PREVIOUS_FIELD_NUMBER = 1;
        private int bitField0_;
        private int current_;
        private int previous_;

        public static final class a extends GeneratedMessageLite.a<NetworkValues, a> implements r0 {
            public a t(ek.a aVar) {
                k();
                ((NetworkValues) ((GeneratedMessageLite.a) this).b).e(aVar);
                return this;
            }

            public a u(ek.a aVar) {
                k();
                ((NetworkValues) ((GeneratedMessageLite.a) this).b).g(aVar);
                return this;
            }

            private a() {
                super(NetworkValues.DEFAULT_INSTANCE);
            }
        }

        static {
            NetworkValues networkValues = new NetworkValues();
            DEFAULT_INSTANCE = networkValues;
            GeneratedMessageLite.registerDefaultInstance(NetworkValues.class, networkValues);
        }

        private NetworkValues() {
        }

        public static a d() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(ek.a aVar) {
            this.current_ = aVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(ek.a aVar) {
            this.previous_ = aVar.getNumber();
            this.bitField0_ |= 1;
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = x.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new NetworkValues();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002\f", new Object[]{"bitField0_", "previous_", "current_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<NetworkValues> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (NetworkValues.class) {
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

    public static final class QualityLevels extends GeneratedMessageLite<QualityLevels, a> implements r0 {
        public static final int CURRENT_FIELD_NUMBER = 2;
        private static final QualityLevels DEFAULT_INSTANCE;
        private static volatile y0<QualityLevels> PARSER = null;
        public static final int PREVIOUS_FIELD_NUMBER = 1;
        private int bitField0_;
        private int current_;
        private int previous_;

        public static final class a extends GeneratedMessageLite.a<QualityLevels, a> implements r0 {
            public a t(ek.b bVar) {
                k();
                ((QualityLevels) ((GeneratedMessageLite.a) this).b).e(bVar);
                return this;
            }

            public a u(ek.b bVar) {
                k();
                ((QualityLevels) ((GeneratedMessageLite.a) this).b).g(bVar);
                return this;
            }

            private a() {
                super(QualityLevels.DEFAULT_INSTANCE);
            }
        }

        static {
            QualityLevels qualityLevels = new QualityLevels();
            DEFAULT_INSTANCE = qualityLevels;
            GeneratedMessageLite.registerDefaultInstance(QualityLevels.class, qualityLevels);
        }

        private QualityLevels() {
        }

        public static a d() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(ek.b bVar) {
            this.current_ = bVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(ek.b bVar) {
            this.previous_ = bVar.getNumber();
            this.bitField0_ |= 1;
        }

        public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = x.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new QualityLevels();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002\f", new Object[]{"bitField0_", "previous_", "current_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<QualityLevels> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (QualityLevels.class) {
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

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$QualitySettingsApplied, a> implements r0 {
        public a t(NetworkValues networkValues) {
            k();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).h(networkValues);
            return this;
        }

        public a u(QualityLevels qualityLevels) {
            k();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).i(qualityLevels);
            return this;
        }

        public a v(b bVar) {
            k();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).j(bVar);
            return this;
        }

        public a w(long j) {
            k();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).k(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$QualitySettingsApplied.DEFAULT_INSTANCE);
        }
    }

    public enum b implements com.google.protobuf.z.c {
        REASON_UNSPECIFIED(0),
        REASON_CONFIG_APPLIED(1),
        REASON_NETWORK_CHANGED(2),
        REASON_CPU_USAGE_CHANGED(3),
        UNRECOGNIZED(-1);

        public static final int REASON_CONFIG_APPLIED_VALUE = 1;
        public static final int REASON_CPU_USAGE_CHANGED_VALUE = 3;
        public static final int REASON_NETWORK_CHANGED_VALUE = 2;
        public static final int REASON_UNSPECIFIED_VALUE = 0;
        private static final com.google.protobuf.z.d<b> internalValueMap = new a();
        private final int value;

        public class a implements com.google.protobuf.z.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$QualitySettingsApplied$b$b, reason: collision with other inner class name */
        public static final class C0007b implements com.google.protobuf.z.e {
            static final com.google.protobuf.z.e a = new C0007b();

            private C0007b() {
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
                return REASON_UNSPECIFIED;
            }
            if (i == 1) {
                return REASON_CONFIG_APPLIED;
            }
            if (i == 2) {
                return REASON_NETWORK_CHANGED;
            }
            if (i != 3) {
                return null;
            }
            return REASON_CPU_USAGE_CHANGED;
        }

        public static com.google.protobuf.z.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static com.google.protobuf.z.e internalGetVerifier() {
            return C0007b.a;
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
        SessionRecordingV1$QualitySettingsApplied sessionRecordingV1$QualitySettingsApplied = new SessionRecordingV1$QualitySettingsApplied();
        DEFAULT_INSTANCE = sessionRecordingV1$QualitySettingsApplied;
        GeneratedMessageLite.registerDefaultInstance(SessionRecordingV1$QualitySettingsApplied.class, sessionRecordingV1$QualitySettingsApplied);
    }

    private SessionRecordingV1$QualitySettingsApplied() {
    }

    public static a g() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(NetworkValues networkValues) {
        networkValues.getClass();
        this.networkValues_ = networkValues;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(QualityLevels qualityLevels) {
        qualityLevels.getClass();
        this.qualityLevels_ = qualityLevels;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(b bVar) {
        this.reason_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j) {
        this.unixTimestampMs_ = j;
    }

    public final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = x.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new SessionRecordingV1$QualitySettingsApplied();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0003\u0002\f\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "unixTimestampMs_", "reason_", "qualityLevels_", "networkValues_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<SessionRecordingV1$QualitySettingsApplied> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (SessionRecordingV1$QualitySettingsApplied.class) {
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
