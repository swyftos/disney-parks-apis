package dh;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g implements ug.k<ByteBuffer, Bitmap> {
    private final m a;

    public g(m mVar) {
        this.a = mVar;
    }

    @Override // ug.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wg.v<Bitmap> b(ByteBuffer byteBuffer, int i, int i2, ug.i iVar) throws IOException {
        return this.a.g(byteBuffer, i, i2, iVar);
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, ug.i iVar) {
        return this.a.q(byteBuffer);
    }
}
