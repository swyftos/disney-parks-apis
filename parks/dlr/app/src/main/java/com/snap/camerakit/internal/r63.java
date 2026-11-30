package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r63 extends ec2 implements hx {
    public final /* synthetic */ hx b;
    public final /* synthetic */ st1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r63(hx hxVar, st1 st1Var) {
        super(1);
        this.b = hxVar;
        this.c = st1Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        boolean z;
        List list = (List) obj;
        vc0.j(list, "result");
        hx hxVar = this.b;
        st1 st1Var = this.c;
        if (list.isEmpty()) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (vc0.f(((st1) it.next()).a, st1Var.a)) {
                    z = true;
                }
            }
            z = false;
        }
        hxVar.a(Boolean.valueOf(z));
        return u92.a;
    }
}
