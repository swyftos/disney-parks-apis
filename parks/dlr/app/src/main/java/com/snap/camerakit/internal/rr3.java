package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rr3 extends ec2 implements hx {
    public final /* synthetic */ yq5 b;
    public final /* synthetic */ ml5 c;
    public final /* synthetic */ bd4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr3(yq5 yq5Var, ml5 ml5Var, bd4 bd4Var) {
        super(1);
        this.b = yq5Var;
        this.c = ml5Var;
        this.d = bd4Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((qy2) obj, "it");
        return new xl2(this.c, new a5(new l2("DefaultLensesComponent.Module#webSocketUriDataHandlerFactory"), this.b.a), this.d);
    }
}
