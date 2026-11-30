package ih;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import ug.i;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c implements e<Drawable, byte[]> {
    private final xg.d a;
    private final e<Bitmap, byte[]> b;
    private final e<hh.c, byte[]> c;

    public c(xg.d dVar, e<Bitmap, byte[]> eVar, e<hh.c, byte[]> eVar2) {
        this.a = dVar;
        this.b = eVar;
        this.c = eVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static v<hh.c> b(v<Drawable> vVar) {
        return vVar;
    }

    @Override // ih.e
    public v<byte[]> a(v<Drawable> vVar, i iVar) {
        Drawable drawable = vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(dh.e.d(((BitmapDrawable) drawable).getBitmap(), this.a), iVar);
        }
        if (drawable instanceof hh.c) {
            return this.c.a(b(vVar), iVar);
        }
        return null;
    }
}
