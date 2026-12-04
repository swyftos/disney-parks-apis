package p108w;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import p098u.G;

/* JADX INFO: compiled from: TakePictureCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
interface V {
    void a(Bitmap bitmap);

    void b();

    void c(ImageCaptureException imageCaptureException);

    void d(n nVar);

    boolean e();

    void f(ImageCaptureException imageCaptureException);

    void g();

    void h(G.h hVar);

    void onCaptureProcessProgressed(int i5);
}
