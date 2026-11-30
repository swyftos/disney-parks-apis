package com.disney.wdpro.commons.di;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<SharedPreferences> {
    private final tk0.j<Context> contextProvider;

    private o(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static o a(tk0.j<Context> jVar) {
        return new o(jVar);
    }

    public static SharedPreferences c(Context context) {
        return (SharedPreferences) tk0.i.e(c.l(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SharedPreferences get() {
        return c((Context) this.contextProvider.get());
    }
}
