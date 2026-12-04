package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o implements p116x3.l<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p116x3.l<Bitmap> f15959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15960c;

    public o(p116x3.l<Bitmap> lVar, boolean z4) {
        this.f15959b = lVar;
        this.f15960c = z4;
    }

    private p126z3.c<Drawable> d(Context context, p126z3.c<Bitmap> cVar) {
        return u.f(context.getResources(), cVar);
    }

    @Override // p116x3.l
    public p126z3.c<Drawable> a(Context context, p126z3.c<Drawable> cVar, int i5, int i6) {
        A3.d dVarG = com.bumptech.glide.c.d(context).g();
        Drawable drawable = cVar.get();
        p126z3.c<Bitmap> cVarA = n.a(dVarG, drawable, i5, i6);
        if (cVarA != null) {
            p126z3.c<Bitmap> cVarA2 = this.f15959b.a(context, cVarA, i5, i6);
            if (!cVarA2.equals(cVarA)) {
                return d(context, cVarA2);
            }
            cVarA2.b();
            return cVar;
        }
        if (!this.f15960c) {
            return cVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        this.f15959b.b(messageDigest);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f15959b.equals(((o) obj).f15959b);
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        return this.f15959b.hashCode();
    }

    public p116x3.l<BitmapDrawable> c() {
        return this;
    }
}
