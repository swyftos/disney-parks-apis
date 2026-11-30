package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ks0 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final long e;

    public ks0(double d, double d2, double d3, double d4, long j) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks0)) {
            return false;
        }
        ks0 ks0Var = (ks0) obj;
        return Double.compare(this.a, ks0Var.a) == 0 && Double.compare(this.b, ks0Var.b) == 0 && Double.compare(this.c, ks0Var.c) == 0 && Double.compare(this.d, ks0Var.d) == 0 && this.e == ks0Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + c80.a(this.d, c80.a(this.c, c80.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Statistic(min=");
        sb.append(this.a);
        sb.append(", max=");
        sb.append(this.b);
        sb.append(", average=");
        sb.append(this.c);
        sb.append(", standardDeviation=");
        sb.append(this.d);
        sb.append(", samples=");
        return w95.a(sb, this.e, ')');
    }
}
