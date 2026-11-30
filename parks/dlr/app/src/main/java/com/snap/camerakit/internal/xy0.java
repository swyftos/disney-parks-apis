package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xy0 implements pq2 {
    public static final xy0 a = new xy0();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object next;
        Object[] objArr = (Object[]) obj;
        vc0.j(objArr, "optionalResponses");
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj2 : objArr) {
            vc0.g(obj2, "null cannot be cast to non-null type com.google.common.base.Optional<com.snap.camerakit.lenses.core.ResourceResponse>");
            arrayList.add((ur0) obj2);
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ur0) next).d());
        ur0 ur0Var = (ur0) next;
        return ur0Var == null ? qi1.a : ur0Var;
    }
}
