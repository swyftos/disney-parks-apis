package com.snap.camerakit.internal;

import com.looksery.sdk.domain.UriRequest;
import com.looksery.sdk.listener.UriListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kq5 implements UriListener {
    public final gb2 a;
    public final ArrayList b;
    public final ConcurrentHashMap c;
    public final lj1 d;

    public kq5(gb2 gb2Var, ArrayList arrayList) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = arrayList;
        this.c = new ConcurrentHashMap();
        this.d = l15.a();
        gb2Var.d.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.jq5
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                kq5.a(this.a);
            }
        }));
    }

    public static final void a(kq5 kq5Var) {
        vc0.j(kq5Var, "this$0");
        Iterator it = kq5Var.b.iterator();
        while (it.hasNext()) {
            ((ik2) it.next()).c();
        }
        if (kq5Var.c.isEmpty()) {
            return;
        }
        Iterator it2 = kq5Var.c.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            it2.remove();
            ((gc0) entry.getValue()).c();
        }
    }

    public static final void b(kq5 kq5Var, UriRequest uriRequest) {
        vc0.j(kq5Var, "this$0");
        vc0.j(uriRequest, "$uriRequest");
        gc0 gc0Var = (gc0) kq5Var.c.remove(uriRequest.getId());
        if (gc0Var != null) {
            gc0Var.c();
        }
    }

    public final void cancelRequest(String str) {
        vc0.j(str, "requestId");
        fu0.a.a("UriDataRouter", "canceling ".concat(str), new Object[0]);
        this.d.a(str);
    }

    public final void requestUriData(final UriRequest uriRequest) {
        vc0.j(uriRequest, "uriRequest");
        bd4 bd4VarC0 = bd4.j0(uriRequest).c0(new o65(this));
        uriRequest.toString();
        gc0 gc0Var = (gc0) this.c.put(uriRequest.getId(), bd4VarC0.o(new jz4() { // from class: com.snap.camerakit.internal.iq5
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                kq5.b(this.a, uriRequest);
            }
        }).i(new og5(this), oi4.e, oi4.c));
        if (gc0Var != null) {
            gc0Var.c();
        }
    }
}
