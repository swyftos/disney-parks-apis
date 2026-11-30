package ih;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import dh.u;
import ph.k;
import ug.i;
import wg.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements e<Bitmap, BitmapDrawable> {
    private final Resources a;

    public b(Resources resources) {
        this.a = (Resources) k.e(resources);
    }

    @Override // ih.e
    public v<BitmapDrawable> a(v<Bitmap> vVar, i iVar) {
        return u.d(this.a, vVar);
    }
}
