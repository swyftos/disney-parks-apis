package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class py implements pq2 {
    public final /* synthetic */ List a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;

    public py(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        zk2 zk2Var = (zk2) obj;
        vc0.j(zk2Var, "action");
        if (zk2Var instanceof ya2) {
            return new jn4(((ya2) zk2Var).a);
        }
        if (zk2Var instanceof t61) {
            return new jv2(this.a, this.b, 4);
        }
        if (!(zk2Var instanceof vq1)) {
            if (zk2Var instanceof tg1) {
                return this.c.isEmpty() ? new jv2(null, null, 7) : new mf3(((gp0) wy4.o(this.c)).a, this.a, this.b);
            }
            throw new vh3();
        }
        List list = this.c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                vq1 vq1Var = (vq1) zk2Var;
                if (vc0.f(((gp0) it.next()).a, vq1Var.a)) {
                    return new f53(vq1Var.a, this.a, this.b);
                }
            }
        }
        return new jv2(this.a, this.b, 4);
    }
}
