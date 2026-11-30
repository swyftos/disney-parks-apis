package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class th0 implements ik2 {
    public final LensesComponent.HttpHandler a;
    public final bd4 b;
    public final k46 c;
    public final ArrayList d;
    public final in3 e;
    public final mo2 f;
    public final fk1 g;

    public th0(LensesComponent.HttpHandler httpHandler, bd4 bd4Var, k46 k46Var, Set set) {
        vc0.j(httpHandler, "httpHandler");
        vc0.j(k46Var, "validationStrategy");
        vc0.j(set, "extraAllowedHeaders");
        this.a = httpHandler;
        this.b = bd4Var;
        this.c = k46Var;
        LinkedHashSet linkedHashSetB = bu5.b(ds0.a, set);
        ArrayList arrayList = new ArrayList(linkedHashSetB.size());
        Iterator it = linkedHashSetB.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            vc0.i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            arrayList.add(lowerCase);
        }
        this.d = arrayList;
        in3 in3Var = new in3();
        this.e = in3Var;
        this.f = new mo2() { // from class: com.snap.camerakit.internal.qh0
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                th0.d(this.a, (wb0) obj);
            }
        };
        this.g = in3Var.e(gw5.a).o0(z56.a).c0(new vm(this)).t0();
    }

    public static final void a(wb0 wb0Var, fg0 fg0Var, th0 th0Var, LensesComponent.HttpHandler.Response response) {
        Object eg1Var;
        vc0.j(wb0Var, "$request");
        vc0.j(fg0Var, "$emitter");
        vc0.j(th0Var, "this$0");
        fu0.a.a("SpecBasedHttpRequestUriDataHandler", "Response: " + response, new Object[0]);
        String str = response.getHeaders().get("Content-Type");
        if (str == null) {
            str = Utils.Str.EMPTY_STRING;
        }
        String str2 = str;
        Map<String, String> headers = response.getHeaders();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i45.a(headers.size()));
        Iterator<T> it = headers.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
            vc0.i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            linkedHashMap.put(lowerCase, entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (th0Var.d.contains((String) entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Set set = ds0.a;
        int code = response.getCode();
        if (200 > code || code >= 300) {
            int code2 = response.getCode();
            byte[] body = response.getBody();
            if (body == null) {
                body = x84.a;
            }
            eg1Var = new eg1(wb0Var, code2, Utils.Str.EMPTY_STRING, body, linkedHashMap2, str2);
        } else {
            tb0 tb0Var = wb0Var.a;
            String str3 = wb0Var.c;
            byte[] body2 = response.getBody();
            if (body2 == null) {
                body2 = x84.a;
            }
            eg1Var = new g02(tb0Var, str3, Utils.Str.EMPTY_STRING, body2, str2, linkedHashMap2, response.getCode());
        }
        ((rq4) fg0Var).a(eg1Var);
    }

    public static final void b(wb0 wb0Var, th0 th0Var, fg0 fg0Var) {
        vc0.j(wb0Var, "$request");
        vc0.j(th0Var, "this$0");
        vc0.j(fg0Var, "emitter");
        try {
            g43 g43VarB = null;
            try {
                g43VarB = new y92().a(null, wb0Var.c).b();
            } catch (IllegalArgumentException unused) {
            }
            if (g43VarB == null) {
                throw new au2("Invalid uri: ".concat(wb0Var.c));
            }
            LensesComponent.HttpHandler.Request requestA = ds0.a(wb0Var, g43VarB, wb0Var.g);
            fu0.a.a("SpecBasedHttpRequestUriDataHandler", "Request: " + requestA, new Object[0]);
            th0Var.j(th0Var.a, wb0Var, requestA, fg0Var);
        } catch (Exception e) {
            fu0.a.d("SpecBasedHttpRequestUriDataHandler", e, "LensHttpHandler error", new Object[0]);
            c(fg0Var, wb0Var, e, "LensHttpHandlerError");
        }
    }

    public static final void d(th0 th0Var, wb0 wb0Var) {
        vc0.j(th0Var, "this$0");
        vc0.j(wb0Var, "it");
        th0Var.e.a(wb0Var);
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return this.g;
    }

    public final void j(LensesComponent.HttpHandler httpHandler, final wb0 wb0Var, LensesComponent.HttpHandler.Request request, final fg0 fg0Var) {
        httpHandler.apply(request, new Consumer() { // from class: com.snap.camerakit.internal.sh0
            public final void accept(Object obj) {
                th0.a(wb0Var, fg0Var, this, (LensesComponent.HttpHandler.Response) obj);
            }
        });
    }

    public final bd4 k(final wb0 wb0Var) {
        vc0.j(wb0Var, "request");
        int i = bm5.a[this.c.ordinal()];
        if (i == 1) {
            return wj3.o(new hw() { // from class: com.snap.camerakit.internal.rh0
                @Override // com.snap.camerakit.internal.hw
                public final void a(fg0 fg0Var) {
                    th0.b(wb0Var, this, fg0Var);
                }
            }).B();
        }
        if (i == 2) {
            return this.b.x0(new lx(this, wb0Var));
        }
        if (i == 3) {
            return this.b.x0(new v70(this, wb0Var));
        }
        throw new vh3();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return true;
    }

    public static final void c(fg0 fg0Var, wb0 wb0Var, Exception exc, String str) {
        byte[] bytes;
        String message = exc.getMessage();
        if (message != null) {
            bytes = message.getBytes(hn0.a);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        } else {
            bytes = x84.a;
        }
        ((rq4) fg0Var).a(new nw0(wb0Var, Utils.Str.EMPTY_STRING, bytes, i45.b(new y56("x-camera-kit-error-type", str)), "text/plain"));
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        Set set = ds0.a;
        return rn.r(wb0Var.c, "http:", false) || rn.r(wb0Var.c, "https:", false);
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.f;
    }
}
