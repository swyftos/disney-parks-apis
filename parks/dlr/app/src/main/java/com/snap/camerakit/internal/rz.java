package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rz implements pq2 {
    public final /* synthetic */ w90 a;

    public rz(w90 w90Var) {
        this.a = w90Var;
    }

    public static final void b(w90 w90Var, rv4 rv4Var, mt3 mt3Var) {
        vc0.j(w90Var, "this$0");
        vc0.j(rv4Var, "$stub");
        vc0.j(mt3Var, "emitter");
        try {
            ec6 ec6Var = ec6.a;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = ec6Var.a(timeUnit);
            hd1 hd1Var = (hd1) w14.c(rv4Var.a, s55.a(), rv4Var.b, (aj0) aj0.u().a());
            long jA2 = ec6Var.a(timeUnit) - jA;
            fu0.a.a("GrpcRemoteApiSpecsProvider", "Got specs of size [" + hd1Var.u().size() + "] in [" + jA2 + "ms]", new Object[0]);
            b75 b75VarU = hd1Var.u();
            vc0.i(b75VarU, "response.remoteApiSpecsList");
            int iA = i45.a(b75VarU.size());
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : b75VarU) {
                String strV = ((vl4) obj).v();
                vc0.i(strV, "it.id");
                linkedHashMap.put(strV, obj);
            }
            mt3Var.a(linkedHashMap);
        } catch (rv3 e) {
            fu0.a.d("GrpcRemoteApiSpecsProvider", e, "Failure while getting specs due to: " + e.getMessage(), new Object[0]);
            mt3Var.a(bi.a);
            ((hq4) mt3Var).f(e);
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    public final pa a(final rv4 rv4Var) {
        vc0.j(rv4Var, "stub");
        final w90 w90Var = this.a;
        return ae2.c(new u01() { // from class: com.snap.camerakit.internal.qz
            @Override // com.snap.camerakit.internal.u01
            public final void a(mt3 mt3Var) {
                rz.b(w90Var, rv4Var, mt3Var);
            }
        }, sv3.LATEST);
    }
}
