package s;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
class j {
    static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return b(context, str, n.assume_strong_biometrics_models);
    }

    private static boolean b(Context context, String str, int i6) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i6)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    static boolean c(Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return b(context, str, n.delay_showing_prompt_models);
    }

    static boolean d(Context context, String str) {
        return false;
    }

    static boolean e(Context context, String str, String str2) {
        return false;
    }
}
