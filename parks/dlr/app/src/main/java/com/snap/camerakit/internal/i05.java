package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i05 implements mo2 {
    public final /* synthetic */ cl a;

    public i05(cl clVar) {
        this.a = clVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        this.a.v = ((Boolean) obj).booleanValue();
        cl clVar = this.a;
        h61 h61Var = clVar.q;
        if (h61Var == null) {
            return;
        }
        h61Var.a = clVar.v;
    }
}
