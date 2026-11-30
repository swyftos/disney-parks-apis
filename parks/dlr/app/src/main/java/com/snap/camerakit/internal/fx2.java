package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fx2 extends ec2 implements hc {
    public final /* synthetic */ ps1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ y22 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx2(ps1 ps1Var, y22 y22Var, boolean z) {
        super(0);
        this.b = ps1Var;
        this.c = z;
        this.d = y22Var;
    }

    public static final b56 c(hc hcVar) {
        vc0.j(hcVar, "$tmp0");
        return (b56) hcVar.a();
    }

    @Override // com.snap.camerakit.internal.hc
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final s44 a() {
        final ps1 ps1Var = this.b;
        dk3 dk3VarK = wj3.k(new Callable() { // from class: com.snap.camerakit.internal.ex2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fx2.c(ps1Var);
            }
        });
        boolean z = this.c;
        y22 y22Var = this.d;
        return new s44(z ? dk3VarK.t(y22Var) : w30.b(dk3VarK, y22Var));
    }
}
