package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y05 {
    public final Object a;
    public final LinkedBlockingQueue b;
    public final ArrayList c = new ArrayList();

    public y05(Object obj, LinkedBlockingQueue linkedBlockingQueue) {
        this.a = obj;
        this.b = linkedBlockingQueue;
    }

    public static final void b(y05 y05Var, Object obj, gu guVar) {
        List listM;
        vc0.j(y05Var, "this$0");
        vc0.j(obj, "$tag");
        vc0.j(guVar, "emitter");
        synchronized (y05Var.c) {
            y05Var.c.add(obj.toString());
            listM = wy4.m(y05Var.c);
        }
        int size = listM.size();
        if (size == 1) {
            fu0.a.a("ReplayNonConsumedObservableTransformer", "Consumed value: [" + y05Var.a + "] by first consumer with tag: [" + obj + "] ", new Object[0]);
            y05Var.b.remove(y05Var);
        } else {
            fu0.a.a("ReplayNonConsumedObservableTransformer", "Value [" + y05Var.a + "] was consumed [" + size + "] times by: " + listM, new Object[0]);
        }
        ((m9) guVar).a();
    }

    public final qj a(final String str) {
        return ep4.a(new h34() { // from class: com.snap.camerakit.internal.x05
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                y05.b(this.a, str, guVar);
            }
        });
    }

    public final String toString() {
        return "DefaultConsumable(value=" + this.a + ')';
    }
}
