package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import io.jsonwebtoken.JwtParser;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o15 implements LensesComponent.HttpHandler {
    public final e11 a;

    public o15(e11 e11Var) {
        this.a = e11Var;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.HttpHandler
    public final void apply(LensesComponent.HttpHandler.Request request, Consumer consumer) throws au2 {
        vc0.j(request, "request");
        vc0.j(consumer, "onResponse");
        ok2 ok2VarA = new ok2().a(request.getUrl());
        LensesComponent.HttpHandler.Request.Method method = request.getMethod();
        byte[] body = request.getBody();
        if (body == null) {
            body = x84.a;
        }
        int i = nb5.a[method.ordinal()];
        if (i == 1) {
            ok2VarA.b(HybridContentServer.WebRequestMethodType.GET, null);
        } else if (i == 2) {
            ok2VarA.b(HybridContentServer.WebRequestMethodType.POST, zz3.a(body));
        } else if (i == 3) {
            ok2VarA.b(HybridContentServer.WebRequestMethodType.PUT, zz3.a(body));
        } else if (i == 4) {
            ok2VarA.b(HybridContentServer.WebRequestMethodType.DELETE, zz3.a(body));
        } else {
            if (i != 5) {
                throw new au2("Unsupported http method " + method + JwtParser.SEPARATOR_CHAR);
            }
            ok2VarA.b("PATCH", zz3.a(body));
        }
        for (Map.Entry<String, String> entry : request.getHeaders().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            vc0.j(key, "name");
            vc0.j(value, "value");
            qo5 qo5Var = ok2VarA.c;
            qo5Var.getClass();
            o86.b(key);
            o86.c(value, key);
            qo5Var.a.add(key);
            qo5Var.a.add(rn.v(value).toString());
        }
        e11 e11Var = this.a;
        z82 z82Var = new z82(e11Var, ok2VarA.c(), false);
        nr4 nr4Var = new nr4(request, consumer);
        if (!z82Var.g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        u21 u21Var = u21.a;
        z82Var.h = u21.a.b();
        z82Var.e.getClass();
        e11Var.a.b(new te1(z82Var, nr4Var));
    }
}
