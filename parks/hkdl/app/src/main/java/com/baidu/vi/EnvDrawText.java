package com.baidu.vi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class EnvDrawText {
    private static final String DEVICE_VIVOX3L = "vivo X3L";
    private static final int FONT_STYLE_BOLD = 1;
    private static final int FONT_STYLE_ITALIC = 2;
    private static final int FONT_STYLE_NORMAL = 0;
    private static Bitmap defaultFontBmp;
    public static SparseArray<a> fontCache;
    private static Context mContext;
    private static String phonetype;

    private static synchronized int[] drawText(String str, int i, int i2, int[] iArr, int i3, int i4, int i5, int i10, int i11) {
        int iPow;
        int desiredWidth;
        int i12;
        int i13;
        Paint.FontMetrics fontMetrics;
        int desiredWidth2;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            if (TextUtils.isEmpty(phonetype)) {
                phonetype = Build.MODEL;
            }
            String str2 = phonetype;
            int i14 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i2 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i);
            textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            textPaint.setTypeface(getTypeface(i14));
            if (i10 != 0) {
                textPaint.setStrokeWidth(i10);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                desiredWidth = (int) (((double) Layout.getDesiredWidth(str, 0, str.length(), textPaint)) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
                iArr[0] = desiredWidth;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth = iPow2;
                } else {
                    iPow = iCeil;
                }
                if (desiredWidth == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i5 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i5);
                }
                if (i10 != 0) {
                    textPaint.setStrokeWidth(i10);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i4);
                    canvas.drawText(str, 0.0f, 0.0f - fontMetrics2.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i3);
                canvas.drawText(str, 0.0f, 0.0f - fontMetrics2.ascent, textPaint);
            } else {
                int i15 = iIndexOf + 1;
                int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
                int i16 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i15);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i15, iIndexOf2), textPaint)) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i15 = iIndexOf2 + 1;
                    i16++;
                }
                if (i15 != str.length() && (desiredWidth2 = (int) (((double) Layout.getDesiredWidth(str.substring(i15, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth2;
                }
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                int i17 = i16 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i17;
                if (iArr.length == 4) {
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i17) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    iPow = i17;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth = 0;
                } else {
                    desiredWidth = desiredWidth3;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth;
                    iArr[3] = iPow;
                }
                if (desiredWidth > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return new int[0];
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i5 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i5);
                }
                textPaint.setTextAlign(getTextAlignedType(i11));
                if (i11 == 1) {
                    i13 = 0;
                    i12 = 0;
                } else if (i11 == 2) {
                    i12 = 0;
                    i13 = iArr[0];
                } else {
                    i12 = 0;
                    i13 = iArr[0] / 2;
                }
                int i18 = i12;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i18);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i18, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i19 = iIndexOf3 + 1;
                    if (i10 != 0) {
                        textPaint.setStrokeWidth(i10);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i4);
                        fontMetrics = fontMetrics3;
                        canvas.drawText(strSubstring, i13, (i12 * iCeil2) - fontMetrics.ascent, textPaint);
                    } else {
                        fontMetrics = fontMetrics3;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i3);
                    canvas.drawText(strSubstring, i13, (i12 * iCeil2) - fontMetrics.ascent, textPaint);
                    i12++;
                    i18 = i19;
                    fontMetrics3 = fontMetrics;
                }
                Paint.FontMetrics fontMetrics4 = fontMetrics3;
                if (i18 != str.length()) {
                    String strSubstring2 = str.substring(i18, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i10 != 0) {
                        textPaint.setStrokeWidth(i10);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i4);
                        canvas.drawText(strSubstring2, i13, (i12 * iCeil2) - fontMetrics4.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i3);
                    canvas.drawText(strSubstring2, i13, (i12 * iCeil2) - fontMetrics4.ascent, textPaint);
                }
            }
            Bitmap bitmap2 = bitmap;
            int[] iArr2 = new int[desiredWidth * iPow];
            if (bitmap2 != null) {
                bitmap2.copyPixelsToBuffer(IntBuffer.wrap(iArr2));
            }
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            return iArr2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Bitmap drawTextAlpha(String str, int i, int i2, int i3) {
        Bitmap bitmapCreateBitmap;
        int desiredWidth;
        Bitmap bitmapCreateBitmap2;
        Canvas canvas = new Canvas();
        TextPaint textPaint = new TextPaint();
        if (TextUtils.isEmpty(phonetype)) {
            phonetype = Build.MODEL;
        }
        String str2 = phonetype;
        int i4 = 0;
        int i5 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i2 : 0;
        textPaint.reset();
        textPaint.setSubpixelText(false);
        textPaint.setAntiAlias(false);
        textPaint.setTextSize(i);
        textPaint.setTypeface(getTypeface(i5));
        float f = (i3 * 1.3f) + 0.5f;
        int iIndexOf = str.indexOf(92, 0);
        if (iIndexOf == -1) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            int desiredWidth2 = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + f);
            int iCeil = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
            if (desiredWidth2 <= 0 || iCeil <= 0) {
                bitmapCreateBitmap2 = null;
            } else {
                bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth2, iCeil, Bitmap.Config.ALPHA_8);
                if (bitmapCreateBitmap2 == null) {
                    return bitmapCreateBitmap2;
                }
                bitmapCreateBitmap2.eraseColor(0);
                canvas.setBitmap(bitmapCreateBitmap2);
            }
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(str, f * 0.5f, 0.0f - fontMetrics.ascent, textPaint);
            return bitmapCreateBitmap2;
        }
        int i10 = iIndexOf + 1;
        int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
        int i11 = 2;
        while (true) {
            int iIndexOf2 = str.indexOf(92, i10);
            if (iIndexOf2 <= 0) {
                break;
            }
            int i12 = i11;
            int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i10, iIndexOf2), textPaint)) + 0.5d);
            if (desiredWidth4 > desiredWidth3) {
                desiredWidth3 = desiredWidth4;
            }
            i10 = iIndexOf2 + 1;
            i11 = i12 + 1;
        }
        int i13 = i11;
        if (i10 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i10, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
            desiredWidth3 = desiredWidth;
        }
        Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
        int iCeil2 = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
        int i14 = desiredWidth3 + i3;
        int i15 = iCeil2 * i13;
        if (i14 <= 0 || i15 <= 0) {
            bitmapCreateBitmap = null;
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ALPHA_8);
            if (bitmapCreateBitmap == null) {
                return bitmapCreateBitmap;
            }
            bitmapCreateBitmap.eraseColor(0);
            canvas.setBitmap(bitmapCreateBitmap);
        }
        textPaint.setTextAlign(getTextAlignedType(3));
        float f2 = i14 - (f * 0.5f);
        int i16 = 0;
        while (true) {
            int iIndexOf3 = str.indexOf(92, i4);
            if (iIndexOf3 <= 0) {
                break;
            }
            String strSubstring = str.substring(i4, iIndexOf3);
            Layout.getDesiredWidth(strSubstring, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring, f2, (i16 * iCeil2) - fontMetrics2.ascent, textPaint);
            i16++;
            i4 = iIndexOf3 + 1;
        }
        if (i4 != str.length()) {
            String strSubstring2 = str.substring(i4, str.length());
            Layout.getDesiredWidth(strSubstring2, textPaint);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(strSubstring2, f2, (i16 * iCeil2) - fontMetrics2.ascent, textPaint);
        }
        return bitmapCreateBitmap;
    }

    private static synchronized Bitmap drawTextExt(String str, int i, int i2, int[] iArr, int i3, int i4, int i5, int i10, int i11) {
        int iPow;
        int i12;
        int i13;
        Paint.FontMetrics fontMetrics;
        int desiredWidth;
        int i14;
        int i15;
        try {
            Canvas canvas = new Canvas();
            TextPaint textPaint = new TextPaint();
            if (TextUtils.isEmpty(phonetype)) {
                phonetype = Build.MODEL;
            }
            String str2 = phonetype;
            int i16 = (str2 == null || !str2.equals(DEVICE_VIVOX3L)) ? i2 : 0;
            textPaint.reset();
            textPaint.setSubpixelText(true);
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(i);
            textPaint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            textPaint.setTypeface(getTypeface(i16));
            if (i10 != 0) {
                textPaint.setStrokeWidth(i10);
                textPaint.setStrokeCap(Paint.Cap.ROUND);
                textPaint.setStrokeJoin(Paint.Join.ROUND);
                textPaint.setStyle(Paint.Style.STROKE);
            }
            int iIndexOf = str.indexOf(92, 0);
            Bitmap bitmap = null;
            if (iIndexOf == -1) {
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                int desiredWidth2 = (int) (((double) Layout.getDesiredWidth(str, 0, str.length(), textPaint)) + 0.5d);
                int iCeil = (int) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent);
                iArr[0] = desiredWidth2;
                iArr[1] = iCeil;
                if (iArr.length == 4) {
                    int iPow2 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth2) / Math.log(2.0d)));
                    iCeil = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(iCeil) / Math.log(2.0d)));
                    desiredWidth2 = iPow2;
                }
                if (desiredWidth2 == 0 && iCeil == 0) {
                    i14 = 0;
                    i15 = 0;
                } else {
                    i14 = iCeil;
                    i15 = desiredWidth2;
                }
                if (iArr.length == 4) {
                    iArr[2] = i15;
                    iArr[3] = i14;
                }
                if (i15 > 0 && i14 > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i15, i14, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap == null) {
                        return bitmapCreateBitmap;
                    }
                    canvas.setBitmap(bitmapCreateBitmap);
                    bitmap = bitmapCreateBitmap;
                }
                if ((i5 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i5);
                }
                if (i10 != 0) {
                    textPaint.setStrokeWidth(i10);
                    textPaint.setStrokeCap(Paint.Cap.ROUND);
                    textPaint.setStrokeJoin(Paint.Join.ROUND);
                    textPaint.setStyle(Paint.Style.STROKE);
                    textPaint.setColor(i4);
                    canvas.drawText(str, 0.0f, 0.0f - fontMetrics2.ascent, textPaint);
                }
                textPaint.setStyle(Paint.Style.FILL);
                textPaint.setColor(i3);
                canvas.drawText(str, 0.0f, 0.0f - fontMetrics2.ascent, textPaint);
            } else {
                int i17 = iIndexOf + 1;
                int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, iIndexOf), textPaint)) + 0.5d);
                int i18 = 2;
                while (true) {
                    int iIndexOf2 = str.indexOf(92, i17);
                    if (iIndexOf2 <= 0) {
                        break;
                    }
                    int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i17, iIndexOf2), textPaint)) + 0.5d);
                    if (desiredWidth4 > desiredWidth3) {
                        desiredWidth3 = desiredWidth4;
                    }
                    i17 = iIndexOf2 + 1;
                    i18++;
                }
                if (i17 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i17, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                    desiredWidth3 = desiredWidth;
                }
                Paint.FontMetrics fontMetrics3 = textPaint.getFontMetrics();
                int iCeil2 = (int) Math.ceil(fontMetrics3.descent - fontMetrics3.ascent);
                int i19 = i18 * iCeil2;
                iArr[0] = desiredWidth3;
                iArr[1] = i19;
                if (iArr.length == 4) {
                    int iPow3 = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(desiredWidth3) / Math.log(2.0d)));
                    iPow = (int) Math.pow(2.0d, (int) Math.ceil(Math.log(i19) / Math.log(2.0d)));
                    desiredWidth3 = iPow3;
                } else {
                    iPow = i19;
                }
                if (desiredWidth3 == 0 && iPow == 0) {
                    iPow = 0;
                    desiredWidth3 = 0;
                }
                if (iArr.length == 4) {
                    iArr[2] = desiredWidth3;
                    iArr[3] = iPow;
                }
                if (desiredWidth3 > 0 && iPow > 0) {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(desiredWidth3, iPow, Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap2 == null) {
                        return bitmapCreateBitmap2;
                    }
                    canvas.setBitmap(bitmapCreateBitmap2);
                    bitmap = bitmapCreateBitmap2;
                }
                if ((i5 & (-16777216)) == 0) {
                    canvas.drawColor(16777215);
                } else {
                    canvas.drawColor(i5);
                }
                textPaint.setTextAlign(getTextAlignedType(i11));
                if (i11 == 1) {
                    i13 = 0;
                    i12 = 0;
                } else if (i11 == 2) {
                    i12 = 0;
                    i13 = iArr[0];
                } else {
                    i12 = 0;
                    i13 = iArr[0] / 2;
                }
                int i20 = i12;
                while (true) {
                    int iIndexOf3 = str.indexOf(92, i20);
                    if (iIndexOf3 <= 0) {
                        break;
                    }
                    String strSubstring = str.substring(i20, iIndexOf3);
                    Layout.getDesiredWidth(strSubstring, textPaint);
                    int i21 = iIndexOf3 + 1;
                    if (i10 != 0) {
                        textPaint.setStrokeWidth(i10);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i4);
                        fontMetrics = fontMetrics3;
                        canvas.drawText(strSubstring, i13, (i12 * iCeil2) - fontMetrics.ascent, textPaint);
                    } else {
                        fontMetrics = fontMetrics3;
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i3);
                    canvas.drawText(strSubstring, i13, (i12 * iCeil2) - fontMetrics.ascent, textPaint);
                    i12++;
                    i20 = i21;
                    fontMetrics3 = fontMetrics;
                }
                Paint.FontMetrics fontMetrics4 = fontMetrics3;
                if (i20 != str.length()) {
                    String strSubstring2 = str.substring(i20, str.length());
                    Layout.getDesiredWidth(strSubstring2, textPaint);
                    if (i10 != 0) {
                        textPaint.setStrokeWidth(i10);
                        textPaint.setStrokeCap(Paint.Cap.ROUND);
                        textPaint.setStrokeJoin(Paint.Join.ROUND);
                        textPaint.setStyle(Paint.Style.STROKE);
                        textPaint.setColor(i4);
                        canvas.drawText(strSubstring2, i13, (i12 * iCeil2) - fontMetrics4.ascent, textPaint);
                    }
                    textPaint.setStyle(Paint.Style.FILL);
                    textPaint.setColor(i3);
                    canvas.drawText(strSubstring2, i13, (i12 * iCeil2) - fontMetrics4.ascent, textPaint);
                }
            }
            return bitmap;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Paint.Align getTextAlignedType(int i) {
        if (1 == i) {
            return Paint.Align.LEFT;
        }
        return 2 == i ? Paint.Align.RIGHT : Paint.Align.CENTER;
    }

    private static Bitmap getTextBitmap() {
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(false);
        paint.setTextSize(12.0f);
        paint.setTypeface(Typeface.DEFAULT);
        float fMeasureText = paint.measureText("!");
        float fDescent = paint.descent() - paint.ascent();
        if (fMeasureText <= 0.0f) {
            fMeasureText = 3.0f;
        }
        if (fDescent <= 0.0f) {
            fDescent = 15.0f;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) Math.ceil(fMeasureText), (int) Math.ceil(fDescent), Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmapCreateBitmap);
        canvas.drawText("!", 0.0f, 0.0f - paint.ascent(), paint);
        return bitmapCreateBitmap;
    }

    private static short[] getTextSize(String str, int i, int i2) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(i);
        textPaint.setTypeface(getTypeface(i2));
        short[] sArr = new short[length];
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            sArr[i3] = (short) (((double) Layout.getDesiredWidth(str, 0, i4, textPaint)) + 0.5d);
            i3 = i4;
        }
        return sArr;
    }

    private static float[] getTextSizeExt(String str, int i, int i2) {
        if (str.length() == 0) {
            return null;
        }
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(true);
        paint.setTextSize(i);
        paint.setTypeface(getTypeface(i2));
        return new float[]{paint.measureText(str), paint.descent() - paint.ascent()};
    }

    private static short[] getTextSizeWithHalo(String str, int i, int i2, int i3) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(i);
        textPaint.setTypeface(getTypeface(i2));
        if (i3 != 0) {
            textPaint.setStrokeWidth(i3);
            textPaint.setStrokeCap(Paint.Cap.ROUND);
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStyle(Paint.Style.STROKE);
        }
        short[] sArr = new short[length];
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            sArr[i4] = (short) (((double) Layout.getDesiredWidth(str, 0, i5, textPaint)) + 0.5d);
            i4 = i5;
        }
        return sArr;
    }

    private static Typeface getTypeface(int i) {
        Typeface typeface = Typeface.DEFAULT;
        if (i != 1) {
            return i != 2 ? typeface : Typeface.create(typeface, 2);
        }
        return Typeface.DEFAULT_BOLD;
    }

    private static synchronized boolean isSystemFontChanged() {
        if (defaultFontBmp == null) {
            defaultFontBmp = getTextBitmap();
            return false;
        }
        Bitmap textBitmap = getTextBitmap();
        if (nativeIsBitmapSame(textBitmap, defaultFontBmp)) {
            textBitmap.recycle();
            return false;
        }
        defaultFontBmp.recycle();
        defaultFontBmp = Bitmap.createBitmap(textBitmap);
        textBitmap.recycle();
        return true;
    }

    private static native boolean nativeIsBitmapSame(Bitmap bitmap, Bitmap bitmap2);

    public static synchronized void registFontCache(int i, Typeface typeface) {
        if (i == 0 || typeface == null) {
            return;
        }
        try {
            if (fontCache == null) {
                fontCache = new SparseArray<>();
            }
            a aVar = fontCache.get(i);
            if (aVar == null) {
                a aVar2 = new a();
                aVar2.a = typeface;
                aVar2.b++;
                fontCache.put(i, aVar2);
            } else {
                aVar.b++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeFontCache(int i) {
        a aVar = fontCache.get(i);
        if (aVar == null) {
            return;
        }
        int i2 = aVar.b - 1;
        aVar.b = i2;
        if (i2 == 0) {
            fontCache.remove(i);
        }
    }

    public static void setContext(Context context) {
        mContext = context;
    }
}
