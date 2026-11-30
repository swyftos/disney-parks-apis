package gc0;

import com.google.crypto.tink.shaded.protobuf.a1;
import java.io.IOException;

/* JADX INFO: loaded from: classes34.dex */
public final class a extends com.google.crypto.tink.shaded.protobuf.y<a, b> implements com.google.crypto.tink.shaded.protobuf.t0 {
    private static final a DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile a1<a> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.google.crypto.tink.shaded.protobuf.h keyValue_ = com.google.crypto.tink.shaded.protobuf.h.b;
    private c params_;
    private int version_;

    /* JADX INFO: renamed from: gc0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0033a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.y.f.values().length];
            a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.google.crypto.tink.shaded.protobuf.y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.google.crypto.tink.shaded.protobuf.y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.google.crypto.tink.shaded.protobuf.y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.google.crypto.tink.shaded.protobuf.y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.google.crypto.tink.shaded.protobuf.y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.google.crypto.tink.shaded.protobuf.y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends com.google.crypto.tink.shaded.protobuf.y.a<a, b> implements com.google.crypto.tink.shaded.protobuf.t0 {
        /* synthetic */ b(C0033a c0033a) {
            this();
        }

        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0.a A1(com.google.crypto.tink.shaded.protobuf.i iVar, com.google.crypto.tink.shaded.protobuf.p pVar) throws IOException {
            return super.m(iVar, pVar);
        }

        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0.a J1(com.google.crypto.tink.shaded.protobuf.s0 s0Var) {
            return super/*com.google.crypto.tink.shaded.protobuf.a.a*/.c(s0Var);
        }

        protected /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.a.a b(com.google.crypto.tink.shaded.protobuf.a aVar) {
            return super.k((com.google.crypto.tink.shaded.protobuf.y) aVar);
        }

        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0 build() {
            return super.e();
        }

        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0 buildPartial() {
            return super.f();
        }

        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return super.g();
        }

        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0 getDefaultInstanceForType() {
            return super.j();
        }

        public b r(com.google.crypto.tink.shaded.protobuf.h hVar) {
            h();
            ((a) ((com.google.crypto.tink.shaded.protobuf.y.a) this).b).Y(hVar);
            return this;
        }

        public b s(c cVar) {
            h();
            ((a) ((com.google.crypto.tink.shaded.protobuf.y.a) this).b).Z(cVar);
            return this;
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        com.google.crypto.tink.shaded.protobuf.y.M(a.class, aVar);
    }

    private a() {
    }

    public static b V() {
        return (b) DEFAULT_INSTANCE.n();
    }

    public static a W(com.google.crypto.tink.shaded.protobuf.h hVar, com.google.crypto.tink.shaded.protobuf.p pVar) throws com.google.crypto.tink.shaded.protobuf.b0 {
        return (a) com.google.crypto.tink.shaded.protobuf.y.G(DEFAULT_INSTANCE, hVar, pVar);
    }

    public static a1<a> X() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(com.google.crypto.tink.shaded.protobuf.h hVar) {
        hVar.getClass();
        this.keyValue_ = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(c cVar) {
        cVar.getClass();
        this.params_ = cVar;
        this.bitField0_ |= 1;
    }

    public com.google.crypto.tink.shaded.protobuf.h S() {
        return this.keyValue_;
    }

    public c T() {
        c cVar = this.params_;
        return cVar == null ? c.R() : cVar;
    }

    public int U() {
        return this.version_;
    }

    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0 getDefaultInstanceForType() {
        return super.u();
    }

    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0.a newBuilderForType() {
        return super.D();
    }

    protected final Object r(com.google.crypto.tink.shaded.protobuf.y.f fVar, Object obj, Object obj2) {
        com.google.crypto.tink.shaded.protobuf.y.b bVar;
        int i = C0033a.a[fVar.ordinal()];
        C0033a c0033a = null;
        switch (i) {
            case 1:
                return new a();
            case 2:
                return new b(c0033a);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.y.E(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"bitField0_", "version_", "keyValue_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a1<a> a1Var = PARSER;
                if (a1Var != null) {
                    return a1Var;
                }
                synchronized (a.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new com.google.crypto.tink.shaded.protobuf.y.b(DEFAULT_INSTANCE);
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

    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.s0.a toBuilder() {
        return super.O();
    }
}
