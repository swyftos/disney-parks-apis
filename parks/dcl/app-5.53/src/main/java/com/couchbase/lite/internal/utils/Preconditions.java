package com.couchbase.lite.internal.utils;

import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static long assertPositive(long j, String str) {
        if (j > 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " must be >0");
    }

    public static int assertPositive(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " must be >0");
    }

    public static long assertNegative(long j, String str) {
        if (j < 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " must be <0");
    }

    public static int assertNegative(int i, String str) {
        if (i < 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " must be <0");
    }

    public static long assertNotNegative(long j, String str) {
        if (j >= 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " must be >=0");
    }

    public static int assertNotNegative(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " must be >=0");
    }

    public static long assertZero(long j, String str) {
        if (j == 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " must be 0");
    }

    public static int assertZero(int i, String str) {
        if (i == 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " must be 0");
    }

    public static long assertNotZero(long j, String str) {
        if (j != 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " must not be 0");
    }

    public static int assertNotZero(int i, String str) {
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " must not be 0");
    }

    public static int assertInt(long j, String str) {
        if (j >= -2147483648L && j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalArgumentException(str + " must be -2147483648 <= " + j + " <= 2147483647");
    }

    public static long assertUInt32(long j, String str) {
        if (j >= 0 && j < 4294967296L) {
            return j;
        }
        throw new IllegalArgumentException(str + " must be 0 <= " + j + " < 2^32");
    }

    public static <T> T assertNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException(str + " must not be null");
    }

    public static String assertNotEmpty(String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(str2 + " must not be empty");
    }

    public static <K extends Collection<T>, T> K assertNotEmpty(K k, String str) {
        if (k != null && !k.isEmpty()) {
            return k;
        }
        throw new IllegalArgumentException(str + " must not be null or empty");
    }

    public static char[] assertNotEmpty(char[] cArr, String str) {
        if (cArr != null && cArr.length > 0) {
            return cArr;
        }
        throw new IllegalArgumentException(str + " must not be empty");
    }

    public static void assertThat(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static <T> T assertThat(T t, String str, Fn.NullablePredicate<T> nullablePredicate) {
        if (nullablePredicate.test(t)) {
            return t;
        }
        throw new IllegalArgumentException(str);
    }
}
