package com.snap.camerakit.internal;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kw4 extends l65 {
    public final Bitmap a;

    public kw4(Bitmap bitmap) {
        vc0.j(bitmap, "bitmap");
        this.a = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kw4) && vc0.f(this.a, ((kw4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "WithBitmap(bitmap=" + this.a + ')';
    }
}
