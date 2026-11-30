package com.disney.wdpro.smed_ui.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/smed_ui/utils/FastBlurUtils;", "", "<init>", "()V", "getBlurBackgroundDrawer", "Landroid/graphics/Bitmap;", ActionFloatingViewItem.a, "Landroid/app/Activity;", "getBlurWithoutStatusBarBgDrawer", "takeScreenShot", "snapShotWithoutStatusBar", "startBlurBackground", "bkg", "big", "bitmap", "small", "fastblur", "sentBitmap", "radius", "", "getScreenWidth", "context", "Landroid/content/Context;", "getScreenHeight", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FastBlurUtils {
    public static final FastBlurUtils INSTANCE = new FastBlurUtils();

    private FastBlurUtils() {
    }

    private final Bitmap big(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(4.0f, 4.0f);
        if (bitmap != null) {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        return null;
    }

    private final Bitmap small(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postScale(0.25f, 0.25f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final Bitmap startBlurBackground(Bitmap bkg) {
        System.currentTimeMillis();
        return big(fastblur(small(bkg), (int) 25.0f));
    }

    private final Bitmap takeScreenShot(Activity activity) {
        Resources resources;
        Resources resources2;
        Window window;
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            decorView.setDrawingCacheEnabled(true);
        }
        if (decorView != null) {
            decorView.buildDrawingCache();
        }
        Bitmap drawingCache = decorView != null ? decorView.getDrawingCache() : null;
        DisplayMetrics displayMetrics = (activity == null || (resources2 = activity.getResources()) == null) ? null : resources2.getDisplayMetrics();
        Intrinsics.checkNotNull(displayMetrics);
        int i = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = (activity == null || (resources = activity.getResources()) == null) ? null : resources.getDisplayMetrics();
        Intrinsics.checkNotNull(displayMetrics2);
        Bitmap bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache, 0, 0, i, displayMetrics2.heightPixels) : null;
        if (decorView != null) {
            decorView.destroyDrawingCache();
        }
        return bitmapCreateBitmap;
    }

    public final Bitmap fastblur(Bitmap sentBitmap, int radius) {
        int i;
        int i2 = radius;
        Intrinsics.checkNotNullParameter(sentBitmap, "sentBitmap");
        if (sentBitmap.isRecycled()) {
            return null;
        }
        try {
            Bitmap.Config config = sentBitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmapCopy = sentBitmap.copy(config, true);
            if (bitmapCopy == null || i2 < 1) {
                return null;
            }
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            int i3 = width * height;
            int[] iArr = new int[i3];
            bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
            int i4 = width - 1;
            int i5 = height - 1;
            int i6 = i2 + i2;
            int i7 = i6 + 1;
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            int[] iArr4 = new int[i3];
            int[] iArr5 = new int[Math.max(width, height)];
            int i8 = (i6 + 2) >> 1;
            int i9 = i8 * i8;
            int i10 = i9 * 256;
            int[] iArr6 = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr6[i11] = i11 / i9;
            }
            int[][] iArr7 = new int[i7][];
            for (int i12 = 0; i12 < i7; i12++) {
                iArr7[i12] = new int[3];
            }
            int i13 = i2 + 1;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i14 < height) {
                int[] iArr8 = iArr4;
                int i17 = -i2;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i17 <= i2) {
                    int[] iArr9 = iArr6;
                    Bitmap bitmap = bitmapCopy;
                    int i27 = iArr[i15 + Math.min(i4, Math.max(i17, 0))];
                    int[] iArr10 = iArr7[i17 + i2];
                    iArr10[0] = (i27 & 16711680) >> 16;
                    iArr10[1] = (i27 & 65280) >> 8;
                    iArr10[2] = i27 & 255;
                    int iAbs = i13 - Math.abs(i17);
                    int i28 = iArr10[0];
                    i18 += i28 * iAbs;
                    int i29 = iArr10[1];
                    i19 += i29 * iAbs;
                    int i30 = iArr10[2];
                    i20 += iAbs * i30;
                    if (i17 > 0) {
                        i24 += i28;
                        i25 += i29;
                        i26 += i30;
                    } else {
                        i21 += i28;
                        i22 += i29;
                        i23 += i30;
                    }
                    i17++;
                    iArr6 = iArr9;
                    bitmapCopy = bitmap;
                }
                int[] iArr11 = iArr6;
                Bitmap bitmap2 = bitmapCopy;
                int i31 = i2;
                int i32 = 0;
                while (i32 < width) {
                    iArr2[i15] = iArr11[i18];
                    iArr3[i15] = iArr11[i19];
                    iArr8[i15] = iArr11[i20];
                    int i33 = i18 - i21;
                    int i34 = i19 - i22;
                    int i35 = i20 - i23;
                    int[] iArr12 = iArr7[((i31 - i2) + i7) % i7];
                    int i36 = i21 - iArr12[0];
                    int i37 = i22 - iArr12[1];
                    int i38 = i23 - iArr12[2];
                    if (i14 == 0) {
                        i = i32;
                        iArr5[i] = Math.min(i32 + i2 + 1, i4);
                    } else {
                        i = i32;
                    }
                    int i39 = iArr[i16 + iArr5[i]];
                    int i40 = (i39 & 16711680) >> 16;
                    iArr12[0] = i40;
                    int i41 = (i39 & 65280) >> 8;
                    iArr12[1] = i41;
                    int i42 = i39 & 255;
                    iArr12[2] = i42;
                    int i43 = i24 + i40;
                    int i44 = i25 + i41;
                    int i45 = i26 + i42;
                    i18 = i33 + i43;
                    i19 = i34 + i44;
                    i20 = i35 + i45;
                    i31 = (i31 + 1) % i7;
                    int[] iArr13 = iArr7[i31 % i7];
                    int i46 = iArr13[0];
                    i21 = i36 + i46;
                    int i47 = iArr13[1];
                    i22 = i37 + i47;
                    int i48 = iArr13[2];
                    i23 = i38 + i48;
                    i24 = i43 - i46;
                    i25 = i44 - i47;
                    i26 = i45 - i48;
                    i15++;
                    i32 = i + 1;
                }
                i16 += width;
                i14++;
                iArr4 = iArr8;
                iArr6 = iArr11;
                bitmapCopy = bitmap2;
            }
            int[] iArr14 = iArr4;
            int[] iArr15 = iArr6;
            Bitmap bitmap3 = bitmapCopy;
            int i49 = 0;
            while (i49 < width) {
                int i50 = -i2;
                int i51 = i50 * width;
                int i52 = 0;
                int i53 = 0;
                int i54 = 0;
                int i55 = 0;
                int i56 = 0;
                int i57 = 0;
                int i58 = 0;
                int i59 = 0;
                int i60 = 0;
                while (i50 <= i2) {
                    int iMax = Math.max(0, i51) + i49;
                    int[] iArr16 = iArr7[i50 + radius];
                    iArr16[0] = iArr2[iMax];
                    iArr16[1] = iArr3[iMax];
                    iArr16[2] = iArr14[iMax];
                    int iAbs2 = i13 - Math.abs(i50);
                    i52 += iArr2[iMax] * iAbs2;
                    i53 += iArr3[iMax] * iAbs2;
                    i54 += iArr14[iMax] * iAbs2;
                    if (i50 > 0) {
                        i58 += iArr16[0];
                        i59 += iArr16[1];
                        i60 += iArr16[2];
                    } else {
                        i55 += iArr16[0];
                        i56 += iArr16[1];
                        i57 += iArr16[2];
                    }
                    if (i50 < i5) {
                        i51 += width;
                    }
                    i50++;
                    i2 = radius;
                }
                int i61 = radius;
                int i62 = i49;
                int i63 = 0;
                while (i63 < height) {
                    iArr[i62] = (iArr[i62] & (-16777216)) | (iArr15[i52] << 16) | (iArr15[i53] << 8) | iArr15[i54];
                    int i64 = i52 - i55;
                    int i65 = i53 - i56;
                    int i66 = i54 - i57;
                    int[] iArr17 = iArr7[((i61 - radius) + i7) % i7];
                    int i67 = i55 - iArr17[0];
                    int i68 = i56 - iArr17[1];
                    int i69 = i57 - iArr17[2];
                    int i70 = i63;
                    if (i49 == 0) {
                        iArr5[i70] = Math.min(i70 + i13, i5) * width;
                    }
                    int i71 = iArr5[i70] + i49;
                    int i72 = iArr2[i71];
                    iArr17[0] = i72;
                    int i73 = iArr3[i71];
                    iArr17[1] = i73;
                    int i74 = iArr14[i71];
                    iArr17[2] = i74;
                    int i75 = i58 + i72;
                    int i76 = i59 + i73;
                    int i77 = i60 + i74;
                    i52 = i64 + i75;
                    i53 = i65 + i76;
                    i54 = i66 + i77;
                    i61 = (i61 + 1) % i7;
                    int[] iArr18 = iArr7[i61];
                    int i78 = iArr18[0];
                    i55 = i67 + i78;
                    int i79 = iArr18[1];
                    i56 = i68 + i79;
                    int i80 = iArr18[2];
                    i57 = i69 + i80;
                    i58 = i75 - i78;
                    i59 = i76 - i79;
                    i60 = i77 - i80;
                    i62 += width;
                    i63 = i70 + 1;
                }
                i49++;
                i2 = radius;
            }
            bitmap3.setPixels(iArr, 0, width, 0, 0, width, height);
            return bitmap3;
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public final Bitmap getBlurBackgroundDrawer(Activity activity) {
        Bitmap bitmapTakeScreenShot = takeScreenShot(activity);
        if (bitmapTakeScreenShot != null) {
            return INSTANCE.startBlurBackground(bitmapTakeScreenShot);
        }
        return null;
    }

    public final Bitmap getBlurWithoutStatusBarBgDrawer(Activity activity) {
        Bitmap bitmapSnapShotWithoutStatusBar = snapShotWithoutStatusBar(activity);
        if (bitmapSnapShotWithoutStatusBar != null) {
            return INSTANCE.startBlurBackground(bitmapSnapShotWithoutStatusBar);
        }
        return null;
    }

    public final int getScreenHeight(Context context) {
        Object systemService = context != null ? context.getSystemService("window") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth(Context context) {
        Object systemService = context != null ? context.getSystemService("window") : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public final Bitmap snapShotWithoutStatusBar(Activity activity) {
        Window window;
        View decorView;
        Window window2;
        View decorView2 = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
        if (decorView2 != null) {
            decorView2.setDrawingCacheEnabled(true);
        }
        if (decorView2 != null) {
            decorView2.buildDrawingCache();
        }
        Bitmap drawingCache = decorView2 != null ? decorView2.getDrawingCache() : null;
        Rect rect = new Rect();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.getWindowVisibleDisplayFrame(rect);
        }
        int i = rect.top;
        Bitmap bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache, 0, i, getScreenWidth(activity), getScreenHeight(activity) - i) : null;
        if (decorView2 != null) {
            decorView2.destroyDrawingCache();
        }
        return bitmapCreateBitmap;
    }
}
