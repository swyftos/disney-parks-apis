package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2529a<DataType> implements p291w3.j<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p291w3.j<DataType, Bitmap> f25395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f25396b;

    public C2529a(Resources resources, p291w3.j<DataType, Bitmap> jVar) {
        this.f25396b = (Resources) Q3.k.d(resources);
        this.f25395a = (p291w3.j) Q3.k.d(jVar);
    }

    @Override // p291w3.j
    public p317y3.c<BitmapDrawable> a(DataType datatype, int i10, int i11, p291w3.h hVar) throws IOException {
        return u.f(this.f25396b, this.f25395a.a(datatype, i10, i11, hVar));
    }

    @Override // p291w3.j
    public boolean b(DataType datatype, p291w3.h hVar) throws IOException {
        return this.f25395a.b(datatype, hVar);
    }
}
