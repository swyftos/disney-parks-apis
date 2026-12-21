package p287w;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.n;
import p261u.G;

/* JADX INFO: compiled from: TakePictureCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
interface V {
    void a(Bitmap bitmap);

    void b();

    void c(ImageCaptureException imageCaptureException);

    void d(n nVar);

    boolean e();

    void f(ImageCaptureException imageCaptureException);

    void g();

    void h(G.h hVar);

    void onCaptureProcessProgressed(int i10);
}
