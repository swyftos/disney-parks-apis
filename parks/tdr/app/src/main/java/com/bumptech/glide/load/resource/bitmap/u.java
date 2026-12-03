package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: LazyBitmapDrawableResource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u implements p126z3.c<BitmapDrawable>, p126z3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f15980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p126z3.c<Bitmap> f15981b;

    private u(Resources resources, p126z3.c<Bitmap> cVar) {
        this.f15980a = (Resources) R3.k.d(resources);
        this.f15981b = (p126z3.c) R3.k.d(cVar);
    }

    public static p126z3.c<BitmapDrawable> f(Resources resources, p126z3.c<Bitmap> cVar) {
        if (cVar == null) {
            return null;
        }
        return new u(resources, cVar);
    }

    @Override // p126z3.b
    public void a() {
        p126z3.c<Bitmap> cVar = this.f15981b;
        if (cVar instanceof p126z3.b) {
            ((p126z3.b) cVar).a();
        }
    }

    @Override // p126z3.c
    public void b() {
        this.f15981b.b();
    }

    @Override // p126z3.c
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // p126z3.c
    public int d() {
        return this.f15981b.d();
    }

    @Override // p126z3.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f15980a, this.f15981b.get());
    }
}
