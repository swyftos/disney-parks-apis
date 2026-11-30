package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t34 extends j9 implements ek0.b.c, ik2 {
    public final uk1 c;
    public final bd4 d;
    public final nj1 e;
    public final ConcurrentHashMap f;
    public final in3 g;
    public final mo2 h;
    public final et4 i;

    public t34(uk1 uk1Var, bd4 bd4Var, bd4 bd4Var2, nj1 nj1Var) {
        super(bd4Var, nj1Var);
        this.c = uk1Var;
        this.d = bd4Var2;
        this.e = nj1Var;
        this.f = new ConcurrentHashMap();
        this.g = new in3();
        nj1Var.a(uk1Var.h.i(oi4.d, oi4.e, oi4.c));
        nj1Var.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.r34
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                t34.a(this.a);
            }
        }));
        this.h = new mo2() { // from class: com.snap.camerakit.internal.s34
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                t34.b(this.a, (wb0) obj);
            }
        };
        this.i = new et4(new y32(this));
    }

    public static final void a(t34 t34Var) {
        vc0.j(t34Var, "this$0");
        t34Var.f.clear();
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.h;
    }

    @Override // com.snap.camerakit.internal.ik2, com.snap.camerakit.internal.gc0
    public final void c() {
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.i.getValue();
    }

    public final void m(ek0.b.a aVar, Consumer consumer) {
        vc0.j(aVar, "adjustment");
        vc0.j(consumer, "callback");
        if (this.e.b) {
            consumer.accept(new ek0.b.c.c.b(aVar));
            return;
        }
        rq0 rq0Var = new rq0(f0.a(this.d, aVar).k(new e50(this, aVar)).a0(qi1.a));
        aVar.toString();
        ji3.a(rq0Var, this.e, new bf0(aVar, consumer));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return true;
    }

    public static final void b(t34 t34Var, wb0 wb0Var) {
        vc0.j(t34Var, "this$0");
        vc0.j(wb0Var, "it");
        t34Var.g.a(wb0Var);
    }

    public final void c(ek0.b.a aVar, Consumer consumer) {
        vc0.j(aVar, "adjustment");
        vc0.j(consumer, "callback");
        if (this.e.b) {
            consumer.accept(Boolean.FALSE);
            return;
        }
        rq0 rq0Var = new rq0(f0.a(this.d, aVar).k(new wi3(this, new Object(), aVar)).a0(Boolean.FALSE));
        aVar.toString();
        ji3.a(rq0Var, this.e, new ps3(consumer));
    }

    @Override // com.snap.camerakit.internal.ik2
    public final boolean e(wb0 wb0Var) {
        Collection<Map> collectionValues = this.f.values();
        vc0.i(collectionValues, "appliedAdjustmentUriBoundBinaryRelays.values");
        if (collectionValues.isEmpty()) {
            return false;
        }
        for (Map map : collectionValues) {
            vc0.i(map, "uriToSubject");
            if (!map.isEmpty()) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (vc0.f((String) ((Map.Entry) it.next()).getKey(), wb0Var.c) && vc0.f(wb0Var.e, HybridContentServer.WebRequestMethodType.GET)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
