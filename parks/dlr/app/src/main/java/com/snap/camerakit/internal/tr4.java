package com.snap.camerakit.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tr4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf = Integer.valueOf(((gp0) obj).m);
        Integer numValueOf2 = Integer.valueOf(((gp0) obj2).m);
        if (numValueOf == numValueOf2) {
            return 0;
        }
        return numValueOf.compareTo(numValueOf2);
    }
}
