package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rg0 extends wo4 {
    public final pq2 c;

    public rg0(ae2 ae2Var, pq2 pq2Var) {
        super(ae2Var);
        this.c = pq2Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        gt1 gt1Var = new gt1(ku3Var);
        s81.a(8, "capacityHint");
        g91 g91Var = new g91(new qf1(8));
        try {
            Object objA = this.c.a(g91Var);
            Objects.requireNonNull(objA, "handler returned a null Publisher");
            mx3 mx3Var = (mx3) objA;
            d54 d54Var = new d54(this.b);
            u60 u60Var = new u60(gt1Var, g91Var, d54Var);
            d54Var.d = u60Var;
            ku3Var.d(u60Var);
            mx3Var.b(d54Var);
            d54Var.a((Object) 0);
        } catch (Throwable th) {
            lc4.a(th);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th);
        }
    }
}
