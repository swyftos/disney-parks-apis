package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BitmapDrawableEncoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2530b implements p291w3.k<BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.d f25397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p291w3.k<Bitmap> f25398b;

    public C2530b(p330z3.d dVar, p291w3.k<Bitmap> kVar) {
        this.f25397a = dVar;
        this.f25398b = kVar;
    }

    @Override // p291w3.k
    public p291w3.c a(p291w3.h hVar) {
        return this.f25398b.a(hVar);
    }

    @Override // p291w3.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(p317y3.c<BitmapDrawable> cVar, File file, p291w3.h hVar) {
        return this.f25398b.b((Bitmap) new e(cVar.get().getBitmap(), this.f25397a), file, hVar);
    }
}
