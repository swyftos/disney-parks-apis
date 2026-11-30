package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class si5 extends ec2 implements hx {
    public final /* synthetic */ fj b;
    public final /* synthetic */ hx c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si5(fj fjVar, hx hxVar) {
        super(1);
        this.b = fjVar;
        this.c = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "removed");
        fj.c(this.b, set);
        if (this.b.h().isEmpty()) {
            this.b.h.a(up0.a);
        }
        this.c.a(Boolean.valueOf(!set.isEmpty()));
        return u92.a;
    }
}
