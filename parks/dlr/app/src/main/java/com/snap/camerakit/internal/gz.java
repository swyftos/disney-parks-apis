package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gz implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;

    public gz(gb2 gb2Var, ks2 ks2Var) {
        this.d = gb2Var;
        gb2Var.getClass();
        this.b = ec6.a;
        this.c = gb2Var.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        return d(obj);
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return this.d.i ? wj3.m(Boolean.TRUE) : wj3.o(new yx5(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Object d(Object obj) {
        Boolean bool;
        gb2 gb2Var = this.d;
        Boolean bool2 = Boolean.TRUE;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            bool = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            rb6.b(rb6Var, zsVar.a);
            Iterator it = ((List) obj).iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            bool = bool2;
        }
        if (bool != null) {
            bool2 = bool;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((ai0) it2.next()).c(jA2);
            }
        }
        return bool2;
    }

    public final String toString() {
        return "Operation[name: DefaultExternalTextureProcessor#clearExternalTextures, defaultValue: " + Boolean.TRUE + ", trace: false]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new j4(this)).v0(new po(j, timeUnit, this));
    }
}
