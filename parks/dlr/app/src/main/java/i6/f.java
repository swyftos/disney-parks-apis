package i6;

import e6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f implements u.a {
    public final long a;
    public final long b;
    public final long c;

    public f(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && this.b == fVar.b && this.c == fVar.c;
    }

    public int hashCode() {
        return ((((527 + com.google.common.primitives.i.c(this.a)) * 31) + com.google.common.primitives.i.c(this.b)) * 31) + com.google.common.primitives.i.c(this.c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.a + ", modification time=" + this.b + ", timescale=" + this.c;
    }
}
