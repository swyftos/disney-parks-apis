package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.LensStatistics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tu1 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;

    public tu1(gb2 gb2Var) {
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
        return this.d.i ? wj3.m(y7.a) : wj3.o(new ig0(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Object d(Object obj) {
        ArrayList arrayList;
        gb2 gb2Var = this.d;
        Object obj2 = y7.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            arrayList = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            LensStatistics[] lensStatistics = lSCoreManagerWrapper.getLensStatistics();
            vc0.i(lensStatistics, "lensStatistics");
            arrayList = new ArrayList(lensStatistics.length);
            for (LensStatistics lensStatistics2 : lensStatistics) {
                String str = lensStatistics2.lensId;
                vc0.i(str, "statistic.lensId");
                tb0 tb0Var = new tb0(str);
                byte[] bArr = lensStatistics2.nativeMetrics;
                vc0.i(bArr, "statistic.nativeMetrics");
                arrayList.add(new ic5(tb0Var, bArr));
            }
        }
        if (arrayList != null) {
            obj2 = arrayList;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return obj2;
    }

    public final String toString() {
        return "Operation[name: DefaultPerformanceMonitor.filterStatistic, defaultValue: " + y7.a + ", trace: false]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new t01(this)).v0(new zk1(j, timeUnit, this));
    }
}
