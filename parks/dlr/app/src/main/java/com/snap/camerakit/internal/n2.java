package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n2 implements pq2 {
    public final /* synthetic */ fk1 a;
    public final /* synthetic */ z40 b;

    public n2(fk1 fk1Var, z40 z40Var) {
        this.a = fk1Var;
        this.b = z40Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Boolean bool = (Boolean) obj;
        return bool.booleanValue() ? new bp4(new fv(this.a), new v56(this.b)) : bd4.j0(bool);
    }
}
