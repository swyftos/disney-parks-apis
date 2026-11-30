package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iw2 {
    public static final /* synthetic */ int c = 0;
    public final d63 a;
    public final qf5 b;

    static {
        new iw2(null, null);
    }

    public iw2(d63 d63Var, qf5 qf5Var) {
        String str;
        this.a = d63Var;
        this.b = qf5Var;
        if ((d63Var == null) == (qf5Var == null)) {
            return;
        }
        if (d63Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + d63Var + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw2)) {
            return false;
        }
        iw2 iw2Var = (iw2) obj;
        return this.a == iw2Var.a && vc0.f(this.b, iw2Var.b);
    }

    public final int hashCode() {
        d63 d63Var = this.a;
        int iHashCode = (d63Var == null ? 0 : d63Var.hashCode()) * 31;
        qf5 qf5Var = this.b;
        return iHashCode + (qf5Var != null ? qf5Var.hashCode() : 0);
    }

    public final String toString() {
        d63 d63Var = this.a;
        int i = d63Var == null ? -1 : bm2.a[d63Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        if (i == 1) {
            return String.valueOf(this.b);
        }
        if (i == 2) {
            return "in " + this.b;
        }
        if (i != 3) {
            throw new vh3();
        }
        return "out " + this.b;
    }
}
