package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.ScreenZone;
import com.looksery.sdk.domain.ScreenZoneInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r54 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;

    public r54(gb2 gb2Var) {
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
        return this.d.i ? wj3.m(u92.a) : wj3.o(new qp2(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Object d(Object obj) {
        u92 u92Var;
        ScreenZoneInfo screenZoneInfo;
        gb2 gb2Var = this.d;
        u92 u92Var2 = u92.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            u92Var = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            cd4 cd4Var = (cd4) obj;
            fu0.a.a("DefaultScreenZonesProcessor", "process, result=%s", cd4Var);
            vz2 vz2Var = cd4Var.b;
            lSCoreManagerWrapper.setInputImageSize(vz2Var.a, vz2Var.b);
            vz2 vz2Var2 = cd4Var.c;
            lSCoreManagerWrapper.setScreenSize(vz2Var2.a, vz2Var2.b);
            Set<t> set = cd4Var.a;
            ArrayList arrayList = new ArrayList(t26.e(set, 10));
            for (t tVar : set) {
                if (vc0.f(tVar, bz4.a)) {
                    screenZoneInfo = new ScreenZoneInfo(ScreenZone.FULL_FRAME, true, -1.0f, -1.0f, 1.0f, 1.0f);
                } else if (vc0.f(tVar, cp4.a)) {
                    screenZoneInfo = new ScreenZoneInfo(ScreenZone.CAPTURE, true, -1.0f, -1.0f, 1.0f, 1.0f);
                } else if (vc0.f(tVar, bj5.a)) {
                    screenZoneInfo = new ScreenZoneInfo(ScreenZone.PREVIEW, true, -1.0f, -1.0f, 1.0f, 1.0f);
                } else if (tVar instanceof xs5) {
                    xs5 xs5Var = (xs5) tVar;
                    screenZoneInfo = new ScreenZoneInfo(ScreenZone.ROUND_BUTTON, xs5Var.a, xs5Var.b, xs5Var.c, xs5Var.d, xs5Var.e);
                } else if (tVar instanceof y26) {
                    y26 y26Var = (y26) tVar;
                    screenZoneInfo = new ScreenZoneInfo(ScreenZone.TOP_BAR, y26Var.a, -1.0f, y26Var.b, 1.0f, y26Var.c);
                } else {
                    if (!(tVar instanceof b95)) {
                        throw new vh3();
                    }
                    b95 b95Var = (b95) tVar;
                    screenZoneInfo = new ScreenZoneInfo(ScreenZone.KEYBOARD, b95Var.a, -1.0f, b95Var.b, 1.0f, b95Var.c);
                }
                arrayList.add(screenZoneInfo);
            }
            lSCoreManagerWrapper.updateScreenZonesInfo((ScreenZoneInfo[]) arrayList.toArray(new ScreenZoneInfo[0]));
            u92Var = u92.a;
        }
        if (u92Var != null) {
            u92Var2 = u92Var;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return u92Var2;
    }

    public final String toString() {
        return fn.a(new StringBuilder("Operation[name: DefaultScreenZonesProcessor#process, defaultValue: "), u92.a, ", trace: false]");
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new w93(this)).v0(new qu3(j, timeUnit, this));
    }
}
