package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class li {
    public final int a;
    public final long b;
    public final long c;
    public final double d;
    public final Long e;
    public final xz3 f;

    public li(int i, long j, long j2, double d, Long l, Set set) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = l;
        this.f = xz3.f(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof li)) {
            return false;
        }
        li liVar = (li) obj;
        return this.a == liVar.a && this.b == liVar.b && this.c == liVar.c && Double.compare(this.d, liVar.d) == 0 && ur3.a(this.e, liVar.e) && ur3.a(this.f, liVar.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Double.valueOf(this.d), this.e, this.f});
    }

    public final String toString() {
        return new lx0(li.class.getSimpleName()).a(String.valueOf(this.a), "maxAttempts").a(String.valueOf(this.b), "initialBackoffNanos").a(String.valueOf(this.c), "maxBackoffNanos").a(String.valueOf(this.d), "backoffMultiplier").a(this.e, "perAttemptRecvTimeoutNanos").a(this.f, "retryableStatusCodes").toString();
    }
}
