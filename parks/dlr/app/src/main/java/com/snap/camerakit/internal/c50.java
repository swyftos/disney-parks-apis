package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c50 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final z1 d;
    public final pm0 e;

    public c50(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, z1 z1Var, pm0 pm0Var) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = z1Var;
        this.e = pm0Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005a  */
    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        k46 k46VarValueOf;
        nj1 nj1Var = (nj1) this.a.get();
        w90 w90Var = (w90) this.b.get();
        LensesComponent.HttpHandler.Configuration configuration = (LensesComponent.HttpHandler.Configuration) this.c.get();
        this.d.get();
        Map map = (Map) this.e.a;
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(w90Var, "remoteApiSpecsProvider");
        vc0.j(configuration, "httpHandlerConfiguration");
        vc0.j(map, "additionalConfiguration");
        bd4 bd4Var = w90Var.a;
        nj1Var.a(bd4Var.i(oi4.d, oi4.e, oi4.c));
        String str = (String) map.get("com.snap.camerakit.lens.http.request.validation.strategy");
        if (str != null) {
            try {
                k46VarValueOf = k46.valueOf(str);
            } catch (IllegalArgumentException unused) {
                k46VarValueOf = k46.REMOTE_SPECS;
            }
            if (k46VarValueOf == null) {
                k46VarValueOf = k46.REMOTE_SPECS;
            }
        } else {
            k46VarValueOf = k46.REMOTE_SPECS;
        }
        return new z8(configuration, bd4Var, k46VarValueOf);
    }
}
