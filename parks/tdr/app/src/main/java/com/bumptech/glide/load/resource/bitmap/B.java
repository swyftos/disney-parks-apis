package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class B implements p116x3.j<Bitmap, Bitmap> {
    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<Bitmap> a(Bitmap bitmap, int i5, int i6, p116x3.h hVar) {
        return new a(bitmap);
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Bitmap bitmap, p116x3.h hVar) {
        return true;
    }

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements p126z3.c<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f15900a;

        a(Bitmap bitmap) {
            this.f15900a = bitmap;
        }

        @Override // p126z3.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f15900a;
        }

        @Override // p126z3.c
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // p126z3.c
        public int d() {
            return R3.l.i(this.f15900a);
        }

        @Override // p126z3.c
        public void b() {
        }
    }
}
