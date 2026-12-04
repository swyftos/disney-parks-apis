package J3;

import R3.k;
import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import p116x3.l;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f implements l<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l<Bitmap> f1443b;

    public f(l<Bitmap> lVar) {
        this.f1443b = (l) k.d(lVar);
    }

    @Override // p116x3.l
    public p126z3.c<c> a(Context context, p126z3.c<c> cVar, int i5, int i6) {
        c cVar2 = cVar.get();
        p126z3.c<Bitmap> eVar = new com.bumptech.glide.load.resource.bitmap.e(cVar2.e(), com.bumptech.glide.c.d(context).g());
        p126z3.c<Bitmap> cVarA = this.f1443b.a(context, eVar, i5, i6);
        if (!eVar.equals(cVarA)) {
            eVar.b();
        }
        cVar2.m(this.f1443b, cVarA.get());
        return cVar;
    }

    @Override // p116x3.e
    public void b(MessageDigest messageDigest) {
        this.f1443b.b(messageDigest);
    }

    @Override // p116x3.e
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f1443b.equals(((f) obj).f1443b);
        }
        return false;
    }

    @Override // p116x3.e
    public int hashCode() {
        return this.f1443b.hashCode();
    }
}
