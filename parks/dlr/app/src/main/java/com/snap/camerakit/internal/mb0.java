package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mb0 implements mo2 {
    public final /* synthetic */ z33 a;
    public final /* synthetic */ yc5 b;

    public mb0(z33 z33Var, yc5 yc5Var) {
        this.a = z33Var;
        this.b = yc5Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "e");
        fu0.a.d("HttpResourceResolver", th, "Failure while resolving [" + this.a.a + "] due to: " + th.getMessage(), new Object[0]);
        this.b.a(j16.a);
    }
}
