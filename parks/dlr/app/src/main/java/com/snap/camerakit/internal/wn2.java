package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wn2 {
    public final String a;
    public final Map b;

    public wn2(String str, Map map) {
        this.a = (String) gt0.a(str, "policyName");
        this.b = (Map) gt0.a(map, "rawConfigValue");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wn2) {
            wn2 wn2Var = (wn2) obj;
            if (this.a.equals(wn2Var.a) && this.b.equals(wn2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return new lx0(wn2.class.getSimpleName()).a(this.a, "policyName").a(this.b, "rawConfigValue").toString();
    }
}
