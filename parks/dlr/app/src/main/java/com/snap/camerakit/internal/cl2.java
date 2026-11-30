package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cl2 extends lv2 {
    public final tb0 a;
    public final List b;

    public cl2(tb0 tb0Var) {
        y7 y7Var = y7.a;
        this.a = tb0Var;
        this.b = y7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl2)) {
            return false;
        }
        cl2 cl2Var = (cl2) obj;
        return vc0.f(this.a, cl2Var.a) && vc0.f(this.b, cl2Var.b);
    }

    public final int hashCode() {
        tb0 tb0Var = this.a;
        return this.b.hashCode() + ((tb0Var == null ? 0 : tb0Var.a.hashCode()) * 31);
    }

    public final String toString() {
        return "SelectedByUser(selectedId=" + this.a + ", lensIds=" + this.b + ')';
    }
}
