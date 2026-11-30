package xg;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e implements d {
    @Override // xg.d
    public void a(int i) {
    }

    @Override // xg.d
    public void b() {
    }

    @Override // xg.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // xg.d
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // xg.d
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
