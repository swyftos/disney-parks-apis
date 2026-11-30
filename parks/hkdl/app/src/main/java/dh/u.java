package dh;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u implements wg.v<BitmapDrawable>, wg.r {
    private final Resources a;
    private final wg.v<Bitmap> b;

    private u(Resources resources, wg.v<Bitmap> vVar) {
        this.a = (Resources) ph.k.e(resources);
        this.b = (wg.v) ph.k.e(vVar);
    }

    public static wg.v<BitmapDrawable> d(Resources resources, wg.v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new u(resources, vVar);
    }

    @Override // wg.v
    public void a() {
        this.b.a();
    }

    @Override // wg.v
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // wg.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, this.b.get());
    }

    @Override // wg.v
    public int getSize() {
        return this.b.getSize();
    }

    @Override // wg.r
    public void initialize() {
        wg.v<Bitmap> vVar = this.b;
        if (vVar instanceof wg.r) {
            ((wg.r) vVar).initialize();
        }
    }
}
