package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cp extends ec2 implements hi4 {
    public static final cp b = new cp();

    public cp() {
        super(3);
    }

    @Override // com.snap.camerakit.internal.hi4
    public final Object b(Object obj, Object obj2, Object obj3) {
        Iterable iterable = (Iterable) obj;
        bx4 bx4Var = (bx4) obj2;
        r8 r8Var = (r8) obj3;
        vc0.j(iterable, "events");
        vc0.j(bx4Var, "stub");
        vc0.j(r8Var, "wallClock");
        ArrayList arrayList = new ArrayList(t26.e(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(tl5.b((cc) it.next()));
        }
        if (arrayList.isEmpty()) {
            fu0.a.a("GrpcMetricEventPublisher", "Received empty events list, nothing to publish", new Object[0]);
        } else {
            r90 r90Var = fu0.a;
            r90Var.a("GrpcMetricEventPublisher", "Publishing [" + arrayList.size() + "] events", new Object[0]);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = r8Var.a(timeUnit);
            e83 e83VarV = fj3.v();
            cx cxVarU = m70.u();
            cxVarU.c();
            m70.s((m70) cxVarU.b, arrayList);
            e83VarV.c();
            fj3.s((fj3) e83VarV.b, (m70) cxVarU.a());
            eg4 eg4Var = (eg4) w14.c(bx4Var.a, c75.d(), bx4Var.b, (fj3) e83VarV.a());
            r90Var.a("GrpcMetricEventPublisher", "Published [" + arrayList.size() + "] events in [" + (r8Var.a(timeUnit) - jA) + "ms] with response [" + eg4Var + ']', new Object[0]);
        }
        return y7.a;
    }
}
