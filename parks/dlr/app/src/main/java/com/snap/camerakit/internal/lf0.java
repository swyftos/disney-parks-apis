package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lf0 implements mo2 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ r8 b;

    public lf0(cs1 cs1Var, r8 r8Var) {
        this.a = cs1Var;
        this.b = r8Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        vc0.j(th, "e");
        fu0.a.d("AppVendorIds", th, "Failed to obtain App Vendor ID due to: " + th.getMessage(), new Object[0]);
        if (th instanceof IOException) {
            this.a.a(new ur4("app_vendor_id.error.io", this.b.a(TimeUnit.MILLISECONDS), 1L));
        }
    }
}
