package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class x implements p116x3.j<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H3.f f15989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A3.d f15990b;

    public x(H3.f fVar, A3.d dVar) {
        this.f15989a = fVar;
        this.f15990b = dVar;
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p126z3.c<Bitmap> a(Uri uri, int i5, int i6, p116x3.h hVar) {
        p126z3.c<Drawable> cVarA = this.f15989a.a(uri, i5, i6, hVar);
        if (cVarA == null) {
            return null;
        }
        return n.a(this.f15990b, cVarA.get(), i5, i6);
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri, p116x3.h hVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
