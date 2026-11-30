package com.apptentive.android.sdk.util;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class ObjectUtils {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T as(Object obj, Class<T> cls) {
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }

    public static boolean isNullOrEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }
}
