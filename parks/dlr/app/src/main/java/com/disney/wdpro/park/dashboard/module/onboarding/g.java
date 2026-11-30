package com.disney.wdpro.park.dashboard.module.onboarding;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<Context> contextProvider;

    private g(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static g a(tk0.j<Context> jVar) {
        return new g(jVar);
    }

    public static f c(Context context) {
        return new f(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((Context) this.contextProvider.get());
    }
}
