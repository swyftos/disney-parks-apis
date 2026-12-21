package I3;

import Q3.k;
import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import p291w3.l;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f implements l<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l<Bitmap> f2746b;

    public f(l<Bitmap> lVar) {
        this.f2746b = (l) k.d(lVar);
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        this.f2746b.a(messageDigest);
    }

    @Override // p291w3.l
    public p317y3.c<c> b(Context context, p317y3.c<c> cVar, int i10, int i11) {
        c cVar2 = cVar.get();
        p317y3.c<Bitmap> eVar = new com.bumptech.glide.load.resource.bitmap.e(cVar2.e(), com.bumptech.glide.c.d(context).g());
        p317y3.c<Bitmap> cVarB = this.f2746b.b(context, eVar, i10, i11);
        if (!eVar.equals(cVarB)) {
            eVar.b();
        }
        cVar2.m(this.f2746b, cVarB.get());
        return cVar;
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2746b.equals(((f) obj).f2746b);
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        return this.f2746b.hashCode();
    }
}
