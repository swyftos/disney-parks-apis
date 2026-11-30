package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d85 {
    public final String a;
    public final ey4 b;
    public final ey0 c;
    public final int d;
    public final long e;

    public d85(String str, ey4 ey4Var, ey0 ey0Var, int i, long j) {
        this.a = str;
        this.b = ey4Var;
        this.c = ey0Var;
        this.d = i;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d85)) {
            return false;
        }
        d85 d85Var = (d85) obj;
        return this.a.equals(d85Var.a) && this.b.equals(d85Var.b) && this.c.equals(d85Var.c) && this.d == d85Var.d && this.e == d85Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + xn2.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventHandler(name=");
        sb.append(this.a);
        sb.append(", converter=");
        sb.append(this.b);
        sb.append(", publisher=");
        sb.append(this.c);
        sb.append(", countToPublish=");
        sb.append(this.d);
        sb.append(", maxBatchSizeBytesToPublish=");
        return w95.a(sb, this.e, ')');
    }
}
