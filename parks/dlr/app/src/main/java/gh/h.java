package gh;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h implements xg.j<ByteBuffer, Bitmap> {
    private final d a = new d();

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zg.v<Bitmap> a(ByteBuffer byteBuffer, int i, int i2, xg.h hVar) throws IOException {
        return this.a.a(ImageDecoder.createSource(byteBuffer), i, i2, hVar);
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, xg.h hVar) throws IOException {
        return true;
    }
}
