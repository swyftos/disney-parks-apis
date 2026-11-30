package com.disney.wdpro.support.bottombar;

import android.app.Activity;
import java.util.Set;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes22.dex */
public final class v implements e<Set<Class<? extends Activity>>> {

    private static final class a {
        static final v INSTANCE = new v();
    }

    public static v a() {
        return a.INSTANCE;
    }

    public static Set<Class<? extends Activity>> c() {
        return (Set) i.e(u.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends Activity>> get() {
        return c();
    }
}
