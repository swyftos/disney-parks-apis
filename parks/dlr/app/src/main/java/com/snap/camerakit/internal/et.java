package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class et {
    public final List a;
    public final am1 b;
    public final o8 c;

    public et(List list, am1 am1Var, o8 o8Var) {
        this.a = Collections.unmodifiableList(new ArrayList(list));
        this.b = (am1) gt0.a(am1Var, "attributes");
        this.c = o8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof et)) {
            return false;
        }
        et etVar = (et) obj;
        return ur3.a(this.a, etVar.a) && ur3.a(this.b, etVar.b) && ur3.a(this.c, etVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        return new lx0(et.class.getSimpleName()).a(this.a, "addresses").a(this.b, "attributes").a(this.c, "serviceConfig").toString();
    }
}
