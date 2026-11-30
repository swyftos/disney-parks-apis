package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f03 extends ec2 implements hx {
    public final /* synthetic */ String b;
    public final /* synthetic */ a7 c;
    public final /* synthetic */ cs1 d;
    public final /* synthetic */ hc e;
    public final /* synthetic */ hc f;
    public final /* synthetic */ AtomicLong g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f03(String str, a7 a7Var, cs1 cs1Var, hc hcVar, hc hcVar2, AtomicLong atomicLong) {
        super(1);
        this.b = str;
        this.c = a7Var;
        this.d = cs1Var;
        this.e = hcVar;
        this.f = hcVar2;
        this.g = atomicLong;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ur0 ur0Var = (ur0) obj;
        vc0.j(ur0Var, "it");
        return new l86(this.b, this.c, ur0Var, this.d, new xp2(this.g), this.e, this.f);
    }
}
