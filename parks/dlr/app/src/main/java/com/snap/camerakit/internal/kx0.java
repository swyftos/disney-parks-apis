package com.snap.camerakit.internal;

import java.util.AbstractCollection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class kx0 {
    public static int[] a(AbstractCollection abstractCollection) {
        if (abstractCollection instanceof dn0) {
            return ((dn0) abstractCollection).a();
        }
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }
}
