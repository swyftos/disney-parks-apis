package com.disney.wdpro.park.dashboard.manager;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<Context> contextProvider;

    private k(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static k a(tk0.j<Context> jVar) {
        return new k(jVar);
    }

    public static j c(Context context) {
        return new j(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((Context) this.contextProvider.get());
    }
}
