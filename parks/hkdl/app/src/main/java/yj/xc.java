package yj;

import android.app.Activity;
import android.view.View;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class xc {
    public static final HashSet<Class<? extends Activity>> a = new HashSet<>();
    public static final HashSet<Class<? extends View>> b = new HashSet<>();
    public static final WeakHashMap<View, Object> c = new WeakHashMap<>();
    public static final t4.k<Activity> d = new t4.k() { // from class: yj.uc
        public final boolean test(Object obj) {
            return xc.a((Activity) obj);
        }
    };
    public static final t4.k<View> e = new t4.k() { // from class: yj.vc
        public final boolean test(Object obj) {
            return xc.d((View) obj);
        }
    };
    public static final t4.k<View> f = new t4.k() { // from class: yj.wc
        public final boolean test(Object obj) {
            return xc.b((View) obj);
        }
    };

    public static final boolean a(Activity activity) {
        return a.contains(activity.getClass());
    }

    public static final boolean b(View view) {
        return c.containsKey(view);
    }

    @SafeVarargs
    @JvmStatic
    public static final void c(Class<? extends View>... clsArr) {
        Intrinsics.checkNotNullParameter(clsArr, "viewsClasses");
        Collections.addAll(b, Arrays.copyOf(clsArr, clsArr.length));
    }

    public static final boolean d(View view) {
        return b.contains(view.getClass()) || view.getId() == 16908336;
    }
}
