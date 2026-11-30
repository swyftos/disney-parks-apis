package com.disney.wdpro.commons.di;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes35.dex */
public final class o implements jm0.e<SharedPreferences> {
    private final jm0.j<Context> contextProvider;

    private o(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static o a(jm0.j<Context> jVar) {
        return new o(jVar);
    }

    public static SharedPreferences c(Context context) {
        return (SharedPreferences) jm0.i.e(c.l(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SharedPreferences get() {
        return c((Context) this.contextProvider.get());
    }
}
