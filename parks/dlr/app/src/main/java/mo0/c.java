package mo0;

import com.google.protobuf.m0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public enum c implements m0.c {
    DIRECT(0),
    HTTP(1),
    HTTPS(2);

    public static final int DIRECT_VALUE = 0;
    public static final int HTTPS_VALUE = 2;
    public static final int HTTP_VALUE = 1;
    private static final m0.d<c> internalValueMap = new m0.d<c>() { // from class: mo0.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c findValueByNumber(int i) {
            return c.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements m0.e {
        static final m0.e a = new b();

        private b() {
        }

        public boolean a(int i) {
            return c.forNumber(i) != null;
        }
    }

    c(int i) {
        this.value = i;
    }

    public static c forNumber(int i) {
        if (i == 0) {
            return DIRECT;
        }
        if (i == 1) {
            return HTTP;
        }
        if (i != 2) {
            return null;
        }
        return HTTPS;
    }

    public static m0.d<c> internalGetValueMap() {
        return internalValueMap;
    }

    public static m0.e internalGetVerifier() {
        return b.a;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static c valueOf(int i) {
        return forNumber(i);
    }
}
