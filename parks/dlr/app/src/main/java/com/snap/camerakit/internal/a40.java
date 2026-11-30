package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a40 extends ec2 implements hc {
    public final /* synthetic */ yq5 b;
    public final /* synthetic */ zh0 c;
    public final /* synthetic */ bd4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a40(yq5 yq5Var, zh0 zh0Var, bd4 bd4Var) {
        super(0);
        this.b = yq5Var;
        this.c = zh0Var;
        this.d = bd4Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return new op2(this.c, this.d, new a5(new l2("AttachPersistenceRepositoryToLensCore"), this.b.a));
    }
}
