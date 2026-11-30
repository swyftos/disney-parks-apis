package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m21 {
    public final c74 a;
    public zz0 b = new zz0();
    public boolean c;
    public boolean d;

    public m21(c74 c74Var) {
        this.a = c74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m21.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((m21) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
