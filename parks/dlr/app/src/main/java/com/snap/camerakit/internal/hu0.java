package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hu0 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ sv0 e;

    public hu0(gb2 gb2Var, sv0 sv0Var) {
        this.d = gb2Var;
        this.e = sv0Var;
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
        return this.d.i ? wj3.m(Boolean.FALSE) : wj3.o(new ce5(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Boolean d(Object obj) {
        Boolean boolValueOf;
        gb2 gb2Var = this.d;
        Boolean bool = Boolean.FALSE;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            boolValueOf = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            y56 y56Var = (y56) obj;
            st1 st1Var = (st1) y56Var.a;
            k1 k1Var = (k1) y56Var.b;
            gr grVar = k1Var.a;
            boolean z2 = true;
            if (grVar instanceof gw4) {
                h82.c(st1Var, this.e, k1Var, lSCoreManagerWrapper, zb1.a((gw4) grVar));
            } else if (grVar instanceof bq5) {
                h82.c(st1Var, this.e, k1Var, lSCoreManagerWrapper, ((bq5) grVar).a());
            } else {
                z2 = false;
                fu0.a.a("DefaultFilterApplicator", "Ignoring request to apply filter for request [" + st1Var + "], resolved content URI [" + grVar + "] is not local", new Object[0]);
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (boolValueOf != null) {
            bool = boolValueOf;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return bool;
    }

    public final String toString() {
        return "Operation[name: DefaultFilterApplicator#applyFilter, defaultValue: " + Boolean.FALSE + ", trace: true]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new fy5(this)).v0(new q4(j, timeUnit, this));
    }
}
