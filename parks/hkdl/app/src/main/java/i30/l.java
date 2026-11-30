package i30;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.ByteArrayOutputStream;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class l {
    private Rect cropRect;
    private p data;
    private int imageFormat;
    private boolean previewMirrored;
    private int rotation;
    private int scalingFactor = 1;

    public l(byte[] bArr, int i, int i2, int i3, int i4) {
        this.data = new p(bArr, i, i2);
        this.rotation = i4;
        this.imageFormat = i3;
        if (i * i2 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i + "x" + i2 + " > " + bArr.length);
    }

    public vd0.n a() {
        p pVarA = this.data.h(this.rotation).a(this.cropRect, this.scalingFactor);
        return new vd0.n(pVarA.b(), pVarA.d(), pVarA.c(), 0, 0, pVarA.d(), pVarA.c(), false);
    }

    public Bitmap b(Rect rect, int i) {
        if (rect == null) {
            rect = new Rect(0, 0, this.data.d(), this.data.c());
        } else if (c()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.data.b(), this.imageFormat, this.data.d(), this.data.c(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i;
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.rotation == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.rotation);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }

    public boolean c() {
        return this.rotation % 180 != 0;
    }

    public void d(Rect rect) {
        this.cropRect = rect;
    }

    public void e(boolean z) {
        this.previewMirrored = z;
    }

    public s f(s sVar) {
        float fC = (sVar.c() * this.scalingFactor) + this.cropRect.left;
        float fD = (sVar.d() * this.scalingFactor) + this.cropRect.top;
        if (this.previewMirrored) {
            fC = this.data.d() - fC;
        }
        return new s(fC, fD);
    }
}
