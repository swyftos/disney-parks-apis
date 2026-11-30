package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sy4 extends ec2 implements hx {
    public final /* synthetic */ fj b;
    public final /* synthetic */ tb0 c;
    public final /* synthetic */ hx d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy4(fj fjVar, tb0 tb0Var, hx hxVar) {
        super(1);
        this.b = fjVar;
        this.c = tb0Var;
        this.d = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        u92 u92Var = (u92) obj;
        vc0.j(u92Var, "it");
        fj fjVar = this.b;
        Set setSingleton = Collections.singleton(this.c);
        vc0.i(setSingleton, "singleton(element)");
        fj.c(fjVar, setSingleton);
        if (this.b.h().isEmpty()) {
            this.b.h.a(up0.a);
        }
        this.d.a(u92Var);
        return u92.a;
    }
}
