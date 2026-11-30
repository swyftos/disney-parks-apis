package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h24 implements b03 {
    public final /* synthetic */ fj a;

    public h24(fj fjVar) {
        this.a = fjVar;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return lt5.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        List list = (List) obj;
        vc0.j(list, "input");
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        my0 my0Var = this.a.c;
        ArrayList arrayList = new ArrayList(t26.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ge0((st1) it.next()));
        }
        return my0Var.b(arrayList, hcVar, hxVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return (List) a((List) jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "input");
        my0 my0Var = this.a.c;
        ArrayList arrayList = new ArrayList(t26.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ge0((st1) it.next()));
        }
        return my0Var.a(arrayList);
    }
}
