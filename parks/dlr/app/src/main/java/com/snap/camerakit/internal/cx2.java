package com.snap.camerakit.internal;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cx2 extends ec2 implements hx {
    public final /* synthetic */ cs1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx2(cs1 cs1Var) {
        super(1);
        this.b = cs1Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Map map = (Map) obj;
        vc0.j(map, "metrics");
        cs1 cs1Var = this.b;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            vc0.j(timeUnit, "timeUnit");
            cs1Var.a(new ur4(str, timeUnit.convert(System.currentTimeMillis(), timeUnit), jLongValue));
        }
        return u92.a;
    }
}
