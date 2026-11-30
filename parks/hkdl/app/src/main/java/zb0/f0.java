package zb0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public enum f0 implements com.google.crypto.tink.shaded.protobuf.a0.c {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final com.google.crypto.tink.shaded.protobuf.a0.d<f0> internalValueMap = new com.google.crypto.tink.shaded.protobuf.a0.d<f0>() { // from class: zb0.f0.a
        @Override // com.google.crypto.tink.shaded.protobuf.a0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f0 findValueByNumber(int i) {
            return f0.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements com.google.crypto.tink.shaded.protobuf.a0.e {
        static final com.google.crypto.tink.shaded.protobuf.a0.e a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a0.e
        public boolean a(int i) {
            return f0.forNumber(i) != null;
        }
    }

    f0(int i) {
        this.value = i;
    }

    public static f0 forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_STATUS;
        }
        if (i == 1) {
            return ENABLED;
        }
        if (i == 2) {
            return DISABLED;
        }
        if (i != 3) {
            return null;
        }
        return DESTROYED;
    }

    public static com.google.crypto.tink.shaded.protobuf.a0.d<f0> internalGetValueMap() {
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
    public static f0 valueOf(int i) {
        return forNumber(i);
    }
}
