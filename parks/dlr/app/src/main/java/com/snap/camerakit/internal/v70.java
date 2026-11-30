package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v70 implements pq2 {
    public final /* synthetic */ wb0 a;
    public final /* synthetic */ th0 b;

    public v70(th0 th0Var, wb0 wb0Var) {
        this.a = wb0Var;
        this.b = th0Var;
    }

    public static final void b(wb0 wb0Var, Map map, th0 th0Var, fg0 fg0Var) {
        g43 g43VarB;
        vc0.j(wb0Var, "$request");
        vc0.j(map, "$supportedApiSpecs");
        vc0.j(th0Var, "this$0");
        vc0.j(fg0Var, "emitter");
        try {
            Object obj = null;
            try {
                g43VarB = new y92().a(null, wb0Var.c).b();
            } catch (IllegalArgumentException unused) {
                g43VarB = null;
            }
            if (g43VarB == null) {
                throw new au2("Invalid uri: ".concat(wb0Var.c));
            }
            for (Object obj2 : map.values()) {
                if (vc0.f(((vl4) obj2).u(), g43VarB.d)) {
                    obj = obj2;
                    break;
                }
            }
            if (((vl4) obj) == null) {
                throw new au2("The request host does not match any of the Remote API specifications.");
            }
            LensesComponent.HttpHandler.Request requestA = ds0.a(wb0Var, g43VarB, wb0Var.g);
            fu0.a.a("SpecBasedHttpRequestUriDataHandler", "Request: " + requestA, new Object[0]);
            th0Var.j(th0Var.a, wb0Var, requestA, fg0Var);
        } catch (au2 e) {
            fu0.a.d("SpecBasedHttpRequestUriDataHandler", e, "Request validation error", new Object[0]);
            th0.c(fg0Var, wb0Var, e, "RequestValidationError");
        } catch (Exception e2) {
            fu0.a.d("SpecBasedHttpRequestUriDataHandler", e2, "LensHttpHandler error", new Object[0]);
            th0.c(fg0Var, wb0Var, e2, "LensHttpHandlerError");
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    public final dl1 a(final Map map) {
        vc0.j(map, "supportedApiSpecs");
        final wb0 wb0Var = this.a;
        final th0 th0Var = this.b;
        return wj3.o(new hw() { // from class: com.snap.camerakit.internal.u70
            @Override // com.snap.camerakit.internal.hw
            public final void a(fg0 fg0Var) {
                v70.b(wb0Var, map, th0Var, fg0Var);
            }
        });
    }
}
