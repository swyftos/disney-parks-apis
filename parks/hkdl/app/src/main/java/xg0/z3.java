package xg0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.microblink.blinkcard.activity.edit.BlinkCardEditActivity;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class z3 {
    public static int a(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable b(BlinkCardEditActivity blinkCardEditActivity, int i) {
        TypedValue typedValue = new TypedValue();
        blinkCardEditActivity.getTheme().resolveAttribute(i, typedValue, true);
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            return androidx.core.content.a.getDrawable(blinkCardEditActivity, i2);
        }
        return null;
    }
}
