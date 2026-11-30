package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bq5 extends i06 {
    public final String a;
    public final String b;

    public bq5(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // com.snap.camerakit.internal.i06
    public final String a() {
        return "content:" + this.a + this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq5)) {
            return false;
        }
        bq5 bq5Var = (bq5) obj;
        return vc0.f(this.a, bq5Var.a) && vc0.f(this.b, bq5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(authority=");
        sb.append(this.a);
        sb.append(", path=");
        return vd5.a(sb, this.b, ')');
    }
}
