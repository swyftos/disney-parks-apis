package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u53 implements mo2 {
    public final /* synthetic */ com.snap.camerakit.e.a.b a;

    public u53(com.snap.camerakit.e.a.b bVar) {
        this.a = bVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((u92) obj, "it");
        Runnable runnableB = this.a.b();
        if (runnableB != null) {
            runnableB.run();
        }
    }
}
