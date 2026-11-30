package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ly1 extends c5 {
    public final String a;
    public final long b;

    public ly1(String str, long j) {
        vc0.j(str, "assetId");
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly1)) {
            return false;
        }
        ly1 ly1Var = (ly1) obj;
        return vc0.f(this.a, ly1Var.a) && this.b == ly1Var.b;
    }

    @Override // com.snap.camerakit.internal.q82
    public final long getTimestamp() {
        return this.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LensAssetValidationFailure(assetId=");
        sb.append(this.a);
        sb.append(", timestamp=");
        return w95.a(sb, this.b, ')');
    }
}
