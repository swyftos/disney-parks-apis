package ah;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes13.dex */
public class e implements d {
    @Override // ah.d
    public void a(int i) {
    }

    @Override // ah.d
    public void b() {
    }

    @Override // ah.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // ah.d
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // ah.d
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
