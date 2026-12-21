package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f25469c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(p291w3.e.f57961a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25470b;

    public y(int i10) {
        Q3.k.a(i10 > 0, "roundingRadius must be greater than 0.");
        this.f25470b = i10;
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f25469c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f25470b).array());
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(p330z3.d dVar, Bitmap bitmap, int i10, int i11) {
        return A.o(dVar, bitmap, this.f25470b);
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        return (obj instanceof y) && this.f25470b == ((y) obj).f25470b;
    }

    @Override // p291w3.e
    public int hashCode() {
        return Q3.l.p(-569625254, Q3.l.o(this.f25470b));
    }
}
