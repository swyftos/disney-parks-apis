package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lx implements pq2 {
    public final /* synthetic */ wb0 a;
    public final /* synthetic */ th0 b;

    public lx(th0 th0Var, wb0 wb0Var) {
        this.a = wb0Var;
        this.b = th0Var;
    }

    public static final void b(wb0 wb0Var, Map map, th0 th0Var, fg0 fg0Var) {
        g43 g43VarB;
        z55 z55Var;
        z55 z55Var2;
        Object next;
        yv4 yv4Var;
        vc0.j(wb0Var, "$request");
        vc0.j(map, "$supportedApiSpecs");
        vc0.j(th0Var, "this$0");
        vc0.j(fg0Var, "emitter");
        try {
            try {
                g43VarB = new y92().a(null, wb0Var.c).b();
            } catch (IllegalArgumentException unused) {
                g43VarB = null;
            }
            if (g43VarB == null) {
                throw new au2("Invalid uri: ".concat(wb0Var.c));
            }
            Iterator it = map.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z55Var = null;
                    break;
                }
                vl4 vl4Var = (vl4) it.next();
                if (vc0.f(vl4Var.u(), g43VarB.d)) {
                    b75 b75VarT = vl4Var.t();
                    vc0.i(b75VarT, "spec.endpointsList");
                    Iterator<E> it2 = b75VarT.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        z55 z55Var3 = (z55) next;
                        String strV = z55Var3.v();
                        vc0.i(strV, "it.path");
                        List listK = rn.k(strV, new String[]{Constants.SEPARATOR});
                        ArrayList arrayList = g43VarB.f;
                        Set set = ds0.a;
                        if (arrayList.size() < listK.size() ? false : wy4.p(listK.size(), arrayList).equals(listK)) {
                            ax4 ax4VarT = z55Var3.t();
                            yv4[] yv4VarArrValues = yv4.values();
                            int length = yv4VarArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    yv4Var = null;
                                    break;
                                }
                                yv4Var = yv4VarArrValues[i];
                                if (vc0.f(yv4Var.name(), wb0Var.e)) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                            if (ax4VarT.contains(yv4Var)) {
                                break;
                            }
                        }
                    }
                    z55Var2 = (z55) next;
                } else {
                    z55Var2 = null;
                }
                if (z55Var2 != null) {
                    z55Var = z55Var2;
                    break;
                }
            }
            if (z55Var == null) {
                throw new au2("The request does not match any of the Remote API specifications.");
            }
            String strV2 = z55Var.v();
            vc0.i(strV2, "endpoint.path");
            b75 b75VarU = z55Var.u();
            vc0.i(b75VarU, "endpoint.parametersList");
            a21.b(g43VarB, strV2, b75VarU);
            b75 b75VarU2 = z55Var.u();
            vc0.i(b75VarU2, "endpoint.parametersList");
            a21.a(g43VarB, b75VarU2);
            b75 b75VarU3 = z55Var.u();
            vc0.i(b75VarU3, "endpoint.parametersList");
            LensesComponent.HttpHandler.Request requestA = ds0.a(wb0Var, g43VarB, ds0.b(b75VarU3, wb0Var.g));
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
        return wj3.o(new hw() { // from class: com.snap.camerakit.internal.kx
            @Override // com.snap.camerakit.internal.hw
            public final void a(fg0 fg0Var) {
                lx.b(wb0Var, map, th0Var, fg0Var);
            }
        });
    }
}
