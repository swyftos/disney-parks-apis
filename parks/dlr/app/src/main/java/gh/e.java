package gh;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e implements zg.v<Bitmap>, zg.r {
    private final Bitmap a;
    private final ah.d b;

    public e(Bitmap bitmap, ah.d dVar) {
        this.a = (Bitmap) sh.k.e(bitmap, "Bitmap must not be null");
        this.b = (ah.d) sh.k.e(dVar, "BitmapPool must not be null");
    }

    public static e d(Bitmap bitmap, ah.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, dVar);
    }

    @Override // zg.v
    public Class<Bitmap> a() {
        return Bitmap.class;
    }

    @Override // zg.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.a;
    }

    @Override // zg.v
    public void c() {
        this.b.c(this.a);
    }

    @Override // zg.v
    public int getSize() {
        return sh.l.h(this.a);
    }

    @Override // zg.r
    public void initialize() {
        this.a.prepareToDraw();
    }
}
