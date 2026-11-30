package dh;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class q extends f {
    private static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(ug.f.a);

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // dh.f
    protected Bitmap c(xg.d dVar, Bitmap bitmap, int i, int i2) {
        return a0.e(dVar, bitmap, i, i2);
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        return obj instanceof q;
    }

    @Override // ug.f
    public int hashCode() {
        return 1572326941;
    }
}
