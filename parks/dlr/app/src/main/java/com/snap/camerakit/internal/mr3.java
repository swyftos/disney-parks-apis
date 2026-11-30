package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mr3 implements b03 {
    public final /* synthetic */ fj a;

    public mr3(fj fjVar) {
        this.a = fjVar;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        st1 st1Var = (st1) obj;
        vc0.j(st1Var, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        my0 my0Var = this.a.c;
        List listSingletonList = Collections.singletonList(new ge0(st1Var));
        vc0.i(listSingletonList, "singletonList(element)");
        return my0Var.b(listSingletonList, hcVar, new r63(hxVar, st1Var)).C(new uh3(st1Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return (Boolean) a((st1) jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        boolean z;
        st1 st1Var = (st1) obj;
        vc0.j(st1Var, "input");
        my0 my0Var = this.a.c;
        List listSingletonList = Collections.singletonList(new ge0(st1Var));
        vc0.i(listSingletonList, "singletonList(element)");
        ArrayList arrayList = (ArrayList) my0Var.a(listSingletonList);
        if (arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (vc0.f(((st1) it.next()).a, st1Var.a)) {
                    z = true;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
