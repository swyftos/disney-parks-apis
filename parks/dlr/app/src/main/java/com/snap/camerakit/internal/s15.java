package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s15 implements pq2 {
    public final /* synthetic */ j70 a;

    public s15(j70 j70Var) {
        this.a = j70Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        Collection<di3> collection = (Collection) y56Var.a;
        ug ugVar = (ug) y56Var.b;
        if (collection.isEmpty()) {
            return new cd4(eh0.a, ugVar.a, ugVar.b);
        }
        j70 j70Var = this.a;
        ArrayList arrayList = new ArrayList(collection.size());
        for (di3 di3Var : collection) {
            zw zwVar = j70Var.e;
            vc0.i(di3Var, "it");
            arrayList.add((t) zwVar.a(di3Var, ugVar.b));
        }
        return new cd4(wy4.r(arrayList), ugVar.a, ugVar.b);
    }
}
