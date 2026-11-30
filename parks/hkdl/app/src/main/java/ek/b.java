package ek;

import com.google.protobuf.z;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public enum b implements z.c {
    RECORDING_QUALITY_UNSPECIFIED(0),
    RECORDING_QUALITY_LOW(1),
    RECORDING_QUALITY_MEDIUM(2),
    RECORDING_QUALITY_HIGH(3),
    UNRECOGNIZED(-1);

    public static final int RECORDING_QUALITY_HIGH_VALUE = 3;
    public static final int RECORDING_QUALITY_LOW_VALUE = 1;
    public static final int RECORDING_QUALITY_MEDIUM_VALUE = 2;
    public static final int RECORDING_QUALITY_UNSPECIFIED_VALUE = 0;
    private static final z.d<b> internalValueMap = new z.d<b>() { // from class: ek.b.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b findValueByNumber(int i) {
            return b.forNumber(i);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: ek.b$b, reason: collision with other inner class name */
    public static final class C0129b implements z.e {
        static final z.e a = new C0129b();

        private C0129b() {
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

    public static z.d<b> internalGetValueMap() {
        return internalValueMap;
    }

    public static z.e internalGetVerifier() {
        return C0129b.a;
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
