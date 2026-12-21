package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: LazyBitmapDrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u implements p317y3.c<BitmapDrawable>, p317y3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f25458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p317y3.c<Bitmap> f25459b;

    private u(Resources resources, p317y3.c<Bitmap> cVar) {
        this.f25458a = (Resources) Q3.k.d(resources);
        this.f25459b = (p317y3.c) Q3.k.d(cVar);
    }

    public static p317y3.c<BitmapDrawable> f(Resources resources, p317y3.c<Bitmap> cVar) {
        if (cVar == null) {
            return null;
        }
        return new u(resources, cVar);
    }

    @Override // p317y3.b
    public void a() {
        p317y3.c<Bitmap> cVar = this.f25459b;
        if (cVar instanceof p317y3.b) {
            ((p317y3.b) cVar).a();
        }
    }

    @Override // p317y3.c
    public void b() {
        this.f25459b.b();
    }

    @Override // p317y3.c
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // p317y3.c
    public int d() {
        return this.f25459b.d();
    }

    @Override // p317y3.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f25458a, this.f25459b.get());
    }
}
