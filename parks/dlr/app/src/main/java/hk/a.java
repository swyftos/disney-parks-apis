package hk;

import com.google.protobuf.m0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum a implements m0.c {
    PLATFORM_UNSPECIFIED(0),
    PLATFORM_IOS(1),
    PLATFORM_ANDROID(2),
    PLATFORM_WEB(3),
    UNRECOGNIZED(-1);

    public static final int PLATFORM_ANDROID_VALUE = 2;
    public static final int PLATFORM_IOS_VALUE = 1;
    public static final int PLATFORM_UNSPECIFIED_VALUE = 0;
    public static final int PLATFORM_WEB_VALUE = 3;
    private static final m0.d<a> internalValueMap = new m0.d<a>() { // from class: hk.a.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a findValueByNumber(int i) {
            return a.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements m0.e {
        static final m0.e a = new b();

        private b() {
        }

        public boolean a(int i) {
            return a.forNumber(i) != null;
        }
    }

    a(int i) {
        this.value = i;
    }

    public static a forNumber(int i) {
        if (i == 0) {
            return PLATFORM_UNSPECIFIED;
        }
        if (i == 1) {
            return PLATFORM_IOS;
        }
        if (i == 2) {
            return PLATFORM_ANDROID;
        }
        if (i != 3) {
            return null;
        }
        return PLATFORM_WEB;
    }

    public static m0.d<a> internalGetValueMap() {
        return internalValueMap;
    }

    public static m0.e internalGetVerifier() {
        return b.a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static a valueOf(int i) {
        return forNumber(i);
    }
}
