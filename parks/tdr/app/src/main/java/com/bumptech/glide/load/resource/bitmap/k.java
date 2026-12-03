package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: CircleCrop.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f15931b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(p116x3.e.f21385a);

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f15931b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(A3.d dVar, Bitmap bitmap, int i5, int i6) {
        return A.d(dVar, bitmap, i5, i6);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        return obj instanceof k;
    }

    @Override // p116x3.e
    public int hashCode() {
        return 1101716364;
    }
}
