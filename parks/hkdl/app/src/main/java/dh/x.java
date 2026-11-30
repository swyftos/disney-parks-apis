package dh;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class x implements ug.k<Uri, Bitmap> {
    private final fh.e a;
    private final xg.d b;

    public x(fh.e eVar, xg.d dVar) {
        this.a = eVar;
        this.b = dVar;
    }

    @Override // ug.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public wg.v<Bitmap> b(Uri uri, int i, int i2, ug.i iVar) {
        wg.v<Drawable> vVarB = this.a.b(uri, i, i2, iVar);
        if (vVarB == null) {
            return null;
        }
        return n.a(this.b, vVarB.get(), i, i2);
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Uri uri, ug.i iVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
