package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xu4 extends lm {
    public final /* synthetic */ rp3 b;
    public final /* synthetic */ x45 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu4(rp3 rp3Var, x45 x45Var, nd0 nd0Var) {
        super(nd0Var);
        this.b = rp3Var;
        this.c = x45Var;
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        if (!xk3.b().equals(this.b)) {
            f().c(p30Var, jg1Var);
            return;
        }
        String str = (String) this.c.d.a();
        this.c.e.set(str);
        jg1Var.b(mz3.g, str);
        f().c(p30Var, jg1Var);
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void d(Object obj) {
        y23 y23Var;
        vc0.j(obj, "message");
        if (!(obj instanceof ow3)) {
            this.a.d(obj);
            return;
        }
        int i = al4.a[((ny0) this.c.b.a()).ordinal()];
        if (i == 1) {
            y23Var = y23.CONNECTIVITY_TYPE_MOBILE;
        } else if (i != 2) {
            y23Var = i != 3 ? y23.CONNECTIVITY_TYPE_UNSET : y23.CONNECTIVITY_TYPE_UNREACHABLE;
        } else {
            y23Var = y23.CONNECTIVITY_TYPE_WIFI;
        }
        qi2 qi2VarX = ay3.x();
        String str = this.c.a;
        qi2VarX.c();
        ay3.u((ay3) qi2VarX.b, str);
        String string = this.c.c.toString();
        qi2VarX.c();
        ay3.v((ay3) qi2VarX.b, string);
        wn3 wn3Var = wn3.OS_TYPE_ANDROID;
        qi2VarX.c();
        ay3.t((ay3) qi2VarX.b, wn3Var);
        qi2VarX.c();
        ay3.s((ay3) qi2VarX.b, y23Var);
        ay3 ay3Var = (ay3) qi2VarX.a();
        ow3 ow3Var = (ow3) obj;
        os0 os0Var = (os0) ow3Var.h(lc1.NEW_BUILDER);
        if (!os0Var.a.equals(ow3Var)) {
            os0Var.c();
            os0.b(os0Var.b, ow3Var);
        }
        lm3 lm3Var = (lm3) os0Var;
        lm3Var.c();
        ow3.s((ow3) lm3Var.b, ay3Var);
        this.a.d(lm3Var.a());
    }
}
