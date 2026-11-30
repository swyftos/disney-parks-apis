package gh;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b implements xg.k<BitmapDrawable> {
    private final ah.d a;
    private final xg.k<Bitmap> b;

    public b(ah.d dVar, xg.k<Bitmap> kVar) {
        this.a = dVar;
        this.b = kVar;
    }

    @Override // xg.k
    public xg.c a(xg.h hVar) {
        return this.b.a(hVar);
    }

    @Override // xg.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean b(zg.v<BitmapDrawable> vVar, File file, xg.h hVar) {
        return this.b.b((Bitmap) new e(vVar.get().getBitmap(), this.a), file, hVar);
    }
}
