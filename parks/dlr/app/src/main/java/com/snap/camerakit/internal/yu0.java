package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yu0 extends s41 {
    public final gr a;
    public final gr b;
    public final long c = -1;
    public final long d;

    public yu0(gr grVar, gr grVar2, long j) {
        this.a = grVar;
        this.b = grVar2;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yu0)) {
            return false;
        }
        yu0 yu0Var = (yu0) obj;
        return vc0.f(this.a, yu0Var.a) && vc0.f(this.b, yu0Var.b) && this.c == yu0Var.c && this.d == yu0Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + zj1.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(uri=");
        sb.append(this.a);
        sb.append(", thumbnailUri=");
        sb.append(this.b);
        sb.append(", creationDate=");
        sb.append(this.c);
        sb.append(", durationMs=");
        return w95.a(sb, this.d, ')');
    }
}
