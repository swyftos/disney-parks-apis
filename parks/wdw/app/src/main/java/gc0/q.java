package gc0;

import com.google.crypto.tink.shaded.protobuf.a1;
import java.io.IOException;

/* JADX INFO: loaded from: classes34.dex */
public final class q extends com.google.crypto.tink.shaded.protobuf.y<q, b> implements com.google.crypto.tink.shaded.protobuf.t0 {
    public static final int CIPHERTEXT_SEGMENT_SIZE_FIELD_NUMBER = 1;
    private static final q DEFAULT_INSTANCE;
    public static final int DERIVED_KEY_SIZE_FIELD_NUMBER = 2;
    public static final int HKDF_HASH_TYPE_FIELD_NUMBER = 3;
    private static volatile a1<q> PARSER;
    private int ciphertextSegmentSize_;
    private int derivedKeySize_;
    private int hkdfHashType_;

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

    public static final class b extends com.google.crypto.tink.shaded.protobuf.y.a<q, b> implements com.google.crypto.tink.shaded.protobuf.t0 {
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

        public b r(int i) {
            h();
            ((q) ((com.google.crypto.tink.shaded.protobuf.y.a) this).b).Y(i);
            return this;
        }

        public b s(int i) {
            h();
            ((q) ((com.google.crypto.tink.shaded.protobuf.y.a) this).b).Z(i);
            return this;
        }

        public b t(a0 a0Var) {
            h();
            ((q) ((com.google.crypto.tink.shaded.protobuf.y.a) this).b).a0(a0Var);
            return this;
        }

        private b() {
            super(q.DEFAULT_INSTANCE);
        }
    }

    static {
        q qVar = new q();
        DEFAULT_INSTANCE = qVar;
        com.google.crypto.tink.shaded.protobuf.y.M(q.class, qVar);
    }

    private q() {
    }

    public static q U() {
        return DEFAULT_INSTANCE;
    }

    public static b X() {
        return (b) DEFAULT_INSTANCE.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(int i) {
        this.ciphertextSegmentSize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(int i) {
        this.derivedKeySize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(a0 a0Var) {
        this.hkdfHashType_ = a0Var.getNumber();
    }

    public int T() {
        return this.ciphertextSegmentSize_;
    }

    public int V() {
        return this.derivedKeySize_;
    }

    public a0 W() {
        a0 a0VarForNumber = a0.forNumber(this.hkdfHashType_);
        return a0VarForNumber == null ? a0.UNRECOGNIZED : a0VarForNumber;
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
                return new q();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.y.E(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\f", new Object[]{"ciphertextSegmentSize_", "derivedKeySize_", "hkdfHashType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                a1<q> a1Var = PARSER;
                if (a1Var != null) {
                    return a1Var;
                }
                synchronized (q.class) {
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
