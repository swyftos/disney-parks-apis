package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class id5 implements pq2 {
    public final /* synthetic */ qy2 a;

    public id5(qy2 qy2Var) {
        this.a = qy2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object wyVar;
        wb3 wb3Var = (wb3) obj;
        vc0.j(wb3Var, "it");
        mo2 mo2VarG = this.a.b().g();
        if (wb3Var instanceof y13) {
            y13 y13Var = (y13) wb3Var;
            wyVar = new d90(y13Var.a, y13Var.b, y13Var.c, y13Var.d, y13Var.e);
        } else {
            if (!(wb3Var instanceof as2)) {
                throw new vh3();
            }
            wyVar = new wy(((as2) wb3Var).a);
        }
        mo2VarG.accept(wyVar);
        return lt5.a;
    }
}
