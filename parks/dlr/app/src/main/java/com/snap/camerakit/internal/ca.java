package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ca extends hf0 {
    public final List b;
    public final long c;
    public final long d;

    public ca(List list, long j, long j2) {
        super(((st1) wy4.o(list)).a);
        this.b = list;
        this.c = j;
        this.d = j2;
    }

    @Override // com.snap.camerakit.internal.hf0
    public final long b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca)) {
            return false;
        }
        ca caVar = (ca) obj;
        return vc0.f(this.b, caVar.b) && this.c == caVar.c && this.d == caVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + zj1.a(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Initiated(filterRequests=");
        sb.append(this.b);
        sb.append(", elapsedRealTimeNanos=");
        sb.append(this.c);
        sb.append(", currentTimeMillis=");
        return w95.a(sb, this.d, ')');
    }
}
