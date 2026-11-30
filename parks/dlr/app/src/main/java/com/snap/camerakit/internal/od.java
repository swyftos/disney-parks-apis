package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class od implements pq2 {
    public static final od a = new od();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        td5 td5Var = (td5) obj;
        vc0.j(td5Var, "it");
        if (td5Var instanceof w35) {
            w35 w35Var = (w35) td5Var;
            return new y13(w35Var.a, w35Var.b, w35Var.c, w35Var.d, w35Var.e);
        }
        if (td5Var instanceof tt4) {
            return new as2(((tt4) td5Var).a);
        }
        throw new vh3();
    }
}
