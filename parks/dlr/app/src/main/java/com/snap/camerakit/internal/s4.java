package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s4 extends ec2 implements hi4 {
    public static final s4 b = new s4();

    public s4() {
        super(3);
    }

    @Override // com.snap.camerakit.internal.hi4
    public final Object b(Object obj, Object obj2, Object obj3) {
        Iterable<zc4> iterable = (Iterable) obj;
        bx4 bx4Var = (bx4) obj2;
        r8 r8Var = (r8) obj3;
        vc0.j(iterable, "events");
        vc0.j(bx4Var, "stub");
        vc0.j(r8Var, "wallClock");
        ArrayList arrayList = new ArrayList(t26.e(iterable, 10));
        for (zc4 zc4Var : iterable) {
            yz4 yz4VarX = xj5.x();
            yz4VarX.c();
            xj5.t((xj5) yz4VarX.b, "type.googleapis.com/com.snapchat.analytics.blizzard.ServerEvent");
            byte[] bArr = zc4Var.b;
            int length = bArr.length;
            cy3.a(0, length, bArr.length);
            a33 a33Var = new a33(cy3.c.a(bArr, 0, length));
            yz4VarX.c();
            xj5.s((xj5) yz4VarX.b, a33Var);
            arrayList.add((xj5) yz4VarX.a());
        }
        if (arrayList.isEmpty()) {
            fu0.a.a("GrpcMetricEventPublisher", "Received empty events list, nothing to publish", new Object[0]);
        } else {
            r90 r90Var = fu0.a;
            r90Var.a("GrpcMetricEventPublisher", "Publishing [" + arrayList.size() + "] events", new Object[0]);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = r8Var.a(timeUnit);
            vz0 vz0VarV = t91.v();
            vz0VarV.c();
            t91.s((t91) vz0VarV.b, arrayList);
            h42 h42Var = (h42) w14.c(bx4Var.a, c75.c(), bx4Var.b, (t91) vz0VarV.a());
            r90Var.a("GrpcMetricEventPublisher", "Published [" + arrayList.size() + "] events in [" + (r8Var.a(timeUnit) - jA) + "ms] with response [" + h42Var + ']', new Object[0]);
        }
        return y7.a;
    }
}
