package com.snap.camerakit.internal;

import com.snap.camerakit.RemoteServiceMetadata;
import com.wdpr.ee.ra.rahybrid.util.Constants;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i11 implements RemoteServiceMetadata {
    private final byte[] a;

    public i11(a7 a7Var, String str) {
        vc0.j(a7Var, Constants.userAgentKey);
        vc0.j(str, "acceptLanguageHeaderValue");
        p40 p40VarV = me0.v();
        String string = a7Var.toString();
        p40VarV.c();
        me0.s((me0) p40VarV.b, string);
        p40VarV.c();
        me0.t((me0) p40VarV.b, str);
        this.a = ((me0) p40VarV.a()).e();
    }
}
