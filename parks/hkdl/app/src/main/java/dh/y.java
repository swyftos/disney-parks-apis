package dh;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y extends f {
    private static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(ug.f.a);
    private final int b;

    public y(int i) {
        ph.k.b(i > 0, "roundingRadius must be greater than 0.");
        this.b = i;
    }

    @Override // ug.f
    public void a(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // dh.f
    protected Bitmap c(xg.d dVar, Bitmap bitmap, int i, int i2) {
        return a0.n(dVar, bitmap, this.b);
    }

    @Override // ug.f
    public boolean equals(Object obj) {
        return (obj instanceof y) && this.b == ((y) obj).b;
    }

    @Override // ug.f
    public int hashCode() {
        return ph.l.o(-569625254, ph.l.n(this.b));
    }
}
