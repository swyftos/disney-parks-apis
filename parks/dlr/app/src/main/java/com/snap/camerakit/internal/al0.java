package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class al0 extends va0 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ ov0 b;

    public al0(ov0 ov0Var, Class cls) {
        this.b = ov0Var;
        this.a = cls;
    }

    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) {
        Object objA = this.b.b.a(yx4Var);
        if (objA == null || this.a.isInstance(objA)) {
            return objA;
        }
        throw new sr5("Expected a " + this.a.getName() + " but was " + objA.getClass().getName());
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) {
        this.b.b.b(jd0Var, obj);
    }
}
