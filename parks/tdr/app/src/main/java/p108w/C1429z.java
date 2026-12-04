package p108w;

import G.A;
import G.B;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import java.io.IOException;
import java.util.Objects;
import p117y.f;
import p117y.q;

/* JADX INFO: renamed from: w.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JpegBytes2CroppedBitmap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1429z implements A<B<byte[]>, B<Bitmap>> {
    C1429z() {
    }

    private Bitmap b(byte[] bArr, Rect rect) throws ImageCaptureException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e5) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e5);
        }
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<Bitmap> apply(B<byte[]> b5) throws ImageCaptureException {
        Rect rectB = b5.b();
        Bitmap bitmapB = b(b5.c(), rectB);
        f fVarD = b5.d();
        Objects.requireNonNull(fVarD);
        return B.j(bitmapB, fVarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), b5.f(), q.t(b5.g(), rectB), b5.a());
    }
}
