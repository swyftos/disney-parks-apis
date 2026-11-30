package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b51 extends va0 {
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        ArrayList arrayList = new ArrayList();
        yx4Var.P();
        while (yx4Var.n0()) {
            try {
                arrayList.add(Integer.valueOf(yx4Var.v0()));
            } catch (NumberFormatException e) {
                throw new sr5(e);
            }
        }
        yx4Var.d0();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i = 0; i < size; i++) {
            atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
        }
        return atomicIntegerArray;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        jd0Var.K();
        int length = atomicIntegerArray.length();
        for (int i = 0; i < length; i++) {
            jd0Var.u(atomicIntegerArray.get(i));
        }
        jd0Var.P();
    }
}
