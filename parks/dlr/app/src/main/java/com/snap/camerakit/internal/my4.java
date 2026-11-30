package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class my4 {
    public static final my4 c = new my4(false, ny0.UNAVAILABLE);
    public final boolean a;
    public final ny0 b;

    public my4(boolean z, ny0 ny0Var) {
        vc0.j(ny0Var, "networkTransport");
        this.a = z;
        this.b = ny0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof my4)) {
            return false;
        }
        my4 my4Var = (my4) obj;
        return this.a == my4Var.a && this.b == my4Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return this.b.hashCode() + (r0 * 31);
    }

    public final String toString() {
        return "NetworkStatus(connected=" + this.a + ", networkTransport=" + this.b + ')';
    }
}
