package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ni4 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;
    public final yd1 g;

    public ni4(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, yd1 yd1Var5, yd1 yd1Var6, yd1 yd1Var7) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = yd1Var4;
        this.e = yd1Var5;
        this.f = yd1Var6;
        this.g = yd1Var7;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        String str = (String) this.a.get();
        a7 a7Var = (a7) this.b.get();
        wj3 wj3Var = (wj3) this.c.get();
        cs1 cs1Var = (cs1) this.d.get();
        hc hcVar = (hc) this.e.get();
        hc hcVar2 = (hc) this.f.get();
        nj1 nj1Var = (nj1) this.g.get();
        vc0.j(str, "sessionId");
        vc0.j(a7Var, Constants.userAgentKey);
        vc0.j(wj3Var, "optInAppVendorUuid");
        vc0.j(cs1Var, "businessMetricWrapperEventReporter");
        vc0.j(hcVar, "networkTransportProvider");
        vc0.j(hcVar2, "rankingRequestIdProvider");
        vc0.j(nj1Var, "disposeOnClose");
        return new d52(wj3Var, nj1Var, new f03(str, a7Var, cs1Var, hcVar, hcVar2, new AtomicLong(1L)));
    }
}
