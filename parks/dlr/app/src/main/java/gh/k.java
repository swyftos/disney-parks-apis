package gh;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class k extends f {
    private static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(xg.f.a);

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // gh.f
    protected Bitmap c(ah.d dVar, Bitmap bitmap, int i, int i2) {
        return a0.d(dVar, bitmap, i, i2);
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        return obj instanceof k;
    }

    @Override // xg.f
    public int hashCode() {
        return 1101716364;
    }
}
