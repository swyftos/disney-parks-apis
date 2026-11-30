package com.disney.wdpro.dlr.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g0 implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class a {
        static final g0 INSTANCE = new g0();
    }

    public static g0 a() {
        return a.INSTANCE;
    }

    public static Set<Class<? extends Activity>> c() {
        return (Set) tk0.i.e(f0.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends Activity>> get() {
        return c();
    }
}
