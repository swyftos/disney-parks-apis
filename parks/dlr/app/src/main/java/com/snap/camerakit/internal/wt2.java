package com.snap.camerakit.internal;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wt2 implements pq2 {
    public final /* synthetic */ kw0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ wb0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ wd3 e;

    public wt2(kw0 kw0Var, String str, wb0 wb0Var, String str2, wd3 wd3Var) {
        this.a = kw0Var;
        this.b = str;
        this.c = wb0Var;
        this.d = str2;
        this.e = wd3Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Map map = (Map) obj;
        vc0.j(map, "services");
        kw0 kw0Var = this.a;
        Object obj2 = map.get(kw0Var);
        if (obj2 != null || map.containsKey(kw0Var)) {
            return ((wj3) ((y56) obj2).a).A(new nj2(this.b, this.c, this.d, this.e));
        }
        throw new NoSuchElementException("Key " + kw0Var + " is missing in the map.");
    }
}
