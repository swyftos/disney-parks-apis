package org.chromium.net.httpflags;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.h;
import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r0;
import com.google.protobuf.s1;
import com.google.protobuf.y0;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class BaseFeatureOverrides extends GeneratedMessageLite<BaseFeatureOverrides, b> implements r0 {
    private static final BaseFeatureOverrides DEFAULT_INSTANCE;
    public static final int FEATURE_STATES_FIELD_NUMBER = 1;
    private static volatile y0<BaseFeatureOverrides> PARSER;
    private k0<String, FeatureState> featureStates_ = k0.h();

    public static final class FeatureState extends GeneratedMessageLite<FeatureState, a> implements r0 {
        private static final FeatureState DEFAULT_INSTANCE;
        public static final int ENABLED_FIELD_NUMBER = 1;
        public static final int PARAMS_FIELD_NUMBER = 2;
        private static volatile y0<FeatureState> PARSER;
        private int bitField0_;
        private boolean enabled_;
        private k0<String, h> params_ = k0.h();

        public static final class a extends GeneratedMessageLite.a<FeatureState, a> implements r0 {
            public a t(String str, h hVar) {
                str.getClass();
                hVar.getClass();
                k();
                ((FeatureState) ((GeneratedMessageLite.a) this).b).e().put(str, hVar);
                return this;
            }

            public a u(boolean z) {
                k();
                ((FeatureState) ((GeneratedMessageLite.a) this).b).i(z);
                return this;
            }

            private a() {
                super(FeatureState.DEFAULT_INSTANCE);
            }
        }

        private static final class b {
            static final j0<String, h> a = j0.d(s1.b.STRING, "", s1.b.BYTES, h.b);
        }

        static {
            FeatureState featureState = new FeatureState();
            DEFAULT_INSTANCE = featureState;
            GeneratedMessageLite.registerDefaultInstance(FeatureState.class, featureState);
        }

        private FeatureState() {
        }

        public static FeatureState d() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, h> e() {
            return g();
        }

        private k0<String, h> g() {
            if (!this.params_.m()) {
                this.params_ = this.params_.p();
            }
            return this.params_;
        }

        public static a h() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(boolean z) {
            this.bitField0_ |= 1;
            this.enabled_ = z;
        }

        protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
            GeneratedMessageLite.b bVar;
            int i = a.a[eVar.ordinal()];
            switch (i) {
                case 1:
                    return new FeatureState();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဇ\u0000\u00022", new Object[]{"bitField0_", "enabled_", "params_", b.a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0<FeatureState> y0Var = PARSER;
                    if (y0Var != null) {
                        return y0Var;
                    }
                    synchronized (FeatureState.class) {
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

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.e.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.e.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.e.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.e.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.e.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.e.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.e.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.e.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends GeneratedMessageLite.a<BaseFeatureOverrides, b> implements r0 {
        public b t(String str, FeatureState featureState) {
            str.getClass();
            featureState.getClass();
            k();
            ((BaseFeatureOverrides) ((GeneratedMessageLite.a) this).b).c().put(str, featureState);
            return this;
        }

        private b() {
            super(BaseFeatureOverrides.DEFAULT_INSTANCE);
        }
    }

    private static final class c {
        static final j0<String, FeatureState> a = j0.d(s1.b.STRING, "", s1.b.MESSAGE, FeatureState.d());
    }

    static {
        BaseFeatureOverrides baseFeatureOverrides = new BaseFeatureOverrides();
        DEFAULT_INSTANCE = baseFeatureOverrides;
        GeneratedMessageLite.registerDefaultInstance(BaseFeatureOverrides.class, baseFeatureOverrides);
    }

    private BaseFeatureOverrides() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, FeatureState> c() {
        return d();
    }

    private k0<String, FeatureState> d() {
        if (!this.featureStates_.m()) {
            this.featureStates_ = this.featureStates_.p();
        }
        return this.featureStates_;
    }

    public static b e() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        int i = a.a[eVar.ordinal()];
        switch (i) {
            case 1:
                return new BaseFeatureOverrides();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"featureStates_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<BaseFeatureOverrides> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (BaseFeatureOverrides.class) {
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
