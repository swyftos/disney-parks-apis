package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v3 extends ec2 implements fv3 {
    public static final v3 b = new v3();

    public v3() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        Object objC;
        Object objC2;
        boolean z;
        kw0 kw0VarC;
        f75 f75Var = (f75) obj;
        ex4 ex4Var = (ex4) obj2;
        vc0.j(f75Var, "<name for destructuring parameter 0>");
        vc0.j(ex4Var, "current");
        ex4 ex4Var2 = f75Var.a;
        if (!(ex4Var2 instanceof za4) || !(ex4Var instanceof za4)) {
            return new f75(ex4Var, true, true, ex4Var instanceof cq3 ? ((cq3) ex4Var).c() : sl0.a);
        }
        za4 za4Var = (za4) ex4Var2;
        if (za4Var instanceof jv2) {
            objC = sl0.a;
        } else {
            if (!(za4Var instanceof cq3)) {
                throw new vh3();
            }
            objC = ((cq3) za4Var).c();
        }
        za4 za4Var2 = (za4) ex4Var;
        boolean z2 = za4Var2 instanceof jv2;
        if (z2) {
            objC2 = sl0.a;
        } else {
            if (!(za4Var2 instanceof cq3)) {
                throw new vh3();
            }
            objC2 = ((cq3) za4Var2).c();
        }
        boolean z3 = !vc0.f(objC, objC2);
        List list = (List) za4Var.a.getValue();
        List list2 = (List) za4Var2.a.getValue();
        Iterator it = list.iterator();
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
            } else if (it2.hasNext()) {
                Object next = it.next();
                gp0 gp0Var = (gp0) it2.next();
                gp0 gp0Var2 = (gp0) next;
                if (!vc0.f(gp0Var2.a, gp0Var.a) || !vc0.f(gp0Var2.e, gp0Var.e) || !gp0Var2.a().equals(gp0Var.a())) {
                }
            }
            z = false;
            break;
        }
        boolean z4 = !z;
        if (z2) {
            kw0VarC = sl0.a;
        } else {
            if (!(za4Var2 instanceof cq3)) {
                throw new vh3();
            }
            kw0VarC = ((cq3) za4Var2).c();
        }
        return new f75(ex4Var, z4, z3, kw0VarC);
    }
}
