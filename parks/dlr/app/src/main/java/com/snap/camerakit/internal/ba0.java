package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ba0 extends c5 {
    public final String a;
    public final String b;
    public final long c;

    public ba0(String str, String str2, long j) {
        vc0.j(str, "name");
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba0)) {
            return false;
        }
        ba0 ba0Var = (ba0) obj;
        return vc0.f(this.a, ba0Var.a) && vc0.f(this.b, ba0Var.b) && this.c == ba0Var.c;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdjustmentRemoved(name=");
        sb.append(this.a);
        sb.append(", lensId=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return w95.a(sb, this.c, ')');
    }
}
