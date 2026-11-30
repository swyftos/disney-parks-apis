package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n85 {
    public String a = "unknown-authority";
    public am1 b = am1.b;
    public String c;
    public wv0 d;

    public final boolean equals(Object obj) {
        if (!(obj instanceof n85)) {
            return false;
        }
        n85 n85Var = (n85) obj;
        return this.a.equals(n85Var.a) && this.b.equals(n85Var.b) && ur3.a(this.c, n85Var.c) && ur3.a(this.d, n85Var.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }
}
