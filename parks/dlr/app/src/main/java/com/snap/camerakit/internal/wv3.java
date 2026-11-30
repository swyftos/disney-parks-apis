package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wv3 {
    public static final wv3 d = new wv3(null, lg2.e, false);
    public final o31 a;
    public final lg2 b;
    public final boolean c;

    public wv3(o31 o31Var, lg2 lg2Var, boolean z) {
        this.a = o31Var;
        this.b = (lg2) gt0.a(lg2Var, "status");
        this.c = z;
    }

    public static wv3 a(lg2 lg2Var) {
        if (lg2Var.f()) {
            throw new IllegalArgumentException("error status shouldn't be OK");
        }
        return new wv3(null, lg2Var, false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wv3)) {
            return false;
        }
        wv3 wv3Var = (wv3) obj;
        return ur3.a(this.a, wv3Var.a) && ur3.a(this.b, wv3Var.b) && ur3.a(null, null) && this.c == wv3Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        return new lx0(wv3.class.getSimpleName()).a(this.a, "subchannel").a(null, "streamTracerFactory").a(this.b, "status").a(String.valueOf(this.c), "drop").toString();
    }
}
