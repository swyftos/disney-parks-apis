package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b82 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ ks2 e;

    public b82(gb2 gb2Var, ks2 ks2Var) {
        this.d = gb2Var;
        this.e = ks2Var;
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
        return this.d.i ? wj3.m(Boolean.TRUE) : wj3.o(new yt0(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Boolean d(Object obj) {
        gb2 gb2Var = this.d;
        Boolean bool = Boolean.TRUE;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        Boolean bool2 = null;
        if (!z) {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            rb6.b(rb6Var, zsVar.a);
            Iterator it = ((List) obj).iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                this.e.getClass();
                throw null;
            }
            bool2 = bool;
        }
        if (bool2 != null) {
            bool = bool2;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((ai0) it2.next()).c(jA2);
            }
        }
        return bool;
    }

    public final String toString() {
        return "Operation[name: DefaultExternalTextureProcessor#useExternalTextures, defaultValue: " + Boolean.TRUE + ", trace: false]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new ud1(this)).v0(new yx1(j, timeUnit, this));
    }
}
