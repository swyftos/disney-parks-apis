package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements p126z3.c<Bitmap>, p126z3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f15925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.d f15926b;

    public e(Bitmap bitmap, A3.d dVar) {
        this.f15925a = (Bitmap) R3.k.e(bitmap, "Bitmap must not be null");
        this.f15926b = (A3.d) R3.k.e(dVar, "BitmapPool must not be null");
    }

    public static e f(Bitmap bitmap, A3.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // p126z3.b
    public void a() {
        this.f15925a.prepareToDraw();
    }

    @Override // p126z3.c
    public void b() {
        this.f15926b.c(this.f15925a);
    }

    @Override // p126z3.c
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // p126z3.c
    public int d() {
        return R3.l.i(this.f15925a);
    }

    @Override // p126z3.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f15925a;
    }
}
