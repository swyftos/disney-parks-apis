package dh;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements ug.l<BitmapDrawable> {
    private final xg.d a;
    private final ug.l<Bitmap> b;

    public b(xg.d dVar, ug.l<Bitmap> lVar) {
        this.a = dVar;
        this.b = lVar;
    }

    @Override // ug.l
    public ug.c b(ug.i iVar) {
        return this.b.b(iVar);
    }

    @Override // ug.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(wg.v<BitmapDrawable> vVar, File file, ug.i iVar) {
        return this.b.a((Bitmap) new e(vVar.get().getBitmap(), this.a), file, iVar);
    }
}
