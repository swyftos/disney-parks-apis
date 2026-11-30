package com.snap.camerakit.internal;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xa0 implements pq2 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ sv0 b;

    public xa0(Object obj, sv0 sv0Var) {
        this.a = obj;
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        vc0.j(obj, "it");
        Set set = (Set) this.a;
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((tb0) it.next()).a);
        }
        return ep4.f(new ef5(this.b, hashSet)).k(((a5) this.b.d).g).e(obj);
    }
}
