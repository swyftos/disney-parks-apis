package gk;

import com.google.protobuf.m0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum b implements m0.c {
    RECORDING_QUALITY_UNSPECIFIED(0),
    RECORDING_QUALITY_LOW(1),
    RECORDING_QUALITY_MEDIUM(2),
    RECORDING_QUALITY_HIGH(3),
    UNRECOGNIZED(-1);

    public static final int RECORDING_QUALITY_HIGH_VALUE = 3;
    public static final int RECORDING_QUALITY_LOW_VALUE = 1;
    public static final int RECORDING_QUALITY_MEDIUM_VALUE = 2;
    public static final int RECORDING_QUALITY_UNSPECIFIED_VALUE = 0;
    private static final m0.d<b> internalValueMap = new m0.d<b>() { // from class: gk.b.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b findValueByNumber(int i) {
            return b.forNumber(i);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: gk.b$b, reason: collision with other inner class name */
    public static final class C0212b implements m0.e {
        static final m0.e a = new C0212b();

        private C0212b() {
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
            return RECORDING_QUALITY_UNSPECIFIED;
        }
        if (i == 1) {
            return RECORDING_QUALITY_LOW;
        }
        if (i == 2) {
            return RECORDING_QUALITY_MEDIUM;
        }
        if (i != 3) {
            return null;
        }
        return RECORDING_QUALITY_HIGH;
    }

    public static m0.d<b> internalGetValueMap() {
        return internalValueMap;
    }

    public static m0.e internalGetVerifier() {
        return C0212b.a;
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
