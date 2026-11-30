package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u83 implements Iterable, y12 {
    public final /* synthetic */ Object[] a;

    public u83(Object[] objArr) {
        this.a = objArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Object[] objArr = this.a;
        vc0.j(objArr, "array");
        return new mq0(objArr);
    }
}
