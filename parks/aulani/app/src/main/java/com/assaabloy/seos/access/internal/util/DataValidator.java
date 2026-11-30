package com.assaabloy.seos.access.internal.util;

import com.android.tools.r8.GeneratedOutlineSupport;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DataValidator {
    private DataValidator() {
    }

    public static void between(int i, int i2, int i3, String str) {
        if (i < i2 || i > i3) {
            throw new IllegalArgumentException(str + " must be between " + i2 + " and " + i3 + ", got value: " + i);
        }
    }

    public static void contains(Collection<?> collection, Object obj, String str) {
        if (!collection.contains(obj)) {
            throw new IllegalArgumentException(str + " is missing required value " + obj);
        }
    }

    public static void containsAll(Collection<?> collection, Collection<?> collection2, String str) {
        Iterator<?> it = collection2.iterator();
        while (it.hasNext()) {
            contains(collection, it.next(), str);
        }
    }

    public static <T> void containsKey(Map<T, ?> map, T t, String str, String str2) {
        if (!map.containsKey(t)) {
            throw new IllegalArgumentException(str + " is missing required value " + str2);
        }
    }

    public static void endsWith(byte[] bArr, byte[] bArr2, String str) {
        for (int i = 1; i <= bArr2.length; i++) {
            if (bArr[bArr.length - i] != bArr2[bArr2.length - i]) {
                throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " data invalid"));
            }
        }
    }

    public static void isNull(Object obj, String str) {
        if (obj != null) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " must not be set"));
        }
    }

    public static void length(byte[] bArr, int i, int i2, String str) {
        notNull(bArr, str);
        if (bArr.length > i2 || bArr.length < i) {
            throw new IllegalArgumentException(str + " must be between " + i + " and " + i2 + " bytes");
        }
    }

    public static void length(byte[] bArr, int i, String str) {
        notNull(bArr, str);
        if (bArr.length != i) {
            throw new IllegalArgumentException(str + " must be " + i + " bytes");
        }
    }

    public static void notEmpty(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str2, " is empty"));
        }
    }

    public static void notEmpty(byte[] bArr, String str) {
        notNull(bArr, str);
        if (bArr.length == 0) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " is empty"));
        }
    }

    public static void notNegative(long j, String str) {
        if (j < 0) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " must be a positive number"));
        }
    }

    public static void notNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " is required"));
        }
    }

    public static void ofEqualSize(Collection<?> collection, Collection<?> collection2, String str, String str2) {
        if (collection != null && collection2 != null && collection.size() != collection2.size()) {
            throw new IllegalArgumentException(str + " must be of equal size as " + str2 + " (" + collection2.size() + "), got value: " + collection.size());
        }
    }

    public static void startsWith(byte[] bArr, byte[] bArr2, String str) {
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                throw new IllegalArgumentException(GeneratedOutlineSupport.outline0(str, " data invalid"));
            }
        }
    }

    public static void validateLength(String str, int i, int i2, String str2) {
        notEmpty(str, str2);
        if (str.length() > i2 || str.length() < i) {
            throw new IllegalArgumentException(str2 + " must be between " + i + " and " + i2 + " characters");
        }
    }

    public <T> void elementsInCollection(Collection<T> collection, Collection<T> collection2, String str) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            inCollection(it.next(), collection2, str);
        }
    }

    public <T> void inCollection(T t, Collection<T> collection, String str) {
        if (!collection.contains(t)) {
            throw new IllegalArgumentException(str + " is invalid. Valid values are " + collection.toString());
        }
    }
}
