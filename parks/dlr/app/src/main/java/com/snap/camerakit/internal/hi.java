package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hi implements pq2 {
    public final /* synthetic */ List a;

    public hi(List list) {
        this.a = list;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.j(objArr, "collected");
        if (objArr.length == 0) {
            return new y56(Boolean.FALSE, this.a);
        }
        r90 r90Var = fu0.a;
        String string = Arrays.toString(objArr);
        vc0.i(string, "toString(this)");
        boolean z = false;
        r90Var.a("DefaultLensPrefetcher", "Collected statuses: ".concat(string), new Object[0]);
        for (Object obj2 : objArr) {
            if (!vc0.f(obj2, nt3.a)) {
                return new y56(Boolean.valueOf(z), this.a);
            }
        }
        z = true;
        return new y56(Boolean.valueOf(z), this.a);
    }
}
