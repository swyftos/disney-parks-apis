package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u02 implements mo2 {
    public final /* synthetic */ wk2 a;
    public final /* synthetic */ tb0 b;

    public u02(wk2 wk2Var, tb0 tb0Var) {
        this.a = wk2Var;
        this.b = tb0Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        o5 o5Var = (o5) obj;
        vc0.j(o5Var, "<name for destructuring parameter 0>");
        y56 y56Var = (y56) o5Var.a;
        Long lValueOf = (Long) o5Var.b;
        gp0 gp0Var = (gp0) o5Var.c;
        this.a.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        boolean zBooleanValue = ((Boolean) y56Var.a).booleanValue();
        long jLongValue = ((Number) y56Var.b).longValue();
        if (zBooleanValue) {
            this.a.e.a(new r56("lens.apply_lens_latency", jConvert, jLongValue));
        }
        if (!zBooleanValue) {
            lValueOf = Long.valueOf(jLongValue);
        }
        vc0.i(lValueOf, "if (lensApplied) {\n     …                        }");
        long jLongValue2 = lValueOf.longValue();
        if (jLongValue2 >= 100) {
            cs1 cs1Var = this.a.f;
            String str = this.b.a;
            vc0.i(gp0Var, "lens");
            cs1Var.a(new t23(str, gp0Var.i.a(), jLongValue2 / 1000.0d, jConvert));
        }
    }
}
