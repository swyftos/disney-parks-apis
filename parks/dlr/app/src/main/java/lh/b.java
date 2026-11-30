package lh;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import sh.k;
import xg.h;
import zg.v;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b implements e<Bitmap, BitmapDrawable> {
    private final Resources a;

    public b(Resources resources) {
        this.a = (Resources) k.d(resources);
    }

    @Override // lh.e
    public v<BitmapDrawable> a(v<Bitmap> vVar, h hVar) {
        return gh.v.d(this.a, vVar);
    }
}
