package com.snap.camerakit.internal;

import com.snap.camerakit.extension.profiling.Profiler;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xm4 implements gc5 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ tb0 b;
    public final /* synthetic */ wk2 c;

    public xm4(cs1 cs1Var, tb0 tb0Var, wk2 wk2Var) {
        this.a = cs1Var;
        this.b = tb0Var;
        this.c = wk2Var;
    }

    @Override // com.snap.camerakit.internal.gc5
    public final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        vc0.k(obj, "t1");
        vc0.k(obj2, "t2");
        vc0.k(obj3, "t3");
        vc0.k(obj4, "t4");
        y91 y91Var = (y91) obj4;
        Long l = (Long) obj3;
        Long l2 = (Long) obj2;
        y56 y56Var = (y56) obj;
        if (((Boolean) y56Var.c()).booleanValue()) {
            cs1 cs1Var = this.a;
            String strA = this.b.a();
            long jLongValue = ((Number) y56Var.d()).longValue() - l.longValue();
            long jLongValue2 = l2.longValue();
            long jLongValue3 = l.longValue();
            long jA = y91Var.a();
            wk2.a(this.c);
            cs1Var.a(new Profiler.Event.Lenses.Applied(strA, jLongValue, jLongValue2, jLongValue3, jA, a.a.a(TimeUnit.MILLISECONDS)));
        }
        return u92.a;
    }
}
