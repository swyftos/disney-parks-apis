package gh;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a<DataType> implements xg.j<DataType, BitmapDrawable> {
    private final xg.j<DataType, Bitmap> a;
    private final Resources b;

    public a(Resources resources, xg.j<DataType, Bitmap> jVar) {
        this.b = (Resources) sh.k.d(resources);
        this.a = (xg.j) sh.k.d(jVar);
    }

    @Override // xg.j
    public zg.v<BitmapDrawable> a(DataType datatype, int i, int i2, xg.h hVar) throws IOException {
        return v.d(this.b, this.a.a(datatype, i, i2, hVar));
    }

    @Override // xg.j
    public boolean b(DataType datatype, xg.h hVar) throws IOException {
        return this.a.b(datatype, hVar);
    }
}
