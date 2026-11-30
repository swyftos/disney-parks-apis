package com.snap.camerakit.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yi3 implements Comparator {
    public final /* synthetic */ rs3 a;

    public yi3(rs3 rs3Var) {
        this.a = rs3Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iA = this.a.a(obj) - this.a.a(obj2);
        return iA != 0 ? iA : obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
