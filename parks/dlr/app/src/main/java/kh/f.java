package kh;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import sh.k;
import xg.l;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class f implements l<c> {
    private final l<Bitmap> b;

    public f(l<Bitmap> lVar) {
        this.b = (l) k.d(lVar);
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // xg.l
    public v<c> b(Context context, v<c> vVar, int i, int i2) {
        c cVar = vVar.get();
        v<Bitmap> eVar = new gh.e(cVar.e(), com.bumptech.glide.b.c(context).f());
        v<Bitmap> vVarB = this.b.b(context, eVar, i, i2);
        if (!eVar.equals(vVarB)) {
            eVar.c();
        }
        cVar.n(this.b, vVarB.get());
        return vVar;
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.b.equals(((f) obj).b);
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        return this.b.hashCode();
    }
}
