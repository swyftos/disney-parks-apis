package dh;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o implements ug.m<Drawable> {
    private final ug.m<Bitmap> b;
    private final boolean c;

    public o(ug.m<Bitmap> mVar, boolean z) {
        this.b = mVar;
        this.c = z;
    }

    private wg.v<Drawable> d(Context context, wg.v<Bitmap> vVar) {
        return u.d(context.getResources(), vVar);
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // ug.m
    public wg.v<Drawable> b(Context context, wg.v<Drawable> vVar, int i, int i2) {
        xg.d dVarF = com.bumptech.glide.b.c(context).f();
        Drawable drawable = vVar.get();
        wg.v<Bitmap> vVarA = n.a(dVarF, drawable, i, i2);
        if (vVarA != null) {
            wg.v<Bitmap> vVarB = this.b.b(context, vVarA, i, i2);
            if (!vVarB.equals(vVarA)) {
                return d(context, vVarB);
            }
            vVarB.a();
            return vVar;
        }
        if (!this.c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    public ug.m<BitmapDrawable> c() {
        return this;
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.b.equals(((o) obj).b);
        }
        return false;
    }

    @Override // ug.f
    public int hashCode() {
        return this.b.hashCode();
    }
}
