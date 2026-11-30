package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ea5 implements pq2 {
    public final /* synthetic */ fk5 a;
    public final /* synthetic */ hc b;
    public final /* synthetic */ hx c;

    public ea5(fk5 fk5Var, hc hcVar, hx hxVar) {
        this.a = fk5Var;
        this.b = hcVar;
        this.c = hxVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "request");
        return this.a.a.d().b(list, this.b, this.c);
    }
}
