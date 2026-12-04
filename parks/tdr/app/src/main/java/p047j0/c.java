package p047j0;

import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: BundleCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: compiled from: BundleCompat.java */
    static class a {
        static <T> T a(Bundle bundle, String str, Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }
    }

    public static <T> T a(Bundle bundle, String str, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.a(bundle, str, cls);
        }
        T t5 = (T) bundle.getParcelable(str);
        if (cls.isInstance(t5)) {
            return t5;
        }
        return null;
    }
}
