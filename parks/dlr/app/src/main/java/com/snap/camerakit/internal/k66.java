package com.snap.camerakit.internal;

import android.content.Context;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k66 implements yd1 {
    public final pm0 a;
    public final yd1 b;
    public final pm0 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;
    public final yd1 g;
    public final yd1 h;

    public k66(pm0 pm0Var, yd1 yd1Var, pm0 pm0Var2, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, yd1 yd1Var5, yd1 yd1Var6) {
        this.a = pm0Var;
        this.b = yd1Var;
        this.c = pm0Var2;
        this.d = yd1Var2;
        this.e = yd1Var3;
        this.f = yd1Var4;
        this.g = yd1Var5;
        this.h = yd1Var6;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Context context = (Context) this.a.a;
        a7 a7Var = (a7) this.b.get();
        i42 i42Var = (i42) this.c.a;
        String str = (String) this.d.get();
        wj3 wj3Var = (wj3) this.e.get();
        cs1 cs1Var = (cs1) this.f.get();
        hc hcVar = (hc) this.g.get();
        yq5 yq5Var = (yq5) this.h.get();
        vc0.j(context, "context");
        vc0.j(a7Var, Constants.userAgentKey);
        vc0.j(i42Var, "applicationInfo");
        vc0.j(str, "sessionId");
        vc0.j(wj3Var, "appVendorId");
        vc0.j(cs1Var, "diagnosticsEventReporter");
        vc0.j(hcVar, "networkTransportProvider");
        vc0.j(yq5Var, "schedulersProvider");
        if (!i42Var.l) {
            return d30.a;
        }
        a5 a5Var = new a5(new l2("DefaultSession.Module#diagnosticsRecordCollectors"), yq5Var.a);
        String string = a7Var.toString();
        String str2 = i42Var.a;
        a aVar = a.a;
        vc0.j(string, Constants.userAgentKey);
        vc0.j(str2, "apiToken");
        c02 c02Var = new c02(wj3Var, cs1Var, str, string, str2, aVar);
        y22 y22Var = a5Var.g;
        ha4 ha4Var = ha4.i;
        om4 om4Var = om4.b;
        vc0.j(y22Var, "scheduler");
        qz3 qz3Var = new qz3(y22Var, om4Var, ha4Var, cs1Var, aVar);
        Runtime runtime = Runtime.getRuntime();
        vc0.i(runtime, "getRuntime()");
        ek2 ek2Var = new ek2(runtime, cs1Var, aVar);
        m43 m43Var = new m43(context, aVar, cs1Var);
        Runtime runtime2 = Runtime.getRuntime();
        vc0.i(runtime2, "getRuntime()");
        pe3 pe3Var = new pe3(aVar, context, cs1Var, runtime2);
        y22 y22Var2 = a5Var.i;
        vc0.j(y22Var2, "scheduler");
        List<d03> listC = ss5.c(c02Var, qz3Var, ek2Var, m43Var, pe3Var, new k65(y22Var2, aVar, cs1Var), new nu2(cs1Var, aVar), new dq1(context, aVar, cs1Var), new jp3(aVar, hcVar, cs1Var));
        ArrayList arrayList = new ArrayList(listC.size());
        for (d03 d03Var : listC) {
            vc0.j(d03Var, "attachable");
            arrayList.add(new un0(d03Var));
        }
        return wy4.r(arrayList);
    }
}
