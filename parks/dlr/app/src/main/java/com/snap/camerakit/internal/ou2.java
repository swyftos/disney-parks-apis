package com.snap.camerakit.internal;

import android.media.Image;
import com.venuenext.vncoredata.data.storage.StorageUtil;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ou2 extends n43 {
    public final Image a;
    public final int b;
    public final boolean c;
    public final long d;
    public final o00 e;
    public final int f;
    public final boolean g;

    public ou2(Image image, int i, boolean z, long j, o00 o00Var, int i2, boolean z2) {
        vc0.j(image, StorageUtil.StorageKeyNames.IMAGE);
        this.a = image;
        this.b = i;
        this.c = z;
        this.d = j;
        this.e = o00Var;
        this.f = i2;
        this.g = z2;
        if (image.getFormat() == 256) {
            if (o00Var.e <= 0 || o00Var.f <= 0) {
                throw new IllegalArgumentException("cropRect should be non-empty.");
            }
        } else {
            throw new IllegalArgumentException(("Unsupported Image format: [" + image.getFormat() + "].").toString());
        }
    }

    @Override // com.snap.camerakit.internal.n43
    public final boolean a() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.n43
    public final o00 b() {
        return this.e;
    }

    @Override // com.snap.camerakit.internal.n43
    public final boolean c() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.n43
    public final int d() {
        return this.f;
    }

    @Override // com.snap.camerakit.internal.n43
    public final vz2 e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou2)) {
            return false;
        }
        ou2 ou2Var = (ou2) obj;
        return vc0.f(this.a, ou2Var.a) && this.b == ou2Var.b && this.c == ou2Var.c && this.d == ou2Var.d && vc0.f(null, null) && this.e.equals(ou2Var.e) && this.f == ou2Var.f && this.g == ou2Var.g;
    }

    @Override // com.snap.camerakit.internal.n43
    public final int f() {
        return this.b;
    }

    @Override // com.snap.camerakit.internal.n43
    public final long g() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iA = xn2.a(this.b, this.a.hashCode() * 31, 31);
        boolean z = this.c;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iA2 = xn2.a(this.f, (this.e.hashCode() + zj1.a(this.d, (iA + r2) * 31, 961)) * 31, 31);
        boolean z2 = this.g;
        return iA2 + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WithImage(image=");
        sb.append(this.a);
        sb.append(", rotationDegrees=");
        sb.append(this.b);
        sb.append(", mirror=");
        sb.append(this.c);
        sb.append(", timestampNanos=");
        sb.append(this.d);
        sb.append(", processingSize=null, cropRect=");
        sb.append(this.e);
        sb.append(", outputRotationDegrees=");
        sb.append(this.f);
        sb.append(", allowDownscaling=");
        return t42.a(sb, this.g, ')');
    }
}
