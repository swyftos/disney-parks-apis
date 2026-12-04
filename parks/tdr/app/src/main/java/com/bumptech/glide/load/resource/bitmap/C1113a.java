package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapDrawableDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1113a<DataType> implements p116x3.j<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p116x3.j<DataType, Bitmap> f15917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f15918b;

    public C1113a(Resources resources, p116x3.j<DataType, Bitmap> jVar) {
        this.f15918b = (Resources) R3.k.d(resources);
        this.f15917a = (p116x3.j) R3.k.d(jVar);
    }

    @Override // p116x3.j
    public p126z3.c<BitmapDrawable> a(DataType datatype, int i5, int i6, p116x3.h hVar) throws IOException {
        return u.f(this.f15918b, this.f15917a.a(datatype, i5, i6, hVar));
    }

    @Override // p116x3.j
    public boolean b(DataType datatype, p116x3.h hVar) throws IOException {
        return this.f15917a.b(datatype, hVar);
    }
}
