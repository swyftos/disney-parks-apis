package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k extends ec2 implements hx {
    public final /* synthetic */ fj b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(fj fjVar) {
        super(1);
        this.b = fjVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "removed");
        fj.c(this.b, set);
        if (this.b.h().isEmpty()) {
            this.b.h.a(up0.a);
        }
        return u92.a;
    }
}
