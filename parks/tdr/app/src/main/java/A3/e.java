package A3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapPoolAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements d {
    @Override // A3.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // A3.d
    public Bitmap d(int i5, int i6, Bitmap.Config config) {
        return Bitmap.createBitmap(i5, i6, config);
    }

    @Override // A3.d
    public Bitmap e(int i5, int i6, Bitmap.Config config) {
        return d(i5, i6, config);
    }

    @Override // A3.d
    public void b() {
    }

    @Override // A3.d
    public void a(int i5) {
    }
}
