package com.snap.camerakit.internal;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fw3 {
    public static final fw3 b = new fw3(new x91(new SparseBooleanArray()));
    public final x91 a;

    static {
        new jq();
    }

    public fw3(x91 x91Var) {
        this.a = x91Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fw3) {
            return this.a.equals(((fw3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
