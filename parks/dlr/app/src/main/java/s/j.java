package s;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class j {
    static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return b(context, str, n.f21604a);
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
        return b(context, str, n.f21605b);
    }

    static boolean d(Context context, String str) {
        return false;
    }

    static boolean e(Context context, String str, String str2) {
        return false;
    }
}
