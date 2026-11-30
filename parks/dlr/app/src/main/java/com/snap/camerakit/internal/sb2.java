package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sb2 implements b56 {
    public final List a;
    public final a5 b;
    public final long c;
    public final TimeUnit d;
    public final boolean e;

    public sb2(List list, a5 a5Var, long j, TimeUnit timeUnit, boolean z) {
        this.a = list;
        this.b = a5Var;
        this.c = j;
        this.d = timeUnit;
        this.e = z;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        ae2 ae2VarP;
        vc0.j(fv5Var, "queryCriteria");
        if (!this.e || !(fv5Var instanceof dl5)) {
            List list = this.a;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mh4 mh4VarZ = ((b56) it.next()).a(fv5Var).z(y7.a);
                rr1 rr1Var = new rr1(this);
                mh4VarZ.getClass();
                int i = ae2.a;
                s81.a(i, "prefetch");
                arrayList.add(new we2(mh4VarZ, rr1Var, i));
            }
            return ae2.r(arrayList, s12.a);
        }
        List list2 = this.a;
        ArrayList arrayList2 = new ArrayList(list2.size());
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((b56) it2.next()).a(fv5Var));
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            ae2VarP = ae2.p((mx3) it3.next());
            vc0.i(ae2VarP, "fromPublisher(iterator.next())");
            if (it3.hasNext()) {
                ae2 bu3Var = new bu3(ae2VarP.v(), 0L, TimeUnit.NANOSECONDS, null);
                ae2VarP = bu3Var;
                while (it3.hasNext()) {
                    vf0 vf0Var = new vf0(new bu3(ae2.p((mx3) it3.next()).v(), 0L, TimeUnit.NANOSECONDS, null), bu3Var);
                    ae2VarP = ae2VarP.m(vf0Var);
                    bu3Var = vf0Var;
                }
            }
        } else {
            int i2 = ae2.a;
            ae2VarP = p44.b;
        }
        return ae2VarP.t(o71.a).g(1L);
    }
}
