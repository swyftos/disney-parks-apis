package com.microblink.blinkcard.secured;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.microblink.blinkcard.activity.edit.BlinkCardEditActivity;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIlllIllII {
    public static int llIIlIlIIl(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable llIIlIlIIl(BlinkCardEditActivity blinkCardEditActivity, int i) {
        TypedValue typedValue = new TypedValue();
        blinkCardEditActivity.getTheme().resolveAttribute(i, typedValue, true);
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            return ContextCompat.getDrawable(blinkCardEditActivity, i2);
        }
        return null;
    }
}
