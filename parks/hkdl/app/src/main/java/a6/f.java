package a6;

import x5.u;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f implements u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f609c;

    public f(long j6, long j7, long j8) {
        this.f607a = j6;
        this.f608b = j7;
        this.f609c = j8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f607a == fVar.f607a && this.f608b == fVar.f608b && this.f609c == fVar.f609c;
    }

    public int hashCode() {
        return ((((527 + com.google.common.primitives.i.c(this.f607a)) * 31) + com.google.common.primitives.i.c(this.f608b)) * 31) + com.google.common.primitives.i.c(this.f609c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f607a + ", modification time=" + this.f608b + ", timescale=" + this.f609c;
    }
}
