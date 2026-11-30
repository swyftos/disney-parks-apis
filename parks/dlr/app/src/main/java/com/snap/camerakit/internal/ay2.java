package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ay2 implements mo2 {
    public final /* synthetic */ t34 a;
    public final /* synthetic */ ek0.b.a b;

    public ay2(t34 t34Var, ek0.b.a aVar) {
        this.a = t34Var;
        this.b = aVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.a.f.remove(this.b);
        }
    }
}
