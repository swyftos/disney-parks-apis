package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vz extends c5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public vz(String str, String str2, String str3, String str4, long j) {
        vc0.j(str, "name");
        vc0.j(str3, "propertyKey");
        vc0.j(str4, "propertyValue");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz)) {
            return false;
        }
        vz vzVar = (vz) obj;
        return vc0.f(this.a, vzVar.a) && vc0.f(this.b, vzVar.b) && vc0.f(this.c, vzVar.c) && vc0.f(this.d, vzVar.d) && this.e == vzVar.e;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Long.hashCode(this.e) + c21.a(this.d, c21.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdjustmentChanged(name=");
        sb.append(this.a);
        sb.append(", lensId=");
        sb.append(this.b);
        sb.append(", propertyKey=");
        sb.append(this.c);
        sb.append(", propertyValue=");
        sb.append(this.d);
        sb.append(", timestamp=");
        return w95.a(sb, this.e, ')');
    }
}
