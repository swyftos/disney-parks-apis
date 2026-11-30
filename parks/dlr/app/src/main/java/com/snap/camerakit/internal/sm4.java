package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sm4 implements mo2 {
    public final /* synthetic */ ik2 a;
    public final /* synthetic */ wb0 b;

    public sm4(ik2 ik2Var, wb0 wb0Var) {
        this.a = ik2Var;
        this.b = wb0Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((String) obj, "it");
        mo2 mo2VarB = this.a.b();
        wb0 wb0Var = this.b;
        tb0 tb0Var = wb0Var.a;
        kw0 kw0Var = wb0Var.b;
        String str = wb0Var.c;
        byte[] bArr = wb0Var.d;
        String str2 = wb0Var.e;
        String str3 = wb0Var.f;
        Map map = wb0Var.g;
        boolean z = wb0Var.h;
        vc0.j(map, "metadata");
        mo2VarB.accept(new wb0(tb0Var, kw0Var, str, bArr, str2, str3, map, z, true));
    }
}
