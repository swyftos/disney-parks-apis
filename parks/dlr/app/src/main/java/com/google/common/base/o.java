package com.google.common.base;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class o extends j {
    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
