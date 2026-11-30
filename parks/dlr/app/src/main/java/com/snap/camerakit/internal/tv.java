package com.snap.camerakit.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tv implements d11 {
    public static final tv a = new tv();

    @Override // com.snap.camerakit.internal.d11
    public final gp0 a(gp0 gp0Var, gr grVar) {
        vc0.j(gp0Var, "lens");
        vc0.j(grVar, "uri");
        ju juVar = gp0Var.c;
        vc0.j(juVar, "resourceFormat");
        Object g95Var = gp0Var.b.get(juVar);
        if (g95Var == null) {
            g95Var = new g95(null, null, null, null, 15);
        }
        g95 g95Var2 = (g95) g95Var;
        g95 g95Var3 = new g95(grVar, g95Var2.b, g95Var2.c, g95Var2.d);
        Map map = gp0Var.b;
        vc0.j(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(juVar, g95Var3);
        return gp0.b(gp0Var, linkedHashMap, null, null, false, 0, 65533);
    }

    @Override // com.snap.camerakit.internal.d11
    public final gr b(gp0 gp0Var) {
        vc0.j(gp0Var, "lens");
        return gp0Var.a();
    }

    @Override // com.snap.camerakit.internal.d11
    public final xm0 c(gp0 gp0Var) {
        vc0.j(gp0Var, "lens");
        gr grVarA = gp0Var.a();
        ju juVar = gp0Var.c;
        if (grVarA instanceof bq5) {
            return new cx4((bq5) grVarA);
        }
        if (juVar instanceof y) {
            return new ch5(gp0Var.a, gp0Var.b, (y) juVar, gp0Var.i);
        }
        if (!(grVarA instanceof tg)) {
            return null;
        }
        String str = null;
        tb0 tb0Var = gp0Var.a;
        tg tgVar = (tg) grVarA;
        g95 g95Var = (g95) gp0Var.b.get(juVar);
        gz4 gz4Var = g95Var != null ? g95Var.b : null;
        g95 g95Var2 = (g95) gp0Var.b.get(gp0Var.c);
        if (g95Var2 != null) {
            str = g95Var2.c;
        }
        return new d75(tb0Var, tgVar, juVar, gz4Var, str, gp0Var.i);
    }

    public final String toString() {
        return "ContentLensUriHelper";
    }
}
