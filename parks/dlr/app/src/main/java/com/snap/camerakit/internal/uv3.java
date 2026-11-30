package com.snap.camerakit.internal;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uv3 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final pm0 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;

    public uv3(pm0 pm0Var, pm0 pm0Var2, pm0 pm0Var3, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = pm0Var3;
        this.d = yd1Var;
        this.e = yd1Var2;
        this.f = yd1Var3;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        Context context = (Context) this.b.a;
        i42 i42Var = (i42) this.c.a;
        cs1 cs1Var = (cs1) this.d.get();
        cs1 cs1Var2 = (cs1) this.e.get();
        wj3 wj3Var = (wj3) this.f.get();
        vc0.j(atomicReference, "externalOptions");
        vc0.j(context, "context");
        vc0.j(i42Var, "applicationInfo");
        vc0.j(cs1Var, "businessMetricEventReporter");
        vc0.j(cs1Var2, "operationalMetricEventReporter");
        vc0.j(wj3Var, "childrenProtectionActRestricted");
        pb1 pb1Var = (pb1) atomicReference.get();
        dk0.t tVar = pb1Var != null ? pb1Var.j : null;
        if (tVar != null && i42Var.j) {
            fu0.a.a("DefaultSession", "Using external Source<LegalProcessor>: " + tVar, new Object[0]);
            return tVar;
        }
        if (tVar != null && !i42Var.j) {
            throw new IllegalStateException("Source<LegalProcessor> cannot be provided without enabling legal prompt bypass");
        }
        if (tVar == null && i42Var.j) {
            throw new IllegalStateException("Source<LegalProcessor> must be provided when legal prompt bypass is enabled");
        }
        return new uu2(context, cs1Var, cs1Var2, wj3Var);
    }
}
