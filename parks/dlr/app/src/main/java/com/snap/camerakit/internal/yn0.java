package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yn0 extends ne2 {
    public final /* synthetic */ p30 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ em2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn0(em2 em2Var, p30 p30Var, String str) {
        super(em2Var.f);
        this.d = em2Var;
        this.b = p30Var;
        this.c = str;
    }

    @Override // com.snap.camerakit.internal.ne2
    public final void a() {
        em2 em2Var = this.d;
        p30 p30Var = this.b;
        lg2 lg2VarE = lg2.n.e("Unable to find compressor by name " + this.c);
        jg1 jg1Var = new jg1();
        em2Var.getClass();
        p30Var.c(lg2VarE, jg1Var);
    }
}
