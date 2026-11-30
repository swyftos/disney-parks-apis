package com.disney.wdpro.commons.di;

import android.content.Context;

/* JADX INFO: loaded from: classes35.dex */
public final class n implements jm0.e<org.chromium.net.e> {
    private final jm0.j<Context> contextProvider;

    private n(jm0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static n a(jm0.j<Context> jVar) {
        return new n(jVar);
    }

    public static org.chromium.net.e c(Context context) {
        return (org.chromium.net.e) jm0.i.e(c.k(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public org.chromium.net.e get() {
        return c((Context) this.contextProvider.get());
    }
}
