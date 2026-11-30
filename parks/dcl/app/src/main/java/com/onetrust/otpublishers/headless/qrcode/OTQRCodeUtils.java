package com.onetrust.otpublishers.headless.qrcode;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.b;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes6.dex */
public final class OTQRCodeUtils {
    private OTQRCodeUtils() {
    }

    public static void a(String str, Activity activity, String str2, String str3, ImageView imageView, boolean z) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = (int) (((double) displayMetrics.heightPixels) * 0.3d);
            int i2 = (int) (((double) displayMetrics.widthPixels) * 0.2d);
            BitMatrix bitMatrixA = a(str, i, i2, z);
            if (bitMatrixA == null) {
                OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): null bitMatrix");
                return;
            }
            int width = bitMatrixA.getWidth();
            int height = bitMatrixA.getHeight();
            int[] iArr = new int[width * height];
            if (b.c(str2) || b.c(str3)) {
                return;
            }
            int color = Color.parseColor(str2);
            int color2 = Color.parseColor(str3);
            for (int i3 = 0; i3 < height; i3++) {
                int i4 = i3 * width;
                for (int i5 = 0; i5 < width; i5++) {
                    iArr[i4 + i5] = bitMatrixA.get(i5, i3) ? color2 : color;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, width, height);
            imageView.setImageBitmap(bitmapCreateBitmap);
        } catch (Exception e) {
            OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e);
        }
    }

    public static BitMatrix a(String str, int i, int i2, boolean z) {
        int i3 = z ? 1 : 2;
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            enumMap.put(EncodeHintType.MARGIN, Integer.valueOf(i3));
            return new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, i2, i, enumMap);
        } catch (Exception e) {
            OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e);
            return null;
        }
    }
}
