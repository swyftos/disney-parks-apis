package com.disney.wdpro.commons.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<org.chromium.net.e> {
    private final tk0.j<Context> contextProvider;

    private n(tk0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static n a(tk0.j<Context> jVar) {
        return new n(jVar);
    }

    public static org.chromium.net.e c(Context context) {
        return (org.chromium.net.e) tk0.i.e(c.k(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.e get() {
        return c((Context) this.contextProvider.get());
    }
}
