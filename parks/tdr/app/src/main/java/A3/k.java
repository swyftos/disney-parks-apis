package A3;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: LruPoolStrategy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface k {
    String a(Bitmap bitmap);

    String b(int i5, int i6, Bitmap.Config config);

    void c(Bitmap bitmap);

    Bitmap d(int i5, int i6, Bitmap.Config config);

    int e(Bitmap bitmap);

    Bitmap removeLast();
}
