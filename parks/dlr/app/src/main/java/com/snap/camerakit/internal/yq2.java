package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yq2 extends Exception {
    public final lg2 a;

    /* JADX WARN: Illegal instructions before constructor call */
    public yq2(lg2 lg2Var) {
        String string;
        if (lg2Var.b == null) {
            string = lg2Var.a.toString();
        } else {
            string = lg2Var.a + ": " + lg2Var.b;
        }
        super(string, lg2Var.c, true, true);
        this.a = lg2Var;
    }
}
