package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s12 implements pq2 {
    public static final s12 a = new s12();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object[] objArr = (Object[]) obj;
        vc0.j(objArr, "collected");
        if (objArr.length == 0) {
            return y7.a;
        }
        if (objArr.length == 1) {
            if (objArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            Object obj2 = objArr[0];
            vc0.g(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.snap.camerakit.lenses.lens.Lens>");
            return (List) obj2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : objArr) {
            vc0.g(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.snap.camerakit.lenses.lens.Lens>");
            if (!((List) obj3).isEmpty()) {
                arrayList.addAll((Collection) obj3);
            }
        }
        return arrayList;
    }
}
