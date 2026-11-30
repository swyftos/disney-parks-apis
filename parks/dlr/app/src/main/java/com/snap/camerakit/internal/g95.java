package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g95 {
    public final gr a;
    public final gz4 b;
    public final String c;
    public final fx1 d;

    public g95(gr grVar, gz4 gz4Var, String str, fx1 fx1Var) {
        vc0.j(grVar, "uri");
        this.a = grVar;
        this.b = gz4Var;
        this.c = str;
        this.d = fx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g95)) {
            return false;
        }
        g95 g95Var = (g95) obj;
        return vc0.f(this.a, g95Var.a) && vc0.f(this.b, g95Var.b) && vc0.f(this.c, g95Var.c) && vc0.f(this.d, g95Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        gz4 gz4Var = this.b;
        int iHashCode2 = (iHashCode + (gz4Var == null ? 0 : gz4Var.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        fx1 fx1Var = this.d;
        return iHashCode3 + (fx1Var != null ? fx1Var.hashCode() : 0);
    }

    public final String toString() {
        return "Resource(uri=" + this.a + ", validation=" + this.b + ", checksum=" + this.c + ", encryptionAlgorithm=" + this.d + ')';
    }

    public /* synthetic */ g95(gr grVar, gz4 gz4Var, String str, ef2 ef2Var, int i) {
        this((i & 1) != 0 ? ea4.a : grVar, (i & 2) != 0 ? null : gz4Var, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : ef2Var);
    }
}
