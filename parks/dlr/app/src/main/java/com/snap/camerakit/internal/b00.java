package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b00 extends ha0 {
    public final ec2 a;

    /* JADX WARN: Multi-variable type inference failed */
    public b00(fv3 fv3Var) {
        this.a = (ec2) fv3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b00) && this.a.equals(((b00) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Interactive(touchHandler=" + this.a + ')';
    }
}
