package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hp3 extends i65 {
    public final ly3 a;

    public hp3(ly3 ly3Var) {
        vc0.j(ly3Var, "cameraFacing");
        this.a = ly3Var;
    }

    @Override // com.snap.camerakit.internal.i65
    public final ly3 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hp3) && this.a == ((hp3) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotStreaming(cameraFacing=" + this.a + ')';
    }
}
