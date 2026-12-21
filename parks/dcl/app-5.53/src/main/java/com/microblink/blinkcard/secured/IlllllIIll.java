package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class IlllllIIll {
    public static final void IlIllIlIIl(int i, float[] fArr) {
        if (i == 1) {
            float f = fArr[1];
            float f2 = 1.0f - fArr[0];
            fArr[0] = f;
            fArr[1] = f2;
            return;
        }
        if (i == 8) {
            float f3 = 1.0f - fArr[0];
            float f4 = 1.0f - fArr[1];
            fArr[0] = f3;
            fArr[1] = f4;
            return;
        }
        if (i != 9) {
            return;
        }
        float f5 = 1.0f - fArr[1];
        float f6 = fArr[0];
        fArr[0] = f5;
        fArr[1] = f6;
    }

    public static final void llIIlIlIIl(RectF rectF) {
        if (rectF.left < 0.0f) {
            rectF.left = 0.0f;
        }
        if (rectF.left > 1.0f) {
            rectF.left = 1.0f;
        }
        if (rectF.top < 0.0f) {
            rectF.top = 0.0f;
        }
        if (rectF.top > 1.0f) {
            rectF.top = 1.0f;
        }
        if (rectF.right < 0.0f) {
            rectF.right = 0.0f;
        }
        if (rectF.right > 1.0f) {
            rectF.right = 1.0f;
        }
        if (rectF.bottom < 0.0f) {
            rectF.bottom = 0.0f;
        }
        if (rectF.bottom > 1.0f) {
            rectF.bottom = 1.0f;
        }
    }

    public static final void llIIlIlIIl(int i, float[] fArr) {
        if (i == 1) {
            float f = 1.0f - fArr[1];
            float f2 = fArr[0];
            fArr[0] = f;
            fArr[1] = f2;
            return;
        }
        if (i == 8) {
            float f3 = 1.0f - fArr[0];
            float f4 = 1.0f - fArr[1];
            fArr[0] = f3;
            fArr[1] = f4;
            return;
        }
        if (i != 9) {
            return;
        }
        float f5 = fArr[1];
        float f6 = 1.0f - fArr[0];
        fArr[0] = f5;
        fArr[1] = f6;
    }

    public static boolean llIIlIlIIl(Context context) {
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels < displayMetrics.heightPixels;
    }
}
