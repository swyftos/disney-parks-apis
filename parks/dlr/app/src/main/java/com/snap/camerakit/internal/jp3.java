package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jp3 implements d03 {
    public final /* synthetic */ r8 a;
    public final /* synthetic */ hc b;
    public final /* synthetic */ cs1 c;

    public jp3(r8 r8Var, hc hcVar, cs1 cs1Var) {
        this.a = r8Var;
        this.b = hcVar;
        this.c = cs1Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        p6 p6Var;
        long jA = this.a.a(TimeUnit.MILLISECONDS);
        int i = ag1.a[((ny0) this.b.a()).ordinal()];
        if (i == 1) {
            p6Var = p6.UNKNOWN;
        } else if (i == 2) {
            p6Var = p6.MOBILE;
        } else if (i == 3) {
            p6Var = p6.WIFI;
        } else {
            if (i != 4) {
                throw new vh3();
            }
            p6Var = p6.UNREACHABLE;
        }
        this.c.a(new og(p6Var, jA));
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        return m16Var;
    }
}
