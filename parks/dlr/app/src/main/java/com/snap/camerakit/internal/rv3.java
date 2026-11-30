package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rv3 extends RuntimeException {
    public final lg2 a;
    public final jg1 b;

    /* JADX WARN: Illegal instructions before constructor call */
    public rv3(lg2 lg2Var, jg1 jg1Var) {
        String string;
        if (lg2Var.b == null) {
            string = lg2Var.a.toString();
        } else {
            string = lg2Var.a + ": " + lg2Var.b;
        }
        super(string, lg2Var.c, true, true);
        this.a = lg2Var;
        this.b = jg1Var;
    }
}
