package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class su4 extends c5 {
    public final q84 a;
    public final double b;
    public final vk4 c;
    public final String d;
    public final long e;

    public su4(q84 q84Var, double d, vk4 vk4Var, String str, long j) {
        vc0.j(q84Var, "cameraFacing");
        vc0.j(vk4Var, "mediaType");
        this.a = q84Var;
        this.b = d;
        this.c = vk4Var;
        this.d = str;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su4)) {
            return false;
        }
        su4 su4Var = (su4) obj;
        return this.a == su4Var.a && Double.compare(this.b, su4Var.b) == 0 && this.c == su4Var.c && vc0.f(this.d, su4Var.d) && this.e == su4Var.e;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + c80.a(this.b, this.a.hashCode() * 31, 31)) * 31;
        String str = this.d;
        return Long.hashCode(this.e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnapCreate(cameraFacing=");
        sb.append(this.a);
        sb.append(", recordingTimeSeconds=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", lensId=");
        sb.append(this.d);
        sb.append(", timestamp=");
        return w95.a(sb, this.e, ')');
    }
}
