package com.disney.messaging.mobile.android.lib.util;

/* JADX INFO: loaded from: classes3.dex */
public class ObjectUtils {
    private ObjectUtils() {
    }

    public static <T> T requireNonNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static <T> T requireNonNull(T t) {
        if (t != null) {
            return t;
        }
        throw null;
    }
}
