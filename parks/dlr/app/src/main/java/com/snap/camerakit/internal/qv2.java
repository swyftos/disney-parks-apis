package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qv2 implements lk {
    public final Set a;

    public qv2(lk... lkVarArr) {
        Set setSingleton;
        int length = lkVarArr.length;
        if (length == 0) {
            setSingleton = d30.a;
        } else if (length != 1) {
            setSingleton = (Set) me2.f(lkVarArr, new LinkedHashSet(i45.a(lkVarArr.length)));
        } else {
            setSingleton = Collections.singleton(lkVarArr[0]);
            vc0.i(setSingleton, "singleton(element)");
        }
        this.a = setSingleton;
        if (setSingleton.isEmpty()) {
            throw new IllegalArgumentException("Provided configurationRepositories must be non-empty");
        }
    }

    @Override // com.snap.camerakit.internal.lk
    public final q0 a(v36 v36Var) {
        vc0.j(v36Var, "fallbackPolicy");
        Set set = this.a;
        ArrayList arrayList = new ArrayList(t26.e(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((lk) it.next()).a(vt5.a));
        }
        return new fb2(this, arrayList, v36Var);
    }

    @Override // com.snap.camerakit.internal.lk
    public final ha read() {
        Set set = this.a;
        ArrayList arrayList = new ArrayList(t26.e(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((lk) it.next()).read());
        }
        return new hl2(this, arrayList);
    }
}
