package com.newrelic.agent.android.sessionReplay;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import yj.ge;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class ImageCompressionUtils {
    private static final int DEFAULT_WEBP_QUALITY = 10;
    private static final String LOG_TAG = "ImageCompressionUtils";

    public static String bitmapToBase64(Bitmap bitmap) {
        return bitmapToBase64(bitmap, 10);
    }

    public static String toImageDataUrl(String str) {
        if (str == null) {
            return null;
        }
        return "data:image/webp;base64," + str;
    }

    public static String bitmapToBase64(Bitmap bitmap, int i) {
        int i2 = Build.VERSION.SDK_INT;
        Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap : bitmap.copy(Bitmap.Config.ARGB_8888, false);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (i2 >= 30) {
                    bitmapCopy.compress(ge.a(), i, byteArrayOutputStream);
                } else {
                    bitmapCopy.compress(Bitmap.CompressFormat.WEBP, i, byteArrayOutputStream);
                }
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                byteArrayOutputStream.close();
                if (bitmapCopy != null && bitmapCopy != bitmap) {
                    bitmapCopy.recycle();
                }
                return strEncodeToString;
            } catch (Exception unused) {
                byteArrayOutputStream.close();
                if (bitmapCopy != null && bitmapCopy != bitmap) {
                    bitmapCopy.recycle();
                }
                return null;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused2) {
            if (bitmapCopy != null && bitmapCopy != bitmap) {
                bitmapCopy.recycle();
            }
            return null;
        } catch (Throwable th3) {
            if (bitmapCopy != null && bitmapCopy != bitmap) {
                bitmapCopy.recycle();
            }
            throw th3;
        }
    }
}
