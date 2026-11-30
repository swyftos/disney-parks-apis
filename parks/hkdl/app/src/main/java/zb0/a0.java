package zb0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public enum a0 implements com.google.crypto.tink.shaded.protobuf.a0.c {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA224_VALUE = 5;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;
    private static final com.google.crypto.tink.shaded.protobuf.a0.d<a0> internalValueMap = new com.google.crypto.tink.shaded.protobuf.a0.d<a0>() { // from class: zb0.a0.a
        @Override // com.google.crypto.tink.shaded.protobuf.a0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a0 findValueByNumber(int i) {
            return a0.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements com.google.crypto.tink.shaded.protobuf.a0.e {
        static final com.google.crypto.tink.shaded.protobuf.a0.e a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a0.e
        public boolean a(int i) {
            return a0.forNumber(i) != null;
        }
    }

    a0(int i) {
        this.value = i;
    }

    public static a0 forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_HASH;
        }
        if (i == 1) {
            return SHA1;
        }
        if (i == 2) {
            return SHA384;
        }
        if (i == 3) {
            return SHA256;
        }
        if (i == 4) {
            return SHA512;
        }
        if (i != 5) {
            return null;
        }
        return SHA224;
    }

    public static com.google.crypto.tink.shaded.protobuf.a0.d<a0> internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.crypto.tink.shaded.protobuf.a0.e internalGetVerifier() {
        return b.a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static a0 valueOf(int i) {
        return forNumber(i);
    }
}
