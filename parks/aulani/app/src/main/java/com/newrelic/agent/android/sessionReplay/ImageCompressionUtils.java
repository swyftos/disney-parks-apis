package com.newrelic.agent.android.sessionReplay;

import android.graphics.Bitmap;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ImageCompressionUtils {
    private static final int DEFAULT_WEBP_QUALITY = 10;
    private static final String LOG_TAG = "ImageCompressionUtils";

    public static String bitmapToBase64(Bitmap bitmap) {
        return bitmapToBase64(bitmap, 10);
    }

    public static String bitmapToBase64(Bitmap bitmap, int i) {
        Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap : bitmap.copy(Bitmap.Config.ARGB_8888, false);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    bitmapCopy.compress(Bitmap.CompressFormat.WEBP_LOSSY, i, byteArrayOutputStream);
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    byteArrayOutputStream.close();
                    if (bitmapCopy != null && bitmapCopy != bitmap) {
                        bitmapCopy.recycle();
                    }
                    return strEncodeToString;
                } catch (Exception e) {
                    Log.e(LOG_TAG, "Error converting bitmap to Base64", e);
                    byteArrayOutputStream.close();
                    if (bitmapCopy != null && bitmapCopy != bitmap) {
                        bitmapCopy.recycle();
                    }
                    return null;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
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

    public static String toImageDataUrl(String str) {
        if (str != null) {
            return "data:image/webp;base64," + str;
        }
        return null;
    }
}
