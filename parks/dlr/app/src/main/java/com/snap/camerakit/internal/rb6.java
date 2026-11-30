package com.snap.camerakit.internal;

import android.os.Handler;
import com.looksery.sdk.LSCoreManagerWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rb6 {
    public final gb2 a;
    public final sx0 b;
    public final boolean c;
    public final LinkedBlockingDeque d;
    public final et4 e;

    public rb6(gb2 gb2Var, sx0 sx0Var, boolean z) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = sx0Var;
        this.c = z;
        this.d = new LinkedBlockingDeque();
        this.e = new et4(new x16(this));
    }

    public static final void b(rb6 rb6Var, LSCoreManagerWrapper lSCoreManagerWrapper) {
        if (rb6Var.d.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (!rb6Var.d.isEmpty()) {
            hx hxVar = (hx) rb6Var.d.poll();
            if (hxVar != null) {
                arrayList.add(hxVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((hx) it.next()).a(lSCoreManagerWrapper);
        }
    }

    public static final void c(rb6 rb6Var, hx hxVar) {
        vc0.j(rb6Var, "this$0");
        vc0.j(hxVar, "$work");
        rb6Var.d.remove(hxVar);
    }

    public final j95 a(final hx hxVar) {
        j95 j95VarI;
        vc0.j(hxVar, "work");
        if (this.c && this.e.a()) {
            zs zsVar = (zs) this.e.getValue();
            Handler handler = zsVar.b;
            if (handler != null) {
                mi miVar = new mi(zsVar, hxVar);
                handler.post(miVar);
                j95VarI = gc0.i(new j8(zsVar, miVar));
            } else {
                j95VarI = null;
            }
            if (j95VarI != null) {
                return j95VarI;
            }
        }
        this.d.add(hxVar);
        return gc0.i(new jz4() { // from class: com.snap.camerakit.internal.qb6
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                rb6.c(this.a, hxVar);
            }
        });
    }
}
