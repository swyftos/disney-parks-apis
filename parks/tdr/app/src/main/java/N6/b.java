package N6;

import android.media.Image;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class b {
    private final Image a;

    b(Image image) {
        this.a = image;
    }

    final Image a() {
        return this.a;
    }

    final Image.Plane[] b() {
        return this.a.getPlanes();
    }
}
