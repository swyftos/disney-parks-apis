package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class gt0 {
    public static Object a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(str));
    }

    public static String b(String str, int i, int i2) {
        if (i < 0) {
            return yv3.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return yv3.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(ue5.a(i2, "negative size: "));
    }

    public static void c(int i, int i2) {
        String strA;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strA = yv3.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(ue5.a(i2, "negative size: "));
                }
                strA = yv3.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void d(int i, int i2, int i3) {
        String strB;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strB = b("start index", i, i3);
            } else {
                strB = (i2 < 0 || i2 > i3) ? b("end index", i2, i3) : yv3.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static void e(Object obj, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(yv3.a(str, obj));
        }
    }

    public static void f(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void g(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(b("index", i, i2));
        }
    }

    public static void h(Object obj, String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(yv3.a(str, obj));
        }
    }
}
