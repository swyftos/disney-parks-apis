package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xx0 implements pq2 {
    public final /* synthetic */ fv3 a;
    public final /* synthetic */ Map b;

    public xx0(fv3 fv3Var, Map map) {
        this.a = fv3Var;
        this.b = map;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ep4 ep4Var;
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        Class cls = (Class) y56Var.a;
        Boolean bool = (Boolean) y56Var.b;
        bool.getClass();
        fv3 fv3Var = this.a;
        vc0.i(cls, "clazz");
        return (!((Boolean) fv3Var.a(cls, bool)).booleanValue() || (ep4Var = (ep4) this.b.get(cls)) == null) ? u40.a : ep4Var;
    }
}
