package ek;

import com.google.protobuf.z;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public enum a implements z.c {
    NETWORK_STATUS_UNSPECIFIED(0),
    NETWORK_STATUS_OFFLINE(1),
    NETWORK_STATUS_WIFI(2),
    NETWORK_STATUS_CELLULAR(3),
    UNRECOGNIZED(-1);

    public static final int NETWORK_STATUS_CELLULAR_VALUE = 3;
    public static final int NETWORK_STATUS_OFFLINE_VALUE = 1;
    public static final int NETWORK_STATUS_UNSPECIFIED_VALUE = 0;
    public static final int NETWORK_STATUS_WIFI_VALUE = 2;
    private static final z.d<a> internalValueMap = new z.d<a>() { // from class: ek.a.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a findValueByNumber(int i) {
            return a.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements z.e {
        static final z.e a = new b();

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
            return NETWORK_STATUS_UNSPECIFIED;
        }
        if (i == 1) {
            return NETWORK_STATUS_OFFLINE;
        }
        if (i == 2) {
            return NETWORK_STATUS_WIFI;
        }
        if (i != 3) {
            return null;
        }
        return NETWORK_STATUS_CELLULAR;
    }

    public static z.d<a> internalGetValueMap() {
        return internalValueMap;
    }

    public static z.e internalGetVerifier() {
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
