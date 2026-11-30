package gh;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class i extends f {
    private static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(xg.f.a);

    @Override // xg.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // gh.f
    protected Bitmap c(ah.d dVar, Bitmap bitmap, int i, int i2) {
        return a0.b(dVar, bitmap, i, i2);
    }

    @Override // xg.f
    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // xg.f
    public int hashCode() {
        return -599754482;
    }
}
