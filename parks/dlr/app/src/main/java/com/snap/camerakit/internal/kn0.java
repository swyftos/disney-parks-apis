package com.snap.camerakit.internal;

import android.location.Location;
import com.snap.camerakit.common.Consumer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kn0 implements pq2 {
    public final /* synthetic */ com.snap.camerakit.d.a a;

    public kn0(com.snap.camerakit.d.a aVar) {
        this.a = aVar;
    }

    public static final void b(com.snap.camerakit.d.a aVar, a13 a13Var, final oj5 oj5Var) {
        vc0.j(aVar, "$input");
        vc0.j(a13Var, "$request");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, ki1.b(aVar.a(new com.snap.camerakit.d.a.a(((pg2) a13Var).a, TimeUnit.MILLISECONDS), new Consumer() { // from class: com.snap.camerakit.internal.jn0
            public final void accept(Object obj) {
                kn0.c(oj5Var, (Location) obj);
            }
        })));
    }

    public static final void c(oj5 oj5Var, Location location) {
        vc0.j(oj5Var, "$emitter");
        bs3 bs3Var = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        bs3Var.a(location);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qo2 a(y56 y56Var) {
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        qy2 qy2Var = (qy2) y56Var.a;
        final a13 a13Var = (a13) y56Var.b;
        if (!(a13Var instanceof pg2)) {
            return lt5.a;
        }
        final com.snap.camerakit.d.a aVar = this.a;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.in0
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                kn0.b(aVar, a13Var, oj5Var);
            }
        }).m(new ns(a13Var)).O(new c30(qy2Var)).e0(qy2Var.h().c().e(ad0.a));
    }
}
