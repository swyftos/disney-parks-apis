package p287w;

import G.A;
import G.B;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import java.io.IOException;
import java.util.Objects;
import p313y.f;
import p313y.q;

/* JADX INFO: renamed from: w.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JpegBytes2CroppedBitmap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5437z implements A<B<byte[]>, B<Bitmap>> {
    C5437z() {
    }

    private Bitmap b(byte[] bArr, Rect rect) throws ImageCaptureException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e10);
        }
    }

    @Override // G.A
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public B<Bitmap> apply(B<byte[]> b10) throws ImageCaptureException {
        Rect rectB = b10.b();
        Bitmap bitmapB = b(b10.c(), rectB);
        f fVarD = b10.d();
        Objects.requireNonNull(fVarD);
        return B.j(bitmapB, fVarD, new Rect(0, 0, bitmapB.getWidth(), bitmapB.getHeight()), b10.f(), q.t(b10.g(), rectB), b10.a());
    }
}
