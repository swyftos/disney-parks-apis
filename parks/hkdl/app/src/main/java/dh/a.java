package dh;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a<DataType> implements ug.k<DataType, BitmapDrawable> {
    private final ug.k<DataType, Bitmap> a;
    private final Resources b;

    public a(Resources resources, ug.k<DataType, Bitmap> kVar) {
        this.b = (Resources) ph.k.e(resources);
        this.a = (ug.k) ph.k.e(kVar);
    }

    @Override // ug.k
    public boolean a(DataType datatype, ug.i iVar) throws IOException {
        return this.a.a(datatype, iVar);
    }

    @Override // ug.k
    public wg.v<BitmapDrawable> b(DataType datatype, int i, int i2, ug.i iVar) throws IOException {
        return u.d(this.b, this.a.b(datatype, i, i2, iVar));
    }
}
