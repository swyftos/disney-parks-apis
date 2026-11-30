package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class i {

    static class a {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }
    }

    public static p4.j a(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return p4.j.b(d.b(context));
        }
        Object objB = b(context);
        return objB != null ? p4.j.i(a.a(objB)) : p4.j.d();
    }

    private static Object b(Context context) {
        return context.getSystemService("locale");
    }
}
