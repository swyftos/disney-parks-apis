package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ct2 {
    public static final ct2 d = new ct2(new ri2[0]);
    public static final my5 e = new jq();
    public final int a;
    public final ri2[] b;
    public int c;

    public ct2(ri2... ri2VarArr) {
        this.b = ri2VarArr;
        this.a = ri2VarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ct2.class == obj.getClass()) {
            ct2 ct2Var = (ct2) obj;
            if (this.a == ct2Var.a && Arrays.equals(this.b, ct2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.b);
        }
        return this.c;
    }
}
