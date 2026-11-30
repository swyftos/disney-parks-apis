package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class cp0 {
    public transient wr3 a;
    public transient qe0 b;
    public transient b73 c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cp0)) {
            return false;
        }
        cp0 cp0Var = (cp0) obj;
        tq3 tq3Var = (tq3) this;
        b73 b73VarB = tq3Var.c;
        if (b73VarB == null) {
            b73VarB = tq3Var.b();
            tq3Var.c = b73VarB;
        }
        tq3 tq3Var2 = (tq3) cp0Var;
        b73 b73VarB2 = tq3Var2.c;
        if (b73VarB2 == null) {
            b73VarB2 = tq3Var2.b();
            tq3Var2.c = b73VarB2;
        }
        return b73VarB.equals(b73VarB2);
    }

    public final int hashCode() {
        tq3 tq3Var = (tq3) this;
        b73 b73VarB = tq3Var.c;
        if (b73VarB == null) {
            b73VarB = tq3Var.b();
            tq3Var.c = b73VarB;
        }
        return b73VarB.c.hashCode();
    }

    public final String toString() {
        tq3 tq3Var = (tq3) this;
        b73 b73VarB = tq3Var.c;
        if (b73VarB == null) {
            b73VarB = tq3Var.b();
            tq3Var.c = b73VarB;
        }
        return b73VarB.c.toString();
    }
}
