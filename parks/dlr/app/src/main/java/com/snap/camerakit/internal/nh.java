package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nh extends t20 {
    public final tb0 a;
    public final t6 b;
    public final ef2 c;

    public nh(tb0 tb0Var, t6 t6Var, ef2 ef2Var) {
        this.a = tb0Var;
        this.b = t6Var;
        this.c = ef2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh)) {
            return false;
        }
        nh nhVar = (nh) obj;
        return this.a.equals(nhVar.a) && this.b.equals(nhVar.b) && this.c.equals(nhVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c21.a(this.b.a, this.a.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ByUri(assetId=" + this.a + ", assetUri=" + this.b + ", encryptionAlgorithm=" + this.c + ')';
    }
}
