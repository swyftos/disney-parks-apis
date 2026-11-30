package com.disney.wdpro.facialpass.compression;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.disney.wdpro.facialpass.Utils.ImageUtils;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
class CompressEngine {
    private boolean focusAlpha;
    private File outputFile;
    private int quality;
    private InputStreamProvider sourceStream;
    private int srcHeight;
    private int srcWidth;

    CompressEngine(InputStreamProvider inputStreamProvider, File file, boolean z, int i) throws IOException {
        this.outputFile = file;
        this.sourceStream = inputStreamProvider;
        this.focusAlpha = z;
        this.quality = i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        NBSBitmapFactoryInstrumentation.decodeStream(inputStreamProvider.open(), null, options);
        this.srcWidth = options.outWidth;
        this.srcHeight = options.outHeight;
    }

    private int computeSampleSize() {
        int i = this.srcWidth;
        if (i % 2 == 1) {
            i++;
        }
        this.srcWidth = i;
        int i2 = this.srcHeight;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.srcHeight = i2;
        int iMax = Math.max(i, i2);
        float fMin = Math.min(this.srcWidth, this.srcHeight) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax > 4990 && iMax < 10240) {
            return 4;
        }
        int i4 = iMax / 1280;
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    public static boolean needCompress(int i, File file) {
        if (i > 0) {
            return file.exists() && file.length() > ((long) (i << 10));
        }
        return true;
    }

    private Bitmap rotatingImage(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    File compress() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = computeSampleSize();
        Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(this.sourceStream.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileOutputStream fileOutputStream = new FileOutputStream(this.outputFile);
        if (ImageUtils.isJPGFormat(this.sourceStream.open())) {
            bitmapDecodeStream = rotatingImage(bitmapDecodeStream, ImageUtils.getOrientation(this.sourceStream.open()));
        }
        if (this.focusAlpha) {
            bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, this.quality, byteArrayOutputStream);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
        } else {
            bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, this.quality, byteArrayOutputStream);
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
        }
        bitmapDecodeStream.recycle();
        fileOutputStream.flush();
        Utils.close(fileOutputStream);
        Utils.close(byteArrayOutputStream);
        return this.outputFile;
    }
}
