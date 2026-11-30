package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dp3 extends sb0 {
    public final int a;
    public final boolean b;
    public final long c;

    public dp3(long j, int i, boolean z) {
        this.a = i;
        this.b = z;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp3)) {
            return false;
        }
        dp3 dp3Var = (dp3) obj;
        return this.a == dp3Var.a && this.b == dp3Var.b && this.c == dp3Var.c;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return Long.hashCode(this.c) + ((iHashCode + r1) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatteryInfo(remainingCapacity=");
        sb.append(this.a);
        sb.append(", charging=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return w95.a(sb, this.c, ')');
    }
}
