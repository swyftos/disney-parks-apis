package com.snap.camerakit.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pa6 {
    public final String a;
    public final z06 b;
    public final long c;
    public final x20 d;

    public pa6(String str, z06 z06Var, long j, x20 x20Var) {
        this.a = str;
        this.b = (z06) gt0.a(z06Var, "severity");
        this.c = j;
        this.d = x20Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pa6) {
            pa6 pa6Var = (pa6) obj;
            if (ur3.a(this.a, pa6Var.a) && ur3.a(this.b, pa6Var.b) && this.c == pa6Var.c && ur3.a(null, null) && ur3.a(this.d, pa6Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Long.valueOf(this.c), null, this.d});
    }

    public final String toString() {
        return new lx0(pa6.class.getSimpleName()).a(this.a, "description").a(this.b, "severity").a(String.valueOf(this.c), "timestampNanos").a(null, "channelRef").a(this.d, "subchannelRef").toString();
    }
}
