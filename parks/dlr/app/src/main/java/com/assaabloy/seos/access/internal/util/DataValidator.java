package com.assaabloy.seos.access.internal.util;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class DataValidator {
    private DataValidator() {
    }

    public static void between(int i, int i2, int i3, String str) {
        if (i < i2 || i > i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" must be between ");
            sb.append(i2);
            sb.append(" and ");
            sb.append(i3);
            sb.append(", got value: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static void contains(Collection<?> collection, Object obj, String str) {
        if (collection.contains(obj)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" is missing required value ");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void containsAll(Collection<?> collection, Collection<?> collection2, String str) {
        Iterator<?> it = collection2.iterator();
        while (it.hasNext()) {
            contains(collection, it.next(), str);
        }
    }

    public static <T> void containsKey(Map<T, ?> map, T t, String str, String str2) {
        if (map.containsKey(t)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" is missing required value ");
        sb.append(str2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void endsWith(byte[] bArr, byte[] bArr2, String str) {
        for (int i = 1; i <= bArr2.length; i++) {
            if (bArr[bArr.length - i] != bArr2[bArr2.length - i]) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" data invalid");
                throw new IllegalArgumentException(sb.toString());
            }
        }
    }

    public static void isNull(Object obj, String str) {
        if (obj == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" must not be set");
        throw new IllegalArgumentException(sb.toString());
    }

    public static void length(byte[] bArr, int i, String str) {
        notNull(bArr, str);
        if (bArr.length == i) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" must be ");
        sb.append(i);
        sb.append(" bytes");
        throw new IllegalArgumentException(sb.toString());
    }

    public static void notEmpty(String str, String str2) {
        if (str == null || str.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" is empty");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static void notNegative(long j, String str) {
        if (j >= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" must be a positive number");
        throw new IllegalArgumentException(sb.toString());
    }

    public static void notNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" is required");
        throw new IllegalArgumentException(sb.toString());
    }

    public static void ofEqualSize(Collection<?> collection, Collection<?> collection2, String str, String str2) {
        if (collection == null || collection2 == null || collection.size() == collection2.size()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" must be of equal size as ");
        sb.append(str2);
        sb.append(" (");
        sb.append(collection2.size());
        sb.append("), got value: ");
        sb.append(collection.size());
        throw new IllegalArgumentException(sb.toString());
    }

    public static void startsWith(byte[] bArr, byte[] bArr2, String str) {
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" data invalid");
                throw new IllegalArgumentException(sb.toString());
            }
        }
    }

    public static void validateLength(String str, int i, int i2, String str2) {
        notEmpty(str, str2);
        if (str.length() > i2 || str.length() < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" must be between ");
            sb.append(i);
            sb.append(" and ");
            sb.append(i2);
            sb.append(" characters");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public final <T> void elementsInCollection(Collection<T> collection, Collection<T> collection2, String str) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            inCollection(it.next(), collection2, str);
        }
    }

    public final <T> void inCollection(T t, Collection<T> collection, String str) {
        if (collection.contains(t)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" is invalid. Valid values are ");
        sb.append(collection.toString());
        throw new IllegalArgumentException(sb.toString());
    }

    public static void notEmpty(byte[] bArr, String str) {
        notNull(bArr, str);
        if (bArr.length != 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" is empty");
        throw new IllegalArgumentException(sb.toString());
    }

    public static void length(byte[] bArr, int i, int i2, String str) {
        notNull(bArr, str);
        if (bArr.length > i2 || bArr.length < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" must be between ");
            sb.append(i);
            sb.append(" and ");
            sb.append(i2);
            sb.append(" bytes");
            throw new IllegalArgumentException(sb.toString());
        }
    }
}
