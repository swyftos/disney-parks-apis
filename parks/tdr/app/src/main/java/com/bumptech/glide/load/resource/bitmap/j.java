package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: CenterInside.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f15930b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(p116x3.e.f21385a);

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f15930b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(A3.d dVar, Bitmap bitmap, int i5, int i6) {
        return A.c(dVar, bitmap, i5, i6);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // p116x3.e
    public int hashCode() {
        return -670243078;
    }
}
