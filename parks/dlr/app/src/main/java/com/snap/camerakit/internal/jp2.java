package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jp2 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ lh4 e;

    public jp2(gb2 gb2Var, lh4 lh4Var) {
        this.d = gb2Var;
        this.e = lh4Var;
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
        return this.d.i ? wj3.m(u92.a) : wj3.o(new ab1(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e6 A[PHI: r8
  0x00e6: PHI (r8v3 int) = (r8v2 int), (r8v5 int) binds: [B:30:0x00d3, B:34:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    public final u92 d(Object obj) {
        u92 u92Var;
        int i;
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
            y56 y56Var = (y56) obj;
            jd1 jd1Var = (jd1) y56Var.a;
            Set set = (Set) y56Var.b;
            if (jd1Var instanceof i31) {
                lSCoreManagerWrapper.usePreset(((i31) jd1Var).a);
            } else {
                int i2 = 0;
                if (jd1Var instanceof cj0) {
                    gr grVarB = ((cj0) jd1Var).b();
                    if ((grVarB instanceof gw4) || (grVarB instanceof bq5)) {
                        k54.c(jd1Var, this.e, lSCoreManagerWrapper, set, (i06) grVarB);
                    } else {
                        fu0.a.a("DefaultPresetProcessor", "Ignoring external image, invalid uri: " + grVarB, new Object[0]);
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((gc0) it.next()).c();
                        }
                    }
                } else if (jd1Var instanceof nt0) {
                    nt0 nt0Var = (nt0) jd1Var;
                    gr grVar = nt0Var.a;
                    if (grVar instanceof i06) {
                        fu0.a.a("DefaultPresetProcessor", "setExternalVideo " + jd1Var, new Object[0]);
                        String strA = ((i06) grVar).a();
                        int i3 = kr4.a[nt0Var.b.ordinal()];
                        int i4 = 1;
                        if (i3 != 1) {
                            i2 = 2;
                            if (i3 != 2) {
                                i4 = 3;
                                if (i3 == 3) {
                                    i = i2;
                                } else if (i3 != 4) {
                                    throw new vh3();
                                }
                            }
                            i = i4;
                        } else {
                            i = i2;
                        }
                        lSCoreManagerWrapper.setExternalVideo(strA, 0.0f, 1.0f, 1.0f, i);
                    }
                }
            }
            u92Var = u92.a;
        }
        if (u92Var != null) {
            u92Var2 = u92Var;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                ((ai0) it2.next()).c(jA2);
            }
        }
        return u92Var2;
    }

    public final String toString() {
        return fn.a(new StringBuilder("Operation[name: DefaultPresetProcessor#inputs, defaultValue: "), u92.a, ", trace: false]");
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new cv1(this)).v0(new df2(j, timeUnit, this));
    }
}
