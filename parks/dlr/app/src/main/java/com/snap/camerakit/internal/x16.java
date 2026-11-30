package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x16 extends ec2 implements hc {
    public final /* synthetic */ rb6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x16(rb6 rb6Var) {
        super(0);
        this.b = rb6Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Object objA;
        rb6 rb6Var = this.b;
        sx0 sx0Var = rb6Var.b;
        gb2 gb2Var = rb6Var.a;
        if (gb2Var.i) {
            hc hcVar = (hc) sx0Var.b.get(LSCoreManagerWrapper.class);
            if (hcVar != null) {
                objA = hcVar.a();
            } else {
                objA = null;
            }
        } else {
            hx hxVar = (hx) sx0Var.a.get(LSCoreManagerWrapper.class);
            if (hxVar != null) {
                objA = hxVar.a(gb2Var);
            } else {
                objA = null;
            }
        }
        if (objA == null) {
            throw new IllegalArgumentException(mg.a(LSCoreManagerWrapper.class, "No factory defined to create component for: "));
        }
        if (objA instanceof LSCoreManagerWrapper) {
            return new zs((LSCoreManagerWrapper) objA);
        }
        throw new IllegalArgumentException(sa2.a(objA, rk2.a("Component type mismatch. Expected [", LSCoreManagerWrapper.class, "] but was ["), ']'));
    }
}
