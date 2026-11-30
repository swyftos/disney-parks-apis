package zb0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public enum o0 implements com.google.crypto.tink.shaded.protobuf.a0.c {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    WITH_ID_REQUIREMENT(5),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    public static final int WITH_ID_REQUIREMENT_VALUE = 5;
    private static final com.google.crypto.tink.shaded.protobuf.a0.d<o0> internalValueMap = new com.google.crypto.tink.shaded.protobuf.a0.d<o0>() { // from class: zb0.o0.a
        @Override // com.google.crypto.tink.shaded.protobuf.a0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public o0 findValueByNumber(int i) {
            return o0.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements com.google.crypto.tink.shaded.protobuf.a0.e {
        static final com.google.crypto.tink.shaded.protobuf.a0.e a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a0.e
        public boolean a(int i) {
            return o0.forNumber(i) != null;
        }
    }

    o0(int i) {
        this.value = i;
    }

    public static o0 forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i == 1) {
            return TINK;
        }
        if (i == 2) {
            return LEGACY;
        }
        if (i == 3) {
            return RAW;
        }
        if (i == 4) {
            return CRUNCHY;
        }
        if (i != 5) {
            return null;
        }
        return WITH_ID_REQUIREMENT;
    }

    public static com.google.crypto.tink.shaded.protobuf.a0.d<o0> internalGetValueMap() {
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
    public static o0 valueOf(int i) {
        return forNumber(i);
    }
}
