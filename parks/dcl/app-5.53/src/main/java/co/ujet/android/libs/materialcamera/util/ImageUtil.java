package co.ujet.android.libs.materialcamera.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Handler;
import co.ujet.android.libs.materialcamera.ICallback;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public class ImageUtil {
    public static Bitmap a(String str, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int iRound;
        int iRound2 = 1;
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 6) {
                i3 = 90;
            } else if (attributeInt == 3) {
                i3 = 180;
            } else {
                i3 = attributeInt == 8 ? 270 : 0;
            }
        } catch (IOException e) {
            LogInstrumentation.e("exif", "Error when trying to get exif data from : " + str, e);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactoryInstrumentation.decodeFile(str, options);
        if (i3 == 90 || i3 == 270) {
            i4 = options.outHeight;
            i5 = options.outWidth;
        } else {
            i5 = options.outHeight;
            i4 = options.outWidth;
        }
        if ((i5 > i2 || i4 > i) && (iRound2 = Math.round(i5 / i2)) >= (iRound = Math.round(i4 / i))) {
            iRound2 = iRound;
        }
        options.inSampleSize = iRound2;
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactoryInstrumentation.decodeFile(str, options);
        if (bitmapDecodeFile == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.preRotate(i3);
        return Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
    }

    public static void a(final byte[] bArr, final File file, final ICallback iCallback) {
        final Handler handler = new Handler();
        new Thread() { // from class: co.ujet.android.libs.materialcamera.util.ImageUtil.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(bArr);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    handler.post(new Runnable() { // from class: co.ujet.android.libs.materialcamera.util.ImageUtil.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            iCallback.a(null);
                        }
                    });
                } catch (Exception e) {
                    handler.post(new Runnable() { // from class: co.ujet.android.libs.materialcamera.util.ImageUtil.1.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            iCallback.a(e);
                        }
                    });
                }
            }
        }.start();
    }
}
