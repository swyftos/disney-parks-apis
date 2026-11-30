package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zb1 {
    public static final String a(gw4 gw4Var) {
        vc0.j(gw4Var, "localFile");
        if (rn.r(gw4Var.a, "file://", false)) {
            boolean zR = rn.r(gw4Var.a, "file://android_asset", false);
            return (zR ? "asset:" : "file:").concat(rn.t(rn.t(gw4Var.a, zR ? "file://android_asset" : "file://"), Constants.SEPARATOR));
        }
        throw new IllegalArgumentException("Unexpected local file URI: " + gw4Var.a);
    }
}
