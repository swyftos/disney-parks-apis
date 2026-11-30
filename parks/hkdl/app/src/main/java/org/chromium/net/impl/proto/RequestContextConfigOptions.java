package org.chromium.net.impl.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.r0;
import com.google.protobuf.y0;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class RequestContextConfigOptions extends GeneratedMessageLite<RequestContextConfigOptions, b> implements r0 {
    public static final int BROTLI_ENABLED_FIELD_NUMBER = 6;
    public static final int BYPASS_PUBLIC_KEY_PINNING_FOR_LOCAL_TRUST_ANCHORS_FIELD_NUMBER = 13;
    private static final RequestContextConfigOptions DEFAULT_INSTANCE;
    public static final int DISABLE_CACHE_FIELD_NUMBER = 7;
    public static final int ENABLE_NETWORK_QUALITY_ESTIMATOR_FIELD_NUMBER = 12;
    public static final int EXPERIMENTAL_OPTIONS_FIELD_NUMBER = 10;
    public static final int HTTP2_ENABLED_FIELD_NUMBER = 5;
    public static final int HTTP_CACHE_MAX_SIZE_FIELD_NUMBER = 9;
    public static final int HTTP_CACHE_MODE_FIELD_NUMBER = 8;
    public static final int MOCK_CERT_VERIFIER_FIELD_NUMBER = 11;
    public static final int NETWORK_THREAD_PRIORITY_FIELD_NUMBER = 14;
    private static volatile y0<RequestContextConfigOptions> PARSER = null;
    public static final int PROXY_OPTIONS_FIELD_NUMBER = 15;
    public static final int QUIC_DEFAULT_USER_AGENT_ID_FIELD_NUMBER = 4;
    public static final int QUIC_ENABLED_FIELD_NUMBER = 3;
    public static final int STORAGE_PATH_FIELD_NUMBER = 2;
    public static final int USER_AGENT_FIELD_NUMBER = 1;
    private int bitField0_;
    private boolean brotliEnabled_;
    private boolean bypassPublicKeyPinningForLocalTrustAnchors_;
    private boolean disableCache_;
    private boolean enableNetworkQualityEstimator_;
    private boolean http2Enabled_;
    private long httpCacheMaxSize_;
    private int httpCacheMode_;
    private long mockCertVerifier_;
    private int networkThreadPriority_;
    private ProxyOptions proxyOptions_;
    private boolean quicEnabled_;
    private String userAgent_ = "";
    private String storagePath_ = "";
    private String quicDefaultUserAgentId_ = "";
    private String experimentalOptions_ = "";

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

    public static final class b extends GeneratedMessageLite.a<RequestContextConfigOptions, b> implements r0 {
        public b C(int i) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).y(i);
            return this;
        }

        public b D(long j) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).z(j);
            return this;
        }

        public b E(int i) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).B(i);
            return this;
        }

        public b G(String str) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).C(str);
            return this;
        }

        public b H(boolean z) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).D(z);
            return this;
        }

        public b I(String str) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).E(str);
            return this;
        }

        public b J(String str) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).F(str);
            return this;
        }

        public b t(boolean z) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).r(z);
            return this;
        }

        public b u(boolean z) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).s(z);
            return this;
        }

        public b v(boolean z) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).t(z);
            return this;
        }

        public b w(boolean z) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).u(z);
            return this;
        }

        public b x(String str) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).v(str);
            return this;
        }

        public b y(boolean z) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).w(z);
            return this;
        }

        public b z(long j) {
            k();
            ((RequestContextConfigOptions) ((GeneratedMessageLite.a) this).b).x(j);
            return this;
        }

        private b() {
            super(RequestContextConfigOptions.DEFAULT_INSTANCE);
        }
    }

    static {
        RequestContextConfigOptions requestContextConfigOptions = new RequestContextConfigOptions();
        DEFAULT_INSTANCE = requestContextConfigOptions;
        GeneratedMessageLite.registerDefaultInstance(RequestContextConfigOptions.class, requestContextConfigOptions);
    }

    private RequestContextConfigOptions() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i) {
        this.bitField0_ |= ConstantsKt.DEFAULT_BUFFER_SIZE;
        this.networkThreadPriority_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(String str) {
        str.getClass();
        this.bitField0_ |= 8;
        this.quicDefaultUserAgentId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(boolean z) {
        this.bitField0_ |= 4;
        this.quicEnabled_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.storagePath_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.userAgent_ = str;
    }

    public static b q() {
        return (b) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(boolean z) {
        this.bitField0_ |= 32;
        this.brotliEnabled_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(boolean z) {
        this.bitField0_ |= ConstantsKt.DEFAULT_BLOCK_SIZE;
        this.bypassPublicKeyPinningForLocalTrustAnchors_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(boolean z) {
        this.bitField0_ |= 64;
        this.disableCache_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(boolean z) {
        this.bitField0_ |= 2048;
        this.enableNetworkQualityEstimator_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(String str) {
        str.getClass();
        this.bitField0_ |= ConstantsKt.MINIMUM_BLOCK_SIZE;
        this.experimentalOptions_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z) {
        this.bitField0_ |= 16;
        this.http2Enabled_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(long j) {
        this.bitField0_ |= 256;
        this.httpCacheMaxSize_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(int i) {
        this.bitField0_ |= 128;
        this.httpCacheMode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(long j) {
        this.bitField0_ |= 1024;
        this.mockCertVerifier_ = j;
    }

    protected final Object dynamicMethod(GeneratedMessageLite.e eVar, Object obj, Object obj2) {
        GeneratedMessageLite.b bVar;
        switch (a.a[eVar.ordinal()]) {
            case 1:
                return new RequestContextConfigOptions();
            case 2:
                return new b();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဈ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bင\u0007\tဂ\b\nဈ\t\u000bဂ\n\fဇ\u000b\rဇ\f\u000eင\r\u000fဉ\u000e", new Object[]{"bitField0_", "userAgent_", "storagePath_", "quicEnabled_", "quicDefaultUserAgentId_", "http2Enabled_", "brotliEnabled_", "disableCache_", "httpCacheMode_", "httpCacheMaxSize_", "experimentalOptions_", "mockCertVerifier_", "enableNetworkQualityEstimator_", "bypassPublicKeyPinningForLocalTrustAnchors_", "networkThreadPriority_", "proxyOptions_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<RequestContextConfigOptions> y0Var = PARSER;
                if (y0Var != null) {
                    return y0Var;
                }
                synchronized (RequestContextConfigOptions.class) {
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
