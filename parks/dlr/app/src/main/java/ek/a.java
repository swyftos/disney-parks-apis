package ek;

import com.google.protobuf.m0;

/* JADX INFO: loaded from: classes13.dex */
public enum a implements m0.c {
    OS_UNSPECIFIED(0),
    OS_IOS(1),
    OS_ANDROID(2),
    UNRECOGNIZED(-1);

    public static final int OS_ANDROID_VALUE = 2;
    public static final int OS_IOS_VALUE = 1;
    public static final int OS_UNSPECIFIED_VALUE = 0;
    private static final m0.d<a> internalValueMap = new m0.d<a>() { // from class: ek.a.a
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
            return OS_UNSPECIFIED;
        }
        if (i == 1) {
            return OS_IOS;
        }
        if (i != 2) {
            return null;
        }
        return OS_ANDROID;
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
