package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sv5 implements mo2 {
    public final /* synthetic */ y52 a;

    public sv5(y52 y52Var) {
        this.a = y52Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        xv0 xv0Var = (xv0) y56Var.a;
        Map map = (Map) y56Var.b;
        if (!(xv0Var instanceof fl0)) {
            this.a.a.c.accept(xv0Var);
            return;
        }
        this.a.a.c.accept(xv0Var);
        kw0 kw0Var = (kw0) map.get(((fl0) xv0Var).a());
        if (kw0Var != null) {
            this.a.a.c.accept(new rz5(kw0Var));
        }
    }
}
