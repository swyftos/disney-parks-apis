package com.onetrust.otpublishers.headless.qrcode;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import androidx.fragment.app.r;
import ce0.b;
import com.google.zxing.qrcode.decoder.f;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.d;
import java.util.EnumMap;
import vd0.a;
import vd0.g;
import vd0.l;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class OTQRCodeUtils {
    private OTQRCodeUtils() {
    }

    public static b a(String str, int i, int i2) {
        try {
            EnumMap enumMap = new EnumMap(g.class);
            enumMap.put(g.CHARACTER_SET, "UTF-8");
            enumMap.put(g.ERROR_CORRECTION, f.H);
            enumMap.put(g.MARGIN, 1);
            return new l().a(str, a.QR_CODE, i2, i, enumMap);
        } catch (Exception e) {
            OTLogger.a("OTQRCodeUtils", 6, "encodeToBitmap(): " + e);
            return null;
        }
    }

    public static void b(String str, r rVar, String str2, String str3, ImageView imageView) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            rVar.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i = (int) (((double) displayMetrics.heightPixels) * 0.25d);
            int i2 = (int) (((double) displayMetrics.widthPixels) * 0.24d);
            b bVarA = a(str, i, i2);
            if (bVarA == null) {
                OTLogger.a("OTQRCodeUtils", 6, "encodeToBitmap(): null bitMatrix");
                return;
            }
            int iN = bVarA.n();
            int iK = bVarA.k();
            int[] iArr = new int[iN * iK];
            if (d.v(str2) || d.v(str3)) {
                return;
            }
            int color = Color.parseColor(str2);
            int color2 = Color.parseColor(str3);
            for (int i3 = 0; i3 < iK; i3++) {
                int i4 = i3 * iN;
                for (int i5 = 0; i5 < iN; i5++) {
                    iArr[i4 + i5] = bVarA.g(i5, i3) ? color2 : color;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iN, iK, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, iN, iK);
            imageView.setImageBitmap(bitmapCreateBitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
        } catch (Exception e) {
            OTLogger.a("OTQRCodeUtils", 6, "encodeToBitmap(): " + e);
        }
    }
}
