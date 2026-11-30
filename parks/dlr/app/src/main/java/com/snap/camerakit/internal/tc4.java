package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tc4 implements b31 {
    public final /* synthetic */ fj a;

    public tc4(fj fjVar) {
        this.a = fjVar;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        sz0 sz0Var = (sz0) obj;
        vc0.j(sz0Var, "it");
        return (((sz0Var instanceof hf0) && this.a.g.contains(((hf0) sz0Var).a)) || (sz0Var instanceof ca) || sz0Var == up0.a) ? false : true;
    }
}
