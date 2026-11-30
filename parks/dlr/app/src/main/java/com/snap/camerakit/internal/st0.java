package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.domain.LSCoreManagerOutputType;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class st0 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ LSCoreManagerOutputType[] e;
    public final /* synthetic */ int[] f;

    public st0(gb2 gb2Var, LSCoreManagerOutputType[] lSCoreManagerOutputTypeArr, int[] iArr) {
        this.d = gb2Var;
        this.e = lSCoreManagerOutputTypeArr;
        this.f = iArr;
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
        return this.d.i ? wj3.m(q31.a) : wj3.o(new ce(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Object d(Object obj) {
        sd1 sd1Var;
        z12 z12Var;
        gb2 gb2Var = this.d;
        sd1 sd1Var2 = q31.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            sd1Var = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            int iIntValue = ((Number) obj).intValue();
            int resultTexture = lSCoreManagerWrapper.getResultTexture(this.e[iIntValue], false);
            lSCoreManagerWrapper.fillResultTextureSize(this.e[iIntValue], this.f);
            int[] iArr = this.f;
            int i = iArr[0];
            int i2 = iArr[1];
            if (resultTexture == 0) {
                sd1Var = sd1Var2;
            } else {
                z12 z12Var2 = (z12) is2.a.acquire();
                if (z12Var2 == null) {
                    z12Var = z12Var2;
                    z12Var = new z12();
                }
                z12Var = z12Var2;
                z12Var.a = resultTexture;
                z12Var.b = i;
                z12Var.c = i2;
                sd1Var = z12Var;
            }
        }
        if (sd1Var != null) {
            sd1Var2 = sd1Var;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return sd1Var2;
    }

    public final String toString() {
        return "Operation[name: DefaultTextureProcessor#resultTexture, defaultValue: " + q31.a + ", trace: false]";
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new az(this)).v0(new gj0(j, timeUnit, this));
    }
}
