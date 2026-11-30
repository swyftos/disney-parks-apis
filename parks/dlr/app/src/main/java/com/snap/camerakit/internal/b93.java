package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import com.snap.camerakit.common.Consumer;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b93 implements ImageProcessor.Input {
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final yp2 f;
    public final boolean g;
    public final int h;

    public b93(int i, int i2, int i3, boolean z, yp2 yp2Var, boolean z2, int i4) {
        vc0.j(yp2Var, "frame");
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
        this.f = yp2Var;
        this.g = z2;
        this.h = i4;
    }

    public static final void e() {
    }

    public final Closeable a(Consumer consumer) {
        vc0.j(consumer, "onFrameAvailable");
        consumer.accept(this);
        return new Closeable() { // from class: com.snap.camerakit.internal.a93
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                b93.e();
            }
        };
    }

    public final void b(int i) {
    }

    public final boolean c() {
        return this.e;
    }

    public final yp2 d() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b93)) {
            return false;
        }
        b93 b93Var = (b93) obj;
        return this.b == b93Var.b && this.c == b93Var.c && this.d == b93Var.d && this.e == b93Var.e && vc0.f(this.f, b93Var.f) && this.g == b93Var.g && this.h == b93Var.h;
    }

    public final int getHeight() {
        return this.c;
    }

    public final int getRotationDegrees() {
        return this.d;
    }

    public final int getWidth() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int iA = xn2.a(this.d, xn2.a(this.c, Integer.hashCode(this.b) * 31, 31), 31);
        boolean z = this.e;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int iHashCode = (this.f.hashCode() + ((iA + r2) * 31)) * 31;
        boolean z2 = this.g;
        return Integer.hashCode(this.h) + ((iHashCode + (z2 ? 1 : z2)) * 31);
    }

    public final ImageProcessor.Input.Frame readFrame() {
        return this.f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleFrameWithCallbackInput(width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", rotationDegrees=");
        sb.append(this.d);
        sb.append(", facingFront=");
        sb.append(this.e);
        sb.append(", frame=");
        sb.append(this.f);
        sb.append(", allowDownscaling=");
        sb.append(this.g);
        sb.append(", outputRotationDegrees=");
        return uh0.a(sb, this.h, ')');
    }
}
