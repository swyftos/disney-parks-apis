package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1114b implements p116x3.k<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.d f15919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p116x3.k<Bitmap> f15920b;

    public C1114b(A3.d dVar, p116x3.k<Bitmap> kVar) {
        this.f15919a = dVar;
        this.f15920b = kVar;
    }

    @Override // p116x3.k
    public p116x3.c a(p116x3.h hVar) {
        return this.f15920b.a(hVar);
    }

    @Override // p116x3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(p126z3.c<BitmapDrawable> cVar, File file, p116x3.h hVar) {
        return this.f15920b.b((Bitmap) new e(cVar.get().getBitmap(), this.f15919a), file, hVar);
    }
}
