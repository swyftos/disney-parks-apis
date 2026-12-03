package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f15991c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(p116x3.e.f21385a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15992b;

    public y(int i5) {
        R3.k.a(i5 > 0, "roundingRadius must be greater than 0.");
        this.f15992b = i5;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f15991c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f15992b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(A3.d dVar, Bitmap bitmap, int i5, int i6) {
        return A.o(dVar, bitmap, this.f15992b);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        return (obj instanceof y) && this.f15992b == ((y) obj).f15992b;
    }

    @Override // p116x3.e
    public int hashCode() {
        return R3.l.p(-569625254, R3.l.o(this.f15992b));
    }
}
