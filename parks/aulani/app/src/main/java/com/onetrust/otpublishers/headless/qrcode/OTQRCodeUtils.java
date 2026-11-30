package com.onetrust.otpublishers.headless.qrcode;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.Key;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import java.util.EnumMap;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OTQRCodeUtils {
    private OTQRCodeUtils() {
    }

    public static void a(String str, FragmentActivity fragmentActivity, String str2, String str3, ImageView imageView) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            fragmentActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            try {
                Class.forName("com.google.zxing.MultiFormatWriter");
                int i = (int) (((double) displayMetrics.heightPixels) * 0.25d);
                int i2 = (int) (((double) displayMetrics.widthPixels) * 0.24d);
                BitMatrix bitMatrixA = a(str, i, i2);
                if (bitMatrixA == null) {
                    OTLogger.a("OTQRCodeUtils", 6, "encodeToBitmap(): null bitMatrix");
                    return;
                }
                int width = bitMatrixA.getWidth();
                int height = bitMatrixA.getHeight();
                int[] iArr = new int[width * height];
                if (d.d(str2) || d.d(str3)) {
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
                imageView.setScaleType(ImageView.ScaleType.CENTER);
            } catch (ClassNotFoundException unused) {
                OTLogger.a("OTQRCodeUtils", 6, "Add implementation 'com.google.zxing:core:3.3.0' to gradle file and try again to support QR code");
            }
        } catch (Exception e) {
            OTLogger.a("OTQRCodeUtils", 6, "encodeToBitmap(): " + e);
        }
    }

    public static BitMatrix a(String str, int i, int i2) {
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put(EncodeHintType.CHARACTER_SET, Key.STRING_CHARSET_NAME);
            enumMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            enumMap.put(EncodeHintType.MARGIN, 1);
            return new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, i2, i, enumMap);
        } catch (Exception e) {
            OTLogger.a("OTQRCodeUtils", 6, "encodeToBitmap(): " + e);
            return null;
        }
    }
}
