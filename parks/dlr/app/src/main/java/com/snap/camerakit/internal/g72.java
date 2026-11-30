package com.snap.camerakit.internal;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g72 extends yp2 {
    public final Bitmap a;
    public final Consumer b;
    public final float c;
    public final float d;
    public final long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g72(Bitmap bitmap, Consumer consumer) {
        super(consumer);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        vc0.j(bitmap, "bitmap");
        vc0.j(consumer, "callback");
        this.a = bitmap;
        this.b = consumer;
        this.c = Float.NaN;
        this.d = Float.NaN;
        this.e = jElapsedRealtimeNanos;
    }

    public final float a() {
        return this.d;
    }

    public final float d() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.yp2
    public final Consumer e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g72)) {
            return false;
        }
        g72 g72Var = (g72) obj;
        return vc0.f(this.a, g72Var.a) && vc0.f(this.b, g72Var.b) && Float.compare(this.c, g72Var.c) == 0 && Float.compare(this.d, g72Var.d) == 0 && this.e == g72Var.e;
    }

    public final Bitmap f() {
        return this.a;
    }

    public final long getTimestamp() {
        return this.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + bx1.a(bx1.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        return "BitmapFrameWithCallback(width=" + this.a.getWidth() + ", height=" + this.a.getHeight() + "})";
    }
}
