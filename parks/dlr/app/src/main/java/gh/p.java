package gh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class p implements xg.l<Drawable> {
    private final xg.l<Bitmap> b;
    private final boolean c;

    public p(xg.l<Bitmap> lVar, boolean z) {
        this.b = lVar;
        this.c = z;
    }

    private zg.v<Drawable> d(Context context, zg.v<Bitmap> vVar) {
        return v.d(context.getResources(), vVar);
    }

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // xg.l
    public zg.v<Drawable> b(Context context, zg.v<Drawable> vVar, int i, int i2) {
        ah.d dVarF = com.bumptech.glide.b.c(context).f();
        Drawable drawable = vVar.get();
        zg.v<Bitmap> vVarA = o.a(dVarF, drawable, i, i2);
        if (vVarA != null) {
            zg.v<Bitmap> vVarB = this.b.b(context, vVarA, i, i2);
            if (!vVarB.equals(vVarA)) {
                return d(context, vVarB);
            }
            vVarB.c();
            return vVar;
        }
        if (!this.c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    public xg.l<BitmapDrawable> c() {
        return this;
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.b.equals(((p) obj).b);
        }
        return false;
    }

    @Override // xg.f
    public int hashCode() {
        return this.b.hashCode();
    }
}
