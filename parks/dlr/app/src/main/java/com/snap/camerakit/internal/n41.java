package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n41 implements pq2 {
    public static final n41 a = new n41();

    public static fk0 b(y56 y56Var) {
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        fk0 fk0Var = (fk0) y56Var.a;
        ur0 ur0Var = (ur0) y56Var.b;
        final tu0 tu0Var = new tu0(fk0Var);
        return (fk0) ur0Var.a(new v2() { // from class: com.snap.camerakit.internal.m41
            @Override // com.snap.camerakit.internal.v2
            public final Object a(Object obj) {
                return n41.a(tu0Var, obj);
            }
        }).c(fk0Var);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return b((y56) obj);
    }

    public static final fk0 a(hx hxVar, Object obj) {
        vc0.j(hxVar, "$tmp0");
        return (fk0) hxVar.a(obj);
    }
}
