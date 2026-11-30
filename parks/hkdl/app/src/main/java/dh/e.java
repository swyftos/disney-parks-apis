package dh;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e implements wg.v<Bitmap>, wg.r {
    private final Bitmap a;
    private final xg.d b;

    public e(Bitmap bitmap, xg.d dVar) {
        this.a = (Bitmap) ph.k.f(bitmap, "Bitmap must not be null");
        this.b = (xg.d) ph.k.f(dVar, "BitmapPool must not be null");
    }

    public static e d(Bitmap bitmap, xg.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // wg.v
    public void a() {
        this.b.c(this.a);
    }

    @Override // wg.v
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @Override // wg.v
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.a;
    }

    @Override // wg.v
    public int getSize() {
        return ph.l.h(this.a);
    }

    @Override // wg.r
    public void initialize() {
        this.a.prepareToDraw();
    }
}
