package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: UnitBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B implements p291w3.j<Bitmap, Bitmap> {
    @Override // p291w3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p317y3.c<Bitmap> a(Bitmap bitmap, int i10, int i11, p291w3.h hVar) {
        return new a(bitmap);
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Bitmap bitmap, p291w3.h hVar) {
        return true;
    }

    /* JADX INFO: compiled from: UnitBitmapDecoder.java */
    private static final class a implements p317y3.c<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f25378a;

        a(Bitmap bitmap) {
            this.f25378a = bitmap;
        }

        @Override // p317y3.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f25378a;
        }

        @Override // p317y3.c
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // p317y3.c
        public int d() {
            return Q3.l.i(this.f25378a);
        }

        @Override // p317y3.c
        public void b() {
        }
    }
}
