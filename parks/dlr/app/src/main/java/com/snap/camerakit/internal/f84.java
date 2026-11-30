package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f84 implements mo2 {
    public final /* synthetic */ String a;

    public f84(String str) {
        this.a = str;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((at0) obj, "it");
        r90 r90Var = fu0.a;
        String str = this.a;
        r90Var.a("GrpcLensRepository", (str == null || rn.l(str)) ? "onSubscribe" : str.concat("#onSubscribe"), new Object[0]);
    }
}
