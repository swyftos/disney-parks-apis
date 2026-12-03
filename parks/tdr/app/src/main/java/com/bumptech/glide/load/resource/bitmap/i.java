package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: CenterCrop.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f15929b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(p116x3.e.f21385a);

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f15929b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(A3.d dVar, Bitmap bitmap, int i5, int i6) {
        return A.b(dVar, bitmap, i5, i6);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // p116x3.e
    public int hashCode() {
        return -599754482;
    }
}
