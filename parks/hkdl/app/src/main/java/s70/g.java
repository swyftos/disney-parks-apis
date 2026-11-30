package s70;

import android.app.Activity;
import dl0.e;
import dl0.i;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements e<Set<Class<? extends Activity>>> {

    private static final class a {
        static final g INSTANCE = new g();
    }

    public static g a() {
        return a.INSTANCE;
    }

    public static Set<Class<? extends Activity>> c() {
        return (Set) i.e(f.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends Activity>> get() {
        return c();
    }
}
