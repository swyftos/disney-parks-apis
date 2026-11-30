package com.contentsquare.proto.sessionreplay.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.l1;
import com.google.protobuf.m0;
import com.google.protobuf.y1;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class SessionRecordingV1$QualitySettingsApplied extends GeneratedMessageLite<SessionRecordingV1$QualitySettingsApplied, a> implements l1 {
    private static final SessionRecordingV1$QualitySettingsApplied DEFAULT_INSTANCE;
    public static final int NETWORK_VALUES_FIELD_NUMBER = 4;
    private static volatile y1<SessionRecordingV1$QualitySettingsApplied> PARSER = null;
    public static final int QUALITY_LEVELS_FIELD_NUMBER = 3;
    public static final int REASON_FIELD_NUMBER = 2;
    public static final int UNIX_TIMESTAMP_MS_FIELD_NUMBER = 1;
    private int bitField0_;
    private NetworkValues networkValues_;
    private QualityLevels qualityLevels_;
    private int reason_;
    private long unixTimestampMs_;

    public static final class NetworkValues extends GeneratedMessageLite<NetworkValues, a> implements l1 {
        public static final int CURRENT_FIELD_NUMBER = 2;
        private static final NetworkValues DEFAULT_INSTANCE;
        private static volatile y1<NetworkValues> PARSER = null;
        public static final int PREVIOUS_FIELD_NUMBER = 1;
        private int bitField0_;
        private int current_;
        private int previous_;

        public static final class a extends GeneratedMessageLite.a<NetworkValues, a> implements l1 {
            public a u(gk.a aVar) {
                i();
                ((NetworkValues) ((GeneratedMessageLite.a) this).b).e(aVar);
                return this;
            }

            public a v(gk.a aVar) {
                i();
                ((NetworkValues) ((GeneratedMessageLite.a) this).b).f(aVar);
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
        public void e(gk.a aVar) {
            this.current_ = aVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(gk.a aVar) {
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
                    y1<NetworkValues> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (NetworkValues.class) {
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

    public static final class QualityLevels extends GeneratedMessageLite<QualityLevels, a> implements l1 {
        public static final int CURRENT_FIELD_NUMBER = 2;
        private static final QualityLevels DEFAULT_INSTANCE;
        private static volatile y1<QualityLevels> PARSER = null;
        public static final int PREVIOUS_FIELD_NUMBER = 1;
        private int bitField0_;
        private int current_;
        private int previous_;

        public static final class a extends GeneratedMessageLite.a<QualityLevels, a> implements l1 {
            public a u(gk.b bVar) {
                i();
                ((QualityLevels) ((GeneratedMessageLite.a) this).b).e(bVar);
                return this;
            }

            public a v(gk.b bVar) {
                i();
                ((QualityLevels) ((GeneratedMessageLite.a) this).b).f(bVar);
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
        public void e(gk.b bVar) {
            this.current_ = bVar.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(gk.b bVar) {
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
                    y1<QualityLevels> y1Var = PARSER;
                    if (y1Var != null) {
                        return y1Var;
                    }
                    synchronized (QualityLevels.class) {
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

    public static final class a extends GeneratedMessageLite.a<SessionRecordingV1$QualitySettingsApplied, a> implements l1 {
        public a u(NetworkValues networkValues) {
            i();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).g(networkValues);
            return this;
        }

        public a v(QualityLevels qualityLevels) {
            i();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).h(qualityLevels);
            return this;
        }

        public a w(b bVar) {
            i();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).i(bVar);
            return this;
        }

        public a x(long j) {
            i();
            ((SessionRecordingV1$QualitySettingsApplied) ((GeneratedMessageLite.a) this).b).j(j);
            return this;
        }

        private a() {
            super(SessionRecordingV1$QualitySettingsApplied.DEFAULT_INSTANCE);
        }
    }

    public enum b implements m0.c {
        REASON_UNSPECIFIED(0),
        REASON_CONFIG_APPLIED(1),
        REASON_NETWORK_CHANGED(2),
        REASON_CPU_USAGE_CHANGED(3),
        UNRECOGNIZED(-1);

        public static final int REASON_CONFIG_APPLIED_VALUE = 1;
        public static final int REASON_CPU_USAGE_CHANGED_VALUE = 3;
        public static final int REASON_NETWORK_CHANGED_VALUE = 2;
        public static final int REASON_UNSPECIFIED_VALUE = 0;
        private static final m0.d<b> internalValueMap = new a();
        private final int value;

        public class a implements m0.d<b> {
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b findValueByNumber(int i) {
                return b.forNumber(i);
            }
        }

        /* JADX INFO: renamed from: com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$QualitySettingsApplied$b$b, reason: collision with other inner class name */
        public static final class C0132b implements m0.e {
            static final m0.e a = new C0132b();

            private C0132b() {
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

        public static m0.d<b> internalGetValueMap() {
            return internalValueMap;
        }

        public static m0.e internalGetVerifier() {
            return C0132b.a;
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

    public static a f() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(NetworkValues networkValues) {
        networkValues.getClass();
        this.networkValues_ = networkValues;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(QualityLevels qualityLevels) {
        qualityLevels.getClass();
        this.qualityLevels_ = qualityLevels;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(b bVar) {
        this.reason_ = bVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j) {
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
                y1<SessionRecordingV1$QualitySettingsApplied> y1Var = PARSER;
                if (y1Var != null) {
                    return y1Var;
                }
                synchronized (SessionRecordingV1$QualitySettingsApplied.class) {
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
