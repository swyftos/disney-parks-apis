package b80;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements dl0.e<Set<Class<? extends Activity>>> {

    private static final class a {
        static final b INSTANCE = new b();
    }

    public static b a() {
        return a.INSTANCE;
    }

    public static Set<Class<? extends Activity>> c() {
        return (Set) dl0.i.e(b80.a.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends Activity>> get() {
        return c();
    }
}
