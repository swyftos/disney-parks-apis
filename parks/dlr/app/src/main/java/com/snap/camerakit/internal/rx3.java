package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rx3 extends va0 {
    public final /* synthetic */ va0 a;

    public rx3(va0 va0Var) {
        this.a = va0Var;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        yx4Var.P();
        while (yx4Var.n0()) {
            arrayList.add(Long.valueOf(((Number) this.a.a(yx4Var)).longValue()));
        }
        yx4Var.d0();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        jd0Var.K();
        int length = atomicLongArray.length();
        for (int i = 0; i < length; i++) {
            this.a.b(jd0Var, Long.valueOf(atomicLongArray.get(i)));
        }
        jd0Var.P();
    }
}
