package com.disney.wdpro.android.mdx.application.di;

import android.app.Activity;
import java.util.Set;

/* JADX INFO: loaded from: classes32.dex */
public final class sd implements jm0.e<Set<Class<? extends Activity>>> {

    private static final class a {
        static final sd INSTANCE = new sd();
    }

    public static sd a() {
        return a.INSTANCE;
    }

    public static Set<Class<? extends Activity>> c() {
        return (Set) jm0.i.e(rd.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends Activity>> get() {
        return c();
    }
}
