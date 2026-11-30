package gc0;

import com.google.crypto.tink.shaded.protobuf.a1;
import java.io.IOException;

/* JADX INFO: loaded from: classes34.dex */
public final class r extends com.google.crypto.tink.shaded.protobuf.y<r, b> implements com.google.crypto.tink.shaded.protobuf.t0 {
    private static final r DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile a1<r> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.h keyValue_ = com.google.crypto.tink.shaded.protobuf.h.b;
    private int version_;

    static /* synthetic */ class a {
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

    public static final class b extends com.google.crypto.tink.shaded.protobuf.y.a<r, b> implements com.google.crypto.tink.shaded.protobuf.t0 {
        /* synthetic */ b(a aVar) {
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
            ((r) ((com.google.crypto.tink.shaded.protobuf.y.a) this).b).W(hVar);
            return this;
        }

        private b() {
            super(r.DEFAULT_INSTANCE);
        }
    }

    static {
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        com.google.crypto.tink.shaded.protobuf.y.M(r.class, rVar);
    }

    private r() {
    }

    public static b T() {
        return (b) DEFAULT_INSTANCE.n();
    }

    public static r U(com.google.crypto.tink.shaded.protobuf.h hVar, com.google.crypto.tink.shaded.protobuf.p pVar) throws com.google.crypto.tink.shaded.protobuf.b0 {
        return (r) com.google.crypto.tink.shaded.protobuf.y.G(DEFAULT_INSTANCE, hVar, pVar);
    }

    public static a1<r> V() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(com.google.crypto.tink.shaded.protobuf.h hVar) {
        hVar.getClass();
        this.keyValue_ = hVar;
    }

    public com.google.crypto.tink.shaded.protobuf.h R() {
        return this.keyValue_;
    }

    public int S() {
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
        int i = a.a[fVar.ordinal()];
        a aVar = null;
        switch (i) {
            case 1:
                return new r();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.y.E(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a1<r> a1Var = PARSER;
                if (a1Var != null) {
                    return a1Var;
                }
                synchronized (r.class) {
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
