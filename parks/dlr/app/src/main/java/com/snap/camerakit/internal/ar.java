package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ar extends lm {
    public final /* synthetic */ rp3 b;
    public final /* synthetic */ i42 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ gi4 e;
    public final /* synthetic */ et4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(rp3 rp3Var, i42 i42Var, String str, gi4 gi4Var, et4 et4Var, nd0 nd0Var) {
        super(nd0Var);
        this.b = rp3Var;
        this.c = i42Var;
        this.d = str;
        this.e = gi4Var;
        this.f = et4Var;
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        rp3 rp3Var = this.b;
        mr mrVar = mz3.a;
        vc0.j(rp3Var, "<this>");
        if (!rp3Var.equals(c75.c())) {
            jg1Var.b(mz3.e, "Bearer " + this.c.a);
        }
        jg1Var.b(mz3.c, this.d);
        jg1Var.b(mz3.a, (String) this.f.getValue());
        String str = (String) this.e.a();
        if (str != null) {
            jg1Var.b(mz3.f, str);
        }
        String str2 = this.c.h;
        if (str2 != null) {
            jg1Var.b(mz3.b, str2);
        }
        String str3 = this.c.i;
        if (str3 != null) {
            jg1Var.b(mz3.d, str3);
        }
        f().c(p30Var, jg1Var);
    }
}
