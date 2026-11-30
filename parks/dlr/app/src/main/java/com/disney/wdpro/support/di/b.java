package com.disney.wdpro.support.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class b implements tk0.e<Set<Class<? extends Activity>>> {

    private static final class a {
        static final b INSTANCE = new b();
    }

    public static b a() {
        return a.INSTANCE;
    }

    public static Set<Class<? extends Activity>> c() {
        return (Set) tk0.i.e(com.disney.wdpro.support.di.a.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends Activity>> get() {
        return c();
    }
}
