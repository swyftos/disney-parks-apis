package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rd0 implements qo2, ct {
    public final in3 a;
    public volatile boolean b;
    public final in3 c;
    public final fk1 d;

    public rd0(r8 r8Var) {
        vc0.j(r8Var, "systemClock");
        this.a = new in3();
        in3 in3Var = new in3();
        this.c = in3Var;
        this.d = in3Var.q(new r30(this)).Q(new jz4() { // from class: com.snap.camerakit.internal.pd0
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                rd0.c(this.a);
            }
        }).r0().B0();
    }

    public static final Iterable b(rd0 rd0Var, Iterable iterable) {
        vc0.j(rd0Var, "this$0");
        vc0.j(iterable, "$events");
        if (!rd0Var.b) {
            return iterable;
        }
        qj2 qj2VarV = gu2.v();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        nk4 nk4VarA = ku4.a(timeUnit.convert(System.currentTimeMillis(), timeUnit));
        qj2VarV.c();
        gu2.s((gu2) qj2VarV.b, nk4VarA);
        ArrayList arrayList = new ArrayList(t26.e(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(v96.b((sb0) it.next()));
        }
        qj2VarV.c();
        gu2.t((gu2) qj2VarV.b, arrayList);
        rd0Var.c.a(((gu2) qj2VarV.a()).e());
        return y7.a;
    }

    public static final void c(rd0 rd0Var) {
        vc0.j(rd0Var, "this$0");
        rd0Var.b = false;
    }

    @Override // com.snap.camerakit.internal.ct
    public final wj3 a(final Iterable iterable) {
        vc0.j(iterable, "events");
        return wj3.k(new Callable() { // from class: com.snap.camerakit.internal.qd0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return rd0.b(this.a, iterable);
            }
        });
    }

    @Override // com.snap.camerakit.internal.qo2
    public final void d(ik3 ik3Var) {
        vc0.j(ik3Var, "observer");
        this.a.V(ik3Var);
    }
}
