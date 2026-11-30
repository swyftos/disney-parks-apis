package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import java.util.Map;

/* JADX INFO: loaded from: classes32.dex */
public final class x9 implements jm0.e<com.disney.wdpro.commons.deeplink.c0> {
    private final w9 module;
    private final jm0.j<Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider>> providersProvider;

    private x9(w9 w9Var, jm0.j<Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider>> jVar) {
        this.module = w9Var;
        this.providersProvider = jVar;
    }

    public static x9 a(w9 w9Var, jm0.j<Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider>> jVar) {
        return new x9(w9Var, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.c0 c(w9 w9Var, Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider> map) {
        return (com.disney.wdpro.commons.deeplink.c0) jm0.i.e(w9Var.a(map));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.c0 get() {
        return c(this.module, (Map) this.providersProvider.get());
    }
}
