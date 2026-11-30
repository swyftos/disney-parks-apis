package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dl5 extends fv5 {
    public final tb0 a;

    public dl5(tb0 tb0Var) {
        vc0.j(tb0Var, "lensId");
        this.a = tb0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dl5) && vc0.f(this.a, ((dl5) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "QueryCriteria.ById[" + this.a + ']';
    }
}
