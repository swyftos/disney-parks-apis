package com.disney.wdpro.dlr.di;

import com.disney.wdpro.profile_ui.di.ProfileDeepLinkNavigationProvider;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class t3 implements tk0.e<com.disney.wdpro.commons.deeplink.a0> {
    private final s3 module;
    private final tk0.j<Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider>> providersProvider;

    private t3(s3 s3Var, tk0.j<Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider>> jVar) {
        this.module = s3Var;
        this.providersProvider = jVar;
    }

    public static t3 a(s3 s3Var, tk0.j<Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider>> jVar) {
        return new t3(s3Var, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.a0 c(s3 s3Var, Map<Class<? extends ProfileDeepLinkNavigationProvider>, ProfileDeepLinkNavigationProvider> map) {
        return (com.disney.wdpro.commons.deeplink.a0) tk0.i.e(s3Var.a(map));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.a0 get() {
        return c(this.module, (Map) this.providersProvider.get());
    }
}
