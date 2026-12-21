package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o implements p291w3.l<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p291w3.l<Bitmap> f25437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25438c;

    public o(p291w3.l<Bitmap> lVar, boolean z10) {
        this.f25437b = lVar;
        this.f25438c = z10;
    }

    private p317y3.c<Drawable> d(Context context, p317y3.c<Bitmap> cVar) {
        return u.f(context.getResources(), cVar);
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        this.f25437b.a(messageDigest);
    }

    @Override // p291w3.l
    public p317y3.c<Drawable> b(Context context, p317y3.c<Drawable> cVar, int i10, int i11) {
        p330z3.d dVarG = com.bumptech.glide.c.d(context).g();
        Drawable drawable = cVar.get();
        p317y3.c<Bitmap> cVarA = n.a(dVarG, drawable, i10, i11);
        if (cVarA != null) {
            p317y3.c<Bitmap> cVarB = this.f25437b.b(context, cVarA, i10, i11);
            if (!cVarB.equals(cVarA)) {
                return d(context, cVarB);
            }
            cVarB.b();
            return cVar;
        }
        if (!this.f25438c) {
            return cVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f25437b.equals(((o) obj).f25437b);
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        return this.f25437b.hashCode();
    }

    public p291w3.l<BitmapDrawable> c() {
        return this;
    }
}
