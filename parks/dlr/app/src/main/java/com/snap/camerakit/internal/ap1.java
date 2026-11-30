package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ap1 {
    public static final ap1 i = new ap1(true, true, false, false, false, false, true, false);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public ap1(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap1)) {
            return false;
        }
        ap1 ap1Var = (ap1) obj;
        return this.a == ap1Var.a && this.b == ap1Var.b && this.c == ap1Var.c && this.d == ap1Var.d && this.e == ap1Var.e && this.f == ap1Var.f && this.g == ap1Var.g && this.h == ap1Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = r0 * 31;
        boolean z2 = this.b;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (i2 + r2) * 31;
        boolean z3 = this.c;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i4 = (i3 + r3) * 31;
        boolean z4 = this.d;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i5 = (i4 + r4) * 31;
        boolean z5 = this.e;
        ?? r5 = z5;
        if (z5) {
            r5 = 1;
        }
        int i6 = (i5 + r5) * 31;
        boolean z6 = this.f;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = (i6 + r6) * 31;
        boolean z7 = this.g;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int i8 = (i7 + r7) * 31;
        boolean z8 = this.h;
        return i8 + (z8 ? 1 : z8);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackingConfiguration(asyncMode=");
        sb.append(this.a);
        sb.append(", asyncInitialization=");
        sb.append(this.b);
        sb.append(", cacheByTimestamp=");
        sb.append(this.c);
        sb.append(", useTimestampAsCurrentTime=");
        sb.append(this.d);
        sb.append(", postCaptureMode=");
        sb.append(this.e);
        sb.append(", transcodingMode=");
        sb.append(this.f);
        sb.append(", enableAlpha=");
        sb.append(this.g);
        sb.append(", useDeviceOrientationForFaceDetection=");
        return t42.a(sb, this.h, ')');
    }
}
