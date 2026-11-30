package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ug0 implements pq2 {
    public final /* synthetic */ eb1 a;

    public ug0(eb1 eb1Var) {
        this.a = eb1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object objA = this.a.b.a(new Object[]{obj});
        Objects.requireNonNull(objA, "The zipper returned a null value");
        return objA;
    }
}
