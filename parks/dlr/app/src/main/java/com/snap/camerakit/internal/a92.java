package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a92 {
    public static final a92 b;
    public final u43 a;

    static {
        mk2 mk2Var = u43.b;
        b = new a92(if5.e);
        new jq();
    }

    public a92(List list) {
        this.a = u43.g(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a92.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((a92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
