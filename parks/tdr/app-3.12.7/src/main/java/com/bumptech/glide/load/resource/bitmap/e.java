package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements p317y3.c<Bitmap>, p317y3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f25403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.d f25404b;

    public e(Bitmap bitmap, p330z3.d dVar) {
        this.f25403a = (Bitmap) Q3.k.e(bitmap, "Bitmap must not be null");
        this.f25404b = (p330z3.d) Q3.k.e(dVar, "BitmapPool must not be null");
    }

    public static e f(Bitmap bitmap, p330z3.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // p317y3.b
    public void a() {
        this.f25403a.prepareToDraw();
    }

    @Override // p317y3.c
    public void b() {
        this.f25404b.c(this.f25403a);
    }

    @Override // p317y3.c
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // p317y3.c
    public int d() {
        return Q3.l.i(this.f25403a);
    }

    @Override // p317y3.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f25403a;
    }
}
