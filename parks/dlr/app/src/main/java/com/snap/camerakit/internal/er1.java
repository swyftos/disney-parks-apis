package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class er1 {
    public static final er1 c = new er1(wy4.r(new ArrayList()), null);
    public final Set a;
    public final ah1 b;

    public er1(Set set, ah1 ah1Var) {
        this.a = set;
        this.b = ah1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof er1)) {
            return false;
        }
        er1 er1Var = (er1) obj;
        return vc0.f(er1Var.a, this.a) && vc0.f(er1Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        ah1 ah1Var = this.b;
        return iHashCode + (ah1Var != null ? ah1Var.hashCode() : 0);
    }
}
