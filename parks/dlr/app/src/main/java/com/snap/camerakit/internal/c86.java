package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c86 extends ec2 implements hi4 {
    public static final c86 b = new c86();

    public c86() {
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
            arrayList.add(((no5) it.next()).b);
        }
        if (arrayList.isEmpty()) {
            fu0.a.a("GrpcMetricEventPublisher", "Received empty events list, nothing to publish", new Object[0]);
        } else {
            pz4 pz4VarU = p95.u();
            pz4VarU.c();
            p95.s((p95) pz4VarU.b, arrayList);
            p95 p95Var = (p95) pz4VarU.a();
            r90 r90Var = fu0.a;
            r90Var.a("GrpcMetricEventPublisher", "Publishing [" + arrayList.size() + "] events", new Object[0]);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = r8Var.a(timeUnit);
            o0 o0VarV = fa.v();
            yz4 yz4VarX = xj5.x();
            yz4VarX.c();
            xj5.t((xj5) yz4VarX.b, "type.googleapis.com/com.snapchat.analytics.blizzard.ServerEventBatch");
            try {
                int iA = p95Var.a(null);
                a33 a33Var = cy3.b;
                byte[] bArr = new byte[iA];
                Logger logger = l26.b;
                o85 o85Var = new o85(bArr, 0, iA);
                p95Var.b(o85Var);
                if (o85Var.V() != 0) {
                    throw new IllegalStateException("Did not write as much data as expected.");
                }
                a33 a33Var2 = new a33(bArr);
                yz4VarX.c();
                xj5.s((xj5) yz4VarX.b, a33Var2);
                xj5 xj5Var = (xj5) yz4VarX.a();
                o0VarV.c();
                fa.s((fa) o0VarV.b, xj5Var);
                n50 n50Var = (n50) w14.c(bx4Var.a, c75.b(), bx4Var.b, (fa) o0VarV.a());
                r90Var.a("GrpcMetricEventPublisher", "Published [" + arrayList.size() + "] events in [" + (r8Var.a(timeUnit) - jA) + "ms] with response [" + n50Var + ']', new Object[0]);
            } catch (IOException e) {
                throw new RuntimeException("Serializing " + p95.class.getName() + " to a ByteString threw an IOException (should never happen).", e);
            }
        }
        return y7.a;
    }
}
