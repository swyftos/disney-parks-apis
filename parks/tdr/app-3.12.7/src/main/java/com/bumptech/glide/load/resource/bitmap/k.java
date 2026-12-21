package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: CircleCrop.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f25409b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(p291w3.e.f57961a);

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        messageDigest.update(f25409b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.f
    protected Bitmap c(p330z3.d dVar, Bitmap bitmap, int i10, int i11) {
        return A.d(dVar, bitmap, i10, i11);
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        return obj instanceof k;
    }

    @Override // p291w3.e
    public int hashCode() {
        return 1101716364;
    }
}
