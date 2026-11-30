package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dp2 implements b56 {
    public final /* synthetic */ Set a;
    public final /* synthetic */ b56 b;

    public dp2(b56 b56Var, Set set) {
        this.a = set;
        this.b = b56Var;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        if (!(fv5Var instanceof eb5)) {
            if (!(fv5Var instanceof dl5)) {
                throw new vh3();
            }
            if (this.a.contains(((dl5) fv5Var).a)) {
                return this.b.a(fv5Var);
            }
            w44 w44Var = wk3.a;
            vc0.g(w44Var, "null cannot be cast to non-null type io.reactivex.rxjava3.core.Flowable<kotlin.collections.List<T of com.snap.camerakit.common.Flowables.emptyList>>");
            return w44Var;
        }
        Set set = this.a;
        b56 b56Var = this.b;
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(b56Var.a(new dl5((tb0) it.next())));
        }
        jj3 jj3VarR = ae2.r(arrayList, xe2.a);
        w44 w44Var2 = wk3.a;
        vc0.g(w44Var2, "null cannot be cast to non-null type io.reactivex.rxjava3.core.Flowable<kotlin.collections.List<T of com.snap.camerakit.common.Flowables.emptyList>>");
        return jj3VarR.y(w44Var2);
    }
}
