package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class li2 extends c5 {
    public final String a;
    public final long b;

    public li2(String str, long j) {
        vc0.j(str, "lensId");
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof li2)) {
            return false;
        }
        li2 li2Var = (li2) obj;
        return vc0.f(this.a, li2Var.a) && this.b == li2Var.b;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensContentValidationFailure(lensId=");
        sb.append(this.a);
        sb.append(", timestamp=");
        return w95.a(sb, this.b, ')');
    }
}
