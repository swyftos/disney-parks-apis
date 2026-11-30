package com.snap.camerakit.internal;

import java.util.AbstractMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fp5 extends u43 {
    public final /* synthetic */ lz5 c;

    public fp5(lz5 lz5Var) {
        this.c = lz5Var;
    }

    @Override // com.snap.camerakit.internal.lq1
    public final boolean e() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gt0.c(i, this.c.f);
        Object[] objArr = this.c.e;
        int i2 = i * 2;
        return new AbstractMap.SimpleImmutableEntry(objArr[i2], objArr[i2 + 1]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.f;
    }
}
