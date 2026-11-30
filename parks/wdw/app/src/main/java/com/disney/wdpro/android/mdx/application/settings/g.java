package com.disney.wdpro.android.mdx.application.settings;

import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements jm0.e<f> {
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;

    private g(j<com.disney.wdpro.commons.i18n.a> jVar) {
        this.disneyLocaleProvider = jVar;
    }

    public static g a(j<com.disney.wdpro.commons.i18n.a> jVar) {
        return new g(jVar);
    }

    public static f c(com.disney.wdpro.commons.i18n.a aVar) {
        return new f(aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
    }
}
