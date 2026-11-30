package ak;

import android.app.Activity;
import android.view.View;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class xc {

    @NotNull
    public static final HashSet<Class<? extends Activity>> a = new HashSet<>();

    @NotNull
    public static final HashSet<Class<? extends View>> b = new HashSet<>();

    @NotNull
    public static final WeakHashMap<View, Object> c = new WeakHashMap<>();

    @NotNull
    public static final x4.k<Activity> d = new x4.k() { // from class: ak.uc
        public final boolean test(Object obj) {
            return xc.a((Activity) obj);
        }
    };

    @NotNull
    public static final x4.k<View> e = new x4.k() { // from class: ak.vc
        public final boolean test(Object obj) {
            return xc.d((View) obj);
        }
    };

    @NotNull
    public static final x4.k<View> f = new x4.k() { // from class: ak.wc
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
    public static final void c(@NotNull Class<? extends View>... clsArr) {
        Intrinsics.checkNotNullParameter(clsArr, "viewsClasses");
        Collections.addAll(b, Arrays.copyOf(clsArr, clsArr.length));
    }

    public static final boolean d(View view) {
        return b.contains(view.getClass()) || view.getId() == 16908336;
    }
}
