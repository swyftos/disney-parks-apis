package com.snap.camerakit.internal;

import io.jsonwebtoken.JwtParser;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class re extends ec2 implements hi4 {
    public static final re b = new re();

    public re() {
        super(3);
    }

    @Override // com.snap.camerakit.internal.hi4
    public final Object b(Object obj, Object obj2, Object obj3) {
        j2 j2VarS;
        Iterable<v26> iterable = (Iterable) obj;
        bx4 bx4Var = (bx4) obj2;
        r8 r8Var = (r8) obj3;
        vc0.j(iterable, "events");
        vc0.j(bx4Var, "stub");
        vc0.j(r8Var, "wallClock");
        ArrayList arrayList = new ArrayList();
        for (v26 v26Var : iterable) {
            vc0.j(v26Var, "value");
            byte[] bArr = v26Var.b;
            j2 j2Var = null;
            try {
                j2VarS = j2.s(bArr);
            } catch (hr1 e) {
                fu0.a.d("ExtensionOperationalMetric", e, "Failure trying to decode OperationalMetric from: " + bArr, new Object[0]);
                j2VarS = null;
            }
            if (j2VarS != null) {
                os0 os0Var = (os0) j2VarS.h(lc1.NEW_BUILDER);
                if (!os0Var.a.equals(j2VarS)) {
                    os0Var.c();
                    os0.b(os0Var.b, j2VarS);
                }
                vh4 vh4Var = (vh4) os0Var;
                String str = v26Var.a + JwtParser.SEPARATOR_CHAR + j2VarS.D();
                vh4Var.c();
                j2.v((j2) vh4Var.b, str);
                j2Var = (j2) vh4Var.a();
            }
            if (j2Var != null) {
                arrayList.add(j2Var);
            }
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
