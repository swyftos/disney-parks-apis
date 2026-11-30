package lh;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import xg.h;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements e<Drawable, byte[]> {
    private final ah.d a;
    private final e<Bitmap, byte[]> b;
    private final e<kh.c, byte[]> c;

    public c(ah.d dVar, e<Bitmap, byte[]> eVar, e<kh.c, byte[]> eVar2) {
        this.a = dVar;
        this.b = eVar;
        this.c = eVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static v<kh.c> b(v<Drawable> vVar) {
        return vVar;
    }

    @Override // lh.e
    public v<byte[]> a(v<Drawable> vVar, h hVar) {
        Drawable drawable = vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(gh.e.d(((BitmapDrawable) drawable).getBitmap(), this.a), hVar);
        }
        if (drawable instanceof kh.c) {
            return this.c.a(b(vVar), hVar);
        }
        return null;
    }
}
