package v90;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.ui.platform.m;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class g {
    public static Typeface a(Context context, Typeface typeface) {
        return b(context.getResources().getConfiguration(), typeface);
    }

    public static Typeface b(Configuration configuration, Typeface typeface) {
        int iA;
        if (Build.VERSION.SDK_INT < 31 || (iA = m.a(configuration)) == Integer.MAX_VALUE || iA == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, r4.a.c(typeface.getWeight() + m.a(configuration), 1, 1000), typeface.isItalic());
    }
}
