package androidx.core.view;

import android.os.Build;
import android.view.Display;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class j {
    public static i0 a(Display display, int i6) {
        if (Build.VERSION.SDK_INT >= 31) {
            return i0.d(display.getRoundedCorner(i6));
        }
        return null;
    }
}
