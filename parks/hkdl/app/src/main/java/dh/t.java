package dh;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class t implements ug.k<InputStream, Bitmap> {
    private final d a = new d();

    @Override // ug.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wg.v<Bitmap> b(InputStream inputStream, int i, int i2, ug.i iVar) throws IOException {
        return this.a.b(ImageDecoder.createSource(ph.a.b(inputStream)), i, i2, iVar);
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, ug.i iVar) throws IOException {
        return true;
    }
}
