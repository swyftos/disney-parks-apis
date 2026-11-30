package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u64 {
    public final List a;
    public final am1 b;
    public final Object c;

    public u64(List list, am1 am1Var, Object obj) {
        this.a = Collections.unmodifiableList(new ArrayList((Collection) gt0.a(list, "addresses")));
        this.b = (am1) gt0.a(am1Var, "attributes");
        this.c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u64)) {
            return false;
        }
        u64 u64Var = (u64) obj;
        return ur3.a(this.a, u64Var.a) && ur3.a(this.b, u64Var.b) && ur3.a(this.c, u64Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        return new lx0(u64.class.getSimpleName()).a(this.a, "addresses").a(this.b, "attributes").a(this.c, "loadBalancingPolicyConfig").toString();
    }
}
