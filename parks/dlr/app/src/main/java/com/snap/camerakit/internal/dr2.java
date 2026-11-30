package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dr2 {
    public final List a;
    public final am1 b;
    public final Object[][] c;

    public dr2(List list, am1 am1Var, Object[][] objArr) {
        this.a = (List) gt0.a(list, "addresses are not set");
        this.b = (am1) gt0.a(am1Var, "attrs");
        this.c = (Object[][]) gt0.a(objArr, "customOptions");
    }

    public final String toString() {
        return new lx0(dr2.class.getSimpleName()).a(this.a, "addrs").a(this.b, "attrs").a(Arrays.deepToString(this.c), "customOptions").toString();
    }
}
