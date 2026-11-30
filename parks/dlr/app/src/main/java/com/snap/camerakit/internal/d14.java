package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d14 implements p05 {
    public final z04 a;
    public final a5 b;
    public final long c;
    public final TimeUnit d;
    public final d11 e;
    public final ConcurrentHashMap f;

    public d14(z04 z04Var, a5 a5Var) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tv tvVar = tv.a;
        vc0.j(timeUnit, "keepAliveTimeUnit");
        this.a = z04Var;
        this.b = a5Var;
        this.c = 5L;
        this.d = timeUnit;
        this.e = tvVar;
        this.f = new ConcurrentHashMap();
    }

    public static final void d(d14 d14Var, String str) {
        vc0.j(d14Var, "this$0");
        vc0.j(str, "$id");
        d14Var.f.remove(str);
    }

    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final bd4 a(gp0 gp0Var) {
        List listB;
        bd4 bd4VarK;
        vc0.j(gp0Var, "lens");
        gr grVarB = this.e.b(gp0Var);
        if (vc0.f(grVarB, ea4.a)) {
            return bd4.j0(qg4.a);
        }
        if (gp0Var.j.isEmpty()) {
            listB = y7.a;
        } else {
            List list = gp0Var.j;
            vc0.j(list, "<this>");
            cj3 cj3Var = new cj3(new n40(list));
            jq3 jq3Var = new jq3(gp0Var);
            ArrayList arrayList = new ArrayList();
            Iterator it = cj3Var.iterator();
            while (it.hasNext()) {
                arrayList.add(jq3Var.a(it.next()));
            }
            listB = ss5.b(arrayList);
        }
        List list2 = listB;
        final String strValueOf = String.valueOf(grVarB.hashCode());
        if (!list2.isEmpty()) {
            strValueOf = strValueOf + wy4.i(list2, Utils.Str.EMPTY_STRING, null, null, rv2.b, 30);
        }
        ConcurrentHashMap concurrentHashMap = this.f;
        Object objZ0 = concurrentHashMap.get(strValueOf);
        if (objZ0 == null) {
            xm0 xm0VarC = this.e.c(gp0Var);
            bd4 bd4VarA = xm0VarC != null ? this.a.a(xm0VarC) : null;
            if (bd4VarA == null) {
                bd4VarK = bd4.j0(nt3.a);
            } else if (list2.isEmpty()) {
                bd4VarK = bd4VarA.q0(il2.a);
            } else {
                ArrayList arrayList2 = new ArrayList(list2.size());
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(this.a.a((n7) it2.next()));
                }
                ArrayList arrayList3 = new ArrayList(arrayList2.size() + 1);
                arrayList3.addAll(arrayList2);
                arrayList3.add(bd4VarA);
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((bd4) it3.next()).r0().B0());
                }
                bd4VarK = bd4.k(arrayList4, new n53(o75.a(arrayList4)));
            }
            objZ0 = bd4VarK.o(new jz4() { // from class: com.snap.camerakit.internal.c14
                @Override // com.snap.camerakit.internal.jz4
                public final void run() {
                    d14.d(this.a, strValueOf);
                }
            }).f0().r0().z0(this.c, this.d, this.b.g);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strValueOf, objZ0);
            if (objPutIfAbsent != null) {
                objZ0 = objPutIfAbsent;
            }
        }
        return (bd4) objZ0;
    }
}
