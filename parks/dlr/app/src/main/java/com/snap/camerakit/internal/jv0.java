package com.snap.camerakit.internal;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jv0 implements b03 {
    public final /* synthetic */ q00 a;
    public final /* synthetic */ q00 b;
    public final /* synthetic */ gb2 c;
    public final /* synthetic */ sv0 d;

    public jv0(q00 q00Var, gb2 gb2Var, sv0 sv0Var) {
        this.b = q00Var;
        this.c = gb2Var;
        this.d = sv0Var;
        this.a = q00Var;
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        q00 q00Var = this.a;
        return bd4.r(new q5(q00Var)).v0(new gq(j, timeUnit, q00Var));
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return wj3.p(new vk0(this.b, this.c, obj, hcVar, hxVar, this.d));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return a(jfVar);
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        Set setD = this.b.d(obj);
        HashSet hashSet = new HashSet();
        Iterator it = ((Set) obj).iterator();
        while (it.hasNext()) {
            hashSet.add(((tb0) it.next()).a);
        }
        kj5 kj5VarK = ep4.f(new ef5(this.d, hashSet)).k(((a5) this.d.d).g);
        oe oeVar = new oe();
        kj5VarK.m(oeVar);
        oeVar.d();
        return setD;
    }
}
