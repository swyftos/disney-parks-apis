package gh;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class v implements zg.v<BitmapDrawable>, zg.r {
    private final Resources a;
    private final zg.v<Bitmap> b;

    private v(Resources resources, zg.v<Bitmap> vVar) {
        this.a = (Resources) sh.k.d(resources);
        this.b = (zg.v) sh.k.d(vVar);
    }

    public static zg.v<BitmapDrawable> d(Resources resources, zg.v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new v(resources, vVar);
    }

    @Override // zg.v
    public Class<BitmapDrawable> a() {
        return BitmapDrawable.class;
    }

    @Override // zg.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, this.b.get());
    }

    @Override // zg.v
    public void c() {
        this.b.c();
    }

    @Override // zg.v
    public int getSize() {
        return this.b.getSize();
    }

    @Override // zg.r
    public void initialize() {
        zg.v<Bitmap> vVar = this.b;
        if (vVar instanceof zg.r) {
            ((zg.r) vVar).initialize();
        }
    }
}
