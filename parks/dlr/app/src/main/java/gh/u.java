package gh;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class u implements xg.j<InputStream, Bitmap> {
    private final d a = new d();

    @Override // xg.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public zg.v<Bitmap> a(InputStream inputStream, int i, int i2, xg.h hVar) throws IOException {
        return this.a.a(ImageDecoder.createSource(sh.a.b(inputStream)), i, i2, hVar);
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, xg.h hVar) throws IOException {
        return true;
    }
}
