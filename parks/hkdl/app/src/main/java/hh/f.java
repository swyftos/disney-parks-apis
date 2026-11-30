package hh;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import ph.k;
import ug.m;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class f implements m<c> {
    private final m<Bitmap> b;

    public f(m<Bitmap> mVar) {
        this.b = (m) k.e(mVar);
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // ug.m
    public v<c> b(Context context, v<c> vVar, int i, int i2) {
        c cVar = vVar.get();
        v<Bitmap> eVar = new dh.e(cVar.e(), com.bumptech.glide.b.c(context).f());
        v<Bitmap> vVarB = this.b.b(context, eVar, i, i2);
        if (!eVar.equals(vVarB)) {
            eVar.a();
        }
        cVar.n(this.b, vVarB.get());
        return vVar;
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.b.equals(((f) obj).b);
        }
        return false;
    }

    @Override // ug.f
    public int hashCode() {
        return this.b.hashCode();
    }
}
