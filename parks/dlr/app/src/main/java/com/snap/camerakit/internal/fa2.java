package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fa2 implements mo2 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ r8 e;

    public fa2(cs1 cs1Var, String str, String str2, String str3, r8 r8Var) {
        this.a = cs1Var;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = r8Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        ur0 ur0Var = (ur0) obj;
        vc0.j(ur0Var, "optionalAppVendorId");
        this.a.a(new jz3(this.b, this.c, this.d, (String) ur0Var.e(), this.e.a(TimeUnit.MILLISECONDS)));
    }
}
