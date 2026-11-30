package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class nm4 {
    public static final vz2 a(n43 n43Var) {
        if (n43Var instanceof fk2) {
            fk2 fk2Var = (fk2) n43Var;
            return new vz2(fk2Var.a.getWidth(), fk2Var.a.getHeight());
        }
        if (!(n43Var instanceof ou2)) {
            throw new vh3();
        }
        ou2 ou2Var = (ou2) n43Var;
        return new vz2(ou2Var.a.getWidth(), ou2Var.a.getHeight());
    }
}
