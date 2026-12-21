package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: ResourceBitmapDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class x implements p291w3.j<Uri, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.f f25467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p330z3.d f25468b;

    public x(G3.f fVar, p330z3.d dVar) {
        this.f25467a = fVar;
        this.f25468b = dVar;
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p317y3.c<Bitmap> a(Uri uri, int i10, int i11, p291w3.h hVar) {
        p317y3.c<Drawable> cVarA = this.f25467a.a(uri, i10, i11, hVar);
        if (cVarA == null) {
            return null;
        }
        return n.a(this.f25468b, cVarA.get(), i10, i11);
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(Uri uri, p291w3.h hVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
